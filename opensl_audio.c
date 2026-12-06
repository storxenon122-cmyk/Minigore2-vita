/* OpenSL PCM buffer-queue backend. Official Android headers define every slot. */
#include "third_party/SLES/OpenSLES.h"
#include "third_party/SLES/OpenSLES_Android.h"   /* SL_DATALOCATOR_ANDROIDFD for music streaming */
#include "third_party/stb/stb_vorbis.h"          /* bounded Ogg Vorbis streaming for AndroidFD music */
#include <psp2/audioout.h>
#include <psp2/kernel/threadmgr.h>
#include <stdint.h>
#include <stddef.h>
#include <string.h>
#include <math.h>
#include <stdatomic.h>
#include <stdio.h>   /* snprintf for the player interface list log */
#include <stdlib.h>  /* malloc/free for the bounded streaming PCM buffers */
#include <unistd.h>  /* lseek/read: the descriptor is POSIX, opened by ndk_shim */
#include <errno.h>   /* errno captured immediately around the owned-fd close */
extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));
/* Close a descriptor through the shim so the asset-descriptor ledger
 * (ndk_shim.c) is updated; it routes real fds to the OS close(). */
extern int shim_close(int fd);
/* Bounded asset-descriptor ledger summary (opened/closed/live/peak), Stage 5. */
extern int ndk_shim_asset_fd_report(char *out, int cap);
#define NPLAYERS 32
#define NQUEUE 8
#define FRAMES 256
/* ---- bounded streaming music source (AndroidFD / compressed) ------------
 * The engine hands us a descriptor plus an explicit offset and length and
 * asks for a player. The old code answered with a silent 8 kHz placeholder
 * because "compressed decoding is not implemented". This decodes the real
 * Ogg Vorbis stream and resamples it to the 48 kHz stereo mixer.
 *
 * Hard rules obeyed here:
 *   - the descriptor is OWNED by the Vorbis music stream (the sole reader):
 *     its file cursor is saved/restored around every read, and it is closed
 *     exactly once at ms_teardown() after the producer is quiescent. Non-Vorbis
 *     FD sources keep the historic placeholder and do NOT take ownership.
 *   - reads never escape [offset, offset+length);
 *   - memory is bounded: one fixed compressed-input buffer and a fixed ring
 *     of owned PCM buffers, never the whole soundtrack;
 *   - a fresh decoder is created per stream and torn down with the player.
 */
#define MS_READ_BYTES   32768   /* bounded compressed input chunk          */
#define MS_FRAME        4096    /* source-rate frames decoded per pass     */
#define MS_RING         4       /* bounded owned PCM buffers per stream    */
/* Staging window for exact fractional resampling. Must hold the unconsumed
 * tail of the previous chunk plus one full decoded Vorbis frame (<= 8192
 * samples), so 24576 is comfortably sufficient. */
#define MS_STAGE        24576
#define MIX_RATE        48000
/* OpenSL ES states sample rates in MILLIHERTZ: 48 kHz is 48,000,000 mHz.
 * Player::hz is the rate in hertz (rate/1000), so anything fed to the PCM
 * path must be expressed in mHz. Stage 1 passed 48000 here, which produced
 * hz=48 and made the mixer step the source cursor by 48/48000 per output
 * sample - a thousand times too slow, so music was inaudible. */
#define MIXER_MILLIHERTZ ((SLuint32)MIX_RATE * 1000u)
/* Stage 5 Astra SFX-01 diagnostic: bounded, transition-scoped PCM lifecycle
 * logging (play-state / queue-clear / destroy with player index + generation),
 * OFF by default; the diagnostic candidate builds with this on so a device run
 * can separate stuck-input from a PCM-player that keeps playing across a scene
 * change. Rate-limited: never per-frame. */
#ifndef MINIGORE2_ASTRA_SFX_DIAG
#define MINIGORE2_ASTRA_SFX_DIAG 0
#endif

/* forward declarations: Player and MusicStream point at each other */
typedef struct Player Player;
typedef struct MusicStream MusicStream;

struct MusicStream {
    _Atomic int   active;
    _Atomic int   producing;       /* 1 while a producer is inside ms_produce */
    _Atomic int   workers;         /* whole producer pass, including read/restart */
    int           zombie;          /* teardown deferred (producer still active): not reusable + swept later */
    int           generation;      /* bumped on teardown; stale producers bail */
    Player       *owner;           /* the player this stream feeds            */

    int           fd;              /* the AndroidFD handed to CreateAudioPlayer */
    int           fd_owned;        /* 1: this stream owns `fd` and must close it once */
    int           fd_closed;       /* 1: `fd` already closed (no double close)  */
    long long     offset, length;  /* validated source extent                 */
    long long     pos;             /* bytes consumed within the extent        */
    int           input_eof;

    stb_vorbis   *vorb;
    int           src_rate, src_ch;
    int           headers_parsed;

    unsigned char in[MS_READ_BYTES];
    unsigned      in_len, in_off;  /* valid bytes / consumed prefix           */

    /* linear resampler state (source rate -> MIX_RATE).
     *
     * Decoded source is staged here, de-interleaved per channel, so the
     * fractional read position never has to be rebased across decoded-frame
     * boundaries. `src_pos` is the absolute index of stage[0]; `frac` is the
     * absolute fractional read position and always lies inside
     * [src_pos, src_pos + stage_len), which is what makes exact resampling
     * possible when a chunk fills in the middle of a decoded frame. */
    float        *stage[2];
    unsigned      stage_cap;     /* samples per channel                    */
    unsigned      stage_len;     /* valid samples per channel              */
    long long     src_pos;
    double        frac;
    unsigned      produced;            /* samples produced into the current chunk */
    long long     bytes_streamed;     /* bytes this stream read from its extent */
    /* NOTE: the decoded PCM chunks are NOT kept here. They are handed straight
     * to the player's buffer queue, whose NQUEUE slots are the real bounded
     * ring; the owner frees them when the mixer drains a slot. */

    _Atomic int   loop;            /* engine asked for looping                */
    _Atomic int   state;           /* SL_PLAYSTATE_*                           */
    int           failed;          /* gave up: stop producing, log once       */
    int           drained;         /* source fully delivered; not an error    */
    int           eof_logged;     /* EOF logged once for this generation    */

    unsigned      loops, underruns, chunks, frames;
    long long     decoded_frames;
};

static MusicStream streams[NPLAYERS];
static SceUID stream_lock = -1;
static SceUID stream_tid = -1;
static int stream_thread_started = 0;
static _Atomic unsigned stream_active, stream_loops, stream_underruns;
static _Atomic long long stream_frames_decoded, stream_bytes_read;
static _Atomic long long stream_packets_decoded;   /* decoded Vorbis frames */
static _Atomic long long stream_frames_resampled;  /* resampled to mixer rate */
static _Atomic long long stream_frames_enqueued;  /* published to a player */
static _Atomic long long stream_frames_consumed;   /* drained by the mixer */
static _Atomic long long stream_bytes_actual;     /* bytes read from the extent */
static _Atomic long long stream_bytes_probe;      /* the one-off validation read */
static _Atomic int stream_generation = 0;   /* bumped on every teardown */
/* defined below; declared here because destroy() runs earlier */
static void ms_teardown(MusicStream *m);
static void stream_start_thread(void);
/* These private IDs are passed only through our relocated exported pointer
 * objects. They are identities, never inspected as caller-owned memory. */
#define IID(n,v) static const struct SLInterfaceID_ id_##n = {v,0,0,0,{0}}; const SLInterfaceID SL_IID_##n = &id_##n
IID(ENGINE,1); IID(PLAY,2); IID(BUFFERQUEUE,3); IID(VOLUME,4);
IID(SEEK,5); IID(PLAYBACKRATE,6); IID(EFFECTSEND,7);
IID(DYNAMICINTERFACEMANAGEMENT,8); IID(OUTPUTMIX,9);
typedef struct Player Player;
struct Player {
    const struct SLObjectItf_ *object;
    const struct SLPlayItf_ *play;
    const struct SLBufferQueueItf_ *queue;
    const struct SLVolumeItf_ *volume;
    const struct SLPlaybackRateItf_ *rate;
    const struct SLEffectSendItf_ *effectsend;
    const struct SLSeekItf_ *seek;
    int used, callbacks, executing, retiring;
    SLuint32 generation, realized, capacity;
    SLuint32 state, channels, hz, bits, head, count, played;
    SLmillibel level, direct_level;
    SLboolean mute, stereo_enabled, loop_enabled;
    SLpermille stereo_position;
    SLpermille speed;
    float gain;
    double cursor, position;
    const uint8_t *data[NQUEUE];
    SLuint32 bytes[NQUEUE];
    unsigned char owned[NQUEUE];   /* 1: the buffer belongs to us and is freed */
    slBufferQueueCallback callback;
    void *context;
    MusicStream *stream;           /* AndroidFD music source feeding this player */
};
static Player players[NPLAYERS];
static SceUID lock_id = -1;
static int audio_port = -1;
static SceUID audio_tid = -1;
static atomic_flag init_gate = ATOMIC_FLAG_INIT;
static SLuint32 engine_realized, mix_realized;
static const struct SLObjectItf_ object_vt;
static const struct SLEngineItf_ engine_vt;
static const struct SLPlayItf_ play_vt;
static const struct SLBufferQueueItf_ queue_vt;
static const struct SLVolumeItf_ volume_vt;
static const struct SLPlaybackRateItf_ rate_vt;
static const struct SLEffectSendItf_ effectsend_vt;
static const struct SLSeekItf_ seek_vt;
static const struct SLDynamicInterfaceManagementItf_ dyninterface_vt;
static const struct SLObjectItf_ *engine_object = &object_vt, *mix_object = &object_vt;
static const struct SLEngineItf_ *engine_interface = &engine_vt;
static const struct SLDynamicInterfaceManagementItf_ *engine_dyninterface = &dyninterface_vt;
#define OWNER(self,field) ((Player *)((char *)(self)-offsetof(Player,field)))
#define LOCK() sceKernelLockMutex(lock_id,1,NULL)
#define UNLOCK() sceKernelUnlockMutex(lock_id,1)
static _Atomic unsigned audio_blocks,audio_completions,audio_phase;

/* =====================================================================
 * Bounded Ogg Vorbis streaming for AndroidFD music sources
 * ===================================================================== */

/* Bounded read from inside the source extent. The descriptor is borrowed and
 * may share an open file description with the engine, so the file cursor is
 * saved and restored around every read. Returns bytes read, 0 at end of the
 * extent, or -1 on a descriptor error. Never reads past offset+length. */
static int ms_read_at(MusicStream *m, void *dst, unsigned want)
{
    if (m->input_eof || m->pos >= m->length) return 0;
    unsigned left = (unsigned)(m->length - m->pos);
    if (want > left) want = left;
    if (want == 0) return 0;

    off_t save = lseek(m->fd, 0, SEEK_CUR);
    if (save < 0) return -1;
    if (lseek(m->fd, (off_t)(m->offset + m->pos), SEEK_SET) < 0) {
        lseek(m->fd, save, SEEK_SET);
        return -1;
    }
    ssize_t got = read(m->fd, dst, want);
    int restore = lseek(m->fd, save, SEEK_SET) < 0 ? -1 : 0;
    if (got <= 0) { m->input_eof = 1; return restore ? -1 : 0; }
    m->pos += got;
    atomic_fetch_add(&stream_bytes_read, (long long)got);
    atomic_fetch_add(&stream_bytes_actual, (long long)got);
    return restore ? -1 : (int)got;
}

/* Linear resampler from the source rate to the 48 kHz mixer rate.
 *
 * Deliberately a pure function so it can be host-tested without a Vita.
 * `src` holds `nch` de-interleaved channels of `frames` float samples, exactly
 * as stb_vorbis_decode_frame_pushdata() hands them over. `frac` is the
 * fractional source position, advanced in place. `want` is how many 48 kHz
 * stereo frames to produce; fewer are produced when this source frame runs
 * out (the remainder comes from the next decoded frame). Returns the number
 * produced. Never indexes past `frames`. */
static int ms_resample_frame(const float *const *src, int nch, int frames, int src_rate,
                             double *frac, int want, int16_t *out)
{
    if (!src || !src[0] || !out || want <= 0 || frames < 2 || src_rate <= 0
        || (nch > 1 && !src[1]))
        return 0;
    if (nch < 1) nch = 1;
    if (nch > 2) nch = 2;
    double step = (double)src_rate / (double)MIX_RATE;
    int made = 0;
    while (made < want) {
        double s = *frac;
        unsigned i0 = (unsigned)s;
        if (i0 + 1 >= (unsigned)frames) break;          /* frame exhausted */
        double t = s - (double)i0;
        float l0, r0, l1, r1;
        if (nch == 1) {
            l0 = src[0][i0];       r0 = l0;
            l1 = src[0][i0 + 1];   r1 = l1;
        } else {
            l0 = src[0][i0];       r0 = src[1][i0];
            l1 = src[0][i0 + 1];   r1 = src[1][i0 + 1];
        }
        float l = l0 + (float)t * (l1 - l0);
        float r = r0 + (float)t * (r1 - r0);
        int il = (int)(l * 32767.0f);
        int ir = (int)(r * 32767.0f);
        if (il > 32767) il = 32767; else if (il < -32768) il = -32768;
        if (ir > 32767) ir = 32767; else if (ir < -32768) ir = -32768;
        out[2 * made]     = (int16_t)il;
        out[2 * made + 1] = (int16_t)ir;
        made++;
        *frac += step;
    }
    return made;
}

/* Refill the bounded compressed-input buffer from the extent.
 * `probe` marks the one-off header read performed by validation: it is real
 * bytes read from the extent, but it is not decoder input, so it is counted
 * separately from what the decoder consumes. */
static int ms_fill_input(MusicStream *m, int probe)
{
    if (m->in_off > 0) {
        /* compact: keep the unconsumed prefix */
        unsigned keep = m->in_len - m->in_off;
        if (keep) memmove(m->in, m->in + m->in_off, keep);
        m->in_len = keep;
        m->in_off = 0;
    }
    if (m->in_len >= sizeof(m->in)) return 0;
    unsigned room = (unsigned)sizeof(m->in) - m->in_len;
    int got = ms_read_at(m, m->in + m->in_len, room);
    if (got > 0) {
        m->in_len += (unsigned)got;
        if (probe) atomic_fetch_add(&stream_bytes_probe, (long long)got);
        m->bytes_streamed += got;
    }
    return got;
}

/* Validate the Vorbis identification header inside the source extent.
 * Written before any decoder is created, so a malformed or non-Vorbis source
 * never reaches stb_vorbis. Writes the real rate/back to the caller. */
static int ms_validate_source(MusicStream *m, unsigned *rate_out, unsigned *ch_out)
{
    unsigned char head[1024];
    unsigned want = sizeof(head);
    if (m->length <= 0) return 0;                       /* unknown length: refuse */
    if ((unsigned long long)m->length < want) want = (unsigned)m->length;
    int got = ms_read_at(m, head, want);
    if (got < 30) return 0;                             /* too small to hold a page */
    m->pos = 0;                                         /* we re-read from 0 anyway */
    m->input_eof = 0;
    atomic_fetch_add(&stream_bytes_probe, (long long)got);

    /* Ogg page: "OggS" | version | header_type | granule(8) | serial(4) |
     *            seq(4) | crc(4) | nsegs(1) | segtable(nsegs) | body        */
    if (memcmp(head, "OggS", 4) != 0) return 0;
    if (head[4] != 0) return 0;                        /* unsupported version */
    unsigned nsegs = head[26];
    if (nsegs == 0 || 27u + nsegs > (unsigned)got) return 0;
    unsigned seglen = head[27];                         /* size of the first packet */
    unsigned body = 27u + nsegs;
    /* the Vorbis identification header is exactly 30 bytes of packet data */
    if (seglen != 30u || body + 30u > (unsigned)got) return 0;

    /* first packet must be the Vorbis identification header:
     * type(1)=1, "vorbis", version(4), channels(1), rate(4)                  */
    const unsigned char *p = head + body;
    if (p[0] != 1) return 0;
    if (memcmp(p + 1, "vorbis", 6) != 0) return 0;
    unsigned ch = p[11];
    unsigned rate = (unsigned)p[12] | ((unsigned)p[13] << 8) |
                    ((unsigned)p[14] << 16) | ((unsigned)p[15] << 24);
    if (ch < 1 || ch > 2) return 0;
    if (rate < 8000u || rate > 192000u) return 0;
    *rate_out = rate;
    *ch_out = ch;
    return 1;
}

static void ms_drop_buffers(MusicStream *m)
{
    /* Decoded chunks live in the player's queue, not here, so there is
     * nothing to free on teardown; the mixer frees them as it drains. */
    (void)m;
}

/* Decode one chunk of the source, resample it to 48 kHz stereo s16, and hand
 * it to the player's buffer queue. Performs bounded I/O and bounded decode
 * work; must be called with NO audio mutex held. Returns 1 when a chunk was
 * produced, 0 when the stream is exhausted/not ready. */
static int ms_produce(MusicStream *m)
{
    /* Mark in-flight so ms_teardown() cannot free the staging/close the fd while
     * a producer is inside this call (Stage 5 quiescence, §4C). Set BEFORE the
     * owner check so the flag is ordered ahead of any successful check that
     * leads to stage access. */
    atomic_store(&m->producing, 1);
    /* Read the owner under the audio lock together with the active flag: they
     * are published together by destroy(), so this cannot observe a torn
     * owner=NULL while still believing the stream is live. */
    Player *p;
    SLuint32 gen;
    unsigned room;
    int live;
    LOCK();
    p = m->active ? m->owner : NULL;
    if (p) {
        room = (p->capacity > p->count) ? (p->capacity - p->count) : 0;
        gen = p->generation;
        live = p->used && p->stream == m;
    } else {
        room = 0; gen = 0; live = 0;
    }
    UNLOCK();
    if (!p || room == 0 || !live) { atomic_store(&m->producing, 0); return 0; }

    int16_t *out = (int16_t *)malloc((size_t)MS_FRAME * 2 * sizeof(int16_t));
    if (!out) { m->underruns++; atomic_store(&m->producing, 0); return 0; }
    unsigned produced = 0;

    while (produced < MS_FRAME) {
        /* --- make sure the decoder has input -------------------------------- */
        if (!m->vorb) {
            int consumed = 0, err = 0;
            if (m->in_len == 0) {
                if (ms_fill_input(m, 0) <= 0) break;
            }
            stb_vorbis *v = stb_vorbis_open_pushdata(m->in, (int)m->in_len,
                                                     &consumed, &err, NULL);
            if (err == VORBIS_need_more_data) {
                if (ms_fill_input(m, 0) <= 0) break;       /* extent exhausted */
                continue;
            }
            if (!v) {
                vita_log("[AUDIO] music: Vorbis header rejected (err=%d) after %u bytes",
                         err, m->in_len);
                m->failed = 1;
                break;
            }
            m->vorb = v;
            m->in_off = (unsigned)consumed;
            stb_vorbis_info inf = stb_vorbis_get_info(v);
            m->src_rate = (int)inf.sample_rate;
            m->src_ch = (inf.channels >= 1 && inf.channels <= 2) ? (int)inf.channels : 2;
            if (m->src_rate < 8000 || m->src_rate > 192000) m->src_rate = 44100;
            m->headers_parsed = 1;
            m->frac = 0.0;
            m->src_pos = 0;
            m->chunks++;
            {
                /* A pushdata decoder cannot know the duration until it has
                 * scanned the whole stream, so report it honestly rather than
                 * printing a false 0.0. We know the decoded sample total once
                 * the source is exhausted, and the rate from the headers. */
                float secs = stb_vorbis_stream_length_in_seconds(v);
                if (secs <= 0.0f)
                    vita_log("[AUDIO] music: Vorbis stream opened - %d Hz, %d ch, duration unknown at open (pushdata), extent=%lld",
                             m->src_rate, m->src_ch, (long long)m->length);
                else
                    vita_log("[AUDIO] music: Vorbis stream opened - %d Hz, %d ch, %.1f s, extent=%lld",
                             m->src_rate, m->src_ch, secs, (long long)m->length);
            }
            continue;
        }
        if (m->in_off >= m->in_len) {
            if (ms_fill_input(m, 0) <= 0 && m->in_len == 0) break;
            if (m->in_off >= m->in_len) break;
        }

        /* --- append the next decoded frame to the stage ---------------------
         * Decode into float, then append it after any unconsumed tail. Only
         * decode when the staged source cannot already satisfy the read
         * position, so a chunk that fills mid-frame does not decode ahead. */
        int ch = 0, samples = 0;
        float **out_f = NULL;
        int used = stb_vorbis_decode_frame_pushdata(m->vorb, m->in + m->in_off,
                                                    (int)(m->in_len - m->in_off),
                                                    &ch, &out_f, &samples);
        if (used > 0) m->in_off += (unsigned)used;
        if (used < 0) {
            vita_log("[AUDIO] music: decode error %d - stopping this source",
                     stb_vorbis_get_error(m->vorb));
            m->failed = 1;
            break;
        }
        if (used == 0) {                                /* need more input */
            if (ms_fill_input(m, 0) <= 0 && m->in_len == m->in_off) break;
            continue;
        }
        if (samples <= 0 || !out_f) continue;           /* header/discard frame */

        /* `frames` counts decoded Vorbis *frames* (packets); `decoded_frames`
         * counts decoded source *samples*. The units are deliberately different
         * and each is used for a different question. */
        m->frames++;
        m->decoded_frames += samples;
        atomic_store(&stream_frames_decoded, m->decoded_frames);
        atomic_store(&stream_packets_decoded, (long long)m->frames);

        /* --- stage this frame ---------------------------------------------
         * The stage holds the samples not yet resampled, contiguously, with
         * `src_pos` the absolute index of stage[0]. The already-consumed
         * prefix is dropped (by whole samples - the fraction stays in `frac`)
         * and the newly decoded frame is appended. Invariant afterwards:
         * `m->frac` lies inside [src_pos, src_pos + stage_len). */
        {
            int nch2 = (ch > 0 && ch <= 2) ? ch : 1;
            if (nch2 > m->src_ch) nch2 = m->src_ch;
            if (!m->stage[0]) {
                m->stage_cap = MS_STAGE;
                m->stage[0] = (float *)malloc((size_t)m->stage_cap * sizeof(float));
                if (!m->stage[0]) { m->failed = 1; break; }
            }
            /* allocate the second channel up front: the first frame of a
             * stream has unread==0, so allocating lazily left it NULL */
            if (nch2 == 2 && !m->stage[1]) {
                m->stage[1] = (float *)malloc((size_t)m->stage_cap * sizeof(float));
                if (!m->stage[1]) { m->failed = 1; break; }
            }
            /* position of the read cursor inside the current stage */
            double rel_now = m->frac - (double)m->src_pos;
            if (rel_now < 0.0) rel_now = 0.0;
            unsigned consumed = (unsigned)rel_now;          /* whole samples */
            if (consumed > m->stage_len) consumed = m->stage_len;
            unsigned unread = m->stage_len - consumed;
            /* the new frame must be contiguous with what we still hold */
            long long held_end = m->src_pos + (long long)m->stage_len;
            if (m->decoded_frames - samples != held_end) {
                /* fresh stream, restart or a discarded frame: rebuild */
                unread = 0;
                m->src_pos = m->decoded_frames - samples;
                m->frac = (double)m->src_pos;
                consumed = 0;
            }
            if (unread + (unsigned)samples > m->stage_cap) {
                vita_log("[AUDIO] music: staging overflow (%u samples) - frame dropped",
                         unread + (unsigned)samples);
                continue;
            }
            if (unread) {
                memmove(m->stage[0], m->stage[0] + consumed, unread * sizeof(float));
                if (nch2 == 2)
                    memmove(m->stage[1], m->stage[1] + consumed, unread * sizeof(float));
            }
            memcpy(m->stage[0] + unread, out_f[0], (size_t)samples * sizeof(float));
            if (nch2 == 2)
                memcpy(m->stage[1] + unread, out_f[1], (size_t)samples * sizeof(float));
            m->stage_len = unread + (unsigned)samples;
            /* Both `src_pos` and `frac` are ABSOLUTE indices: the memmove
             * above rebased stage[0] to src_pos + consumed, so only src_pos
             * moves; `frac` must stay absolute or the invariant inverts. */
            m->src_pos += consumed;
        }

        /* --- resample from the staged source --------------------------------
         * Exact fractional resampling: `m->frac` is an absolute read position
         * inside the staged window, so it never has to be rebased and never
         * goes negative. When the chunk fills mid-frame the unconsumed tail
         * STAYS staged and the next chunk continues from exactly there.
         * (The previous code advanced `src_pos` by the whole frame while the
         * resampler had consumed only part of it, so the next frame's
         * relative position went negative, was clamped to zero and ~900
         * samples were silently dropped per chunk - music ~9% too fast.) */
        double rel = m->frac - (double)m->src_pos;
#ifdef MS_DEBUG
        fprintf(stderr, "  [IT] packets=%u samples=%d stage_len=%u src_pos=%lld frac=%.3f rel=%.3f produced=%d\n",
                m->frames, samples, m->stage_len, m->src_pos, m->frac, rel, produced);
#endif
        int nch = (ch > 0 && ch <= 2) ? ch : 1;
        if (nch > m->src_ch) nch = m->src_ch;
        if (nch == 1) {
            const float *mono[2] = { m->stage[0], m->stage[0] };
            produced += ms_resample_frame(mono, 2, m->stage_len, m->src_rate,
                                          &rel, MS_FRAME - produced,
                                          out + 2 * produced);
        } else {
            const float *stereo[2] = { m->stage[0], m->stage[1] };
            produced += ms_resample_frame(stereo, 2, m->stage_len, m->src_rate,
                                          &rel, MS_FRAME - produced,
                                          out + 2 * produced);
        }
        m->frac = (double)m->src_pos + rel;
        if (produced >= MS_FRAME) break;
    }
    /* Count once, at the end of the chunk: adding the running total inside
     * the loop inflated `resamp` quadratically (40M reported against 2.5M
     * actually decoded). */
    atomic_fetch_add(&stream_frames_resampled, (long long)produced);

    /* carry the fractional position only when a whole frame was consumed */
    if (produced == 0) { free(out); return 0; }

    /* publish into the ring, then into the player's queue */
    int16_t *chunk = out;                    /* keep ownership here */

    LOCK();
    if (p->used && p->stream == m && p->generation == gen && p->count < p->capacity && m->active) {
        unsigned slot = (unsigned)((p->head + p->count) % NQUEUE);
        p->data[slot] = (const uint8_t *)chunk;
        p->bytes[slot] = produced * 2 * (SLuint32)sizeof(int16_t);
        p->owned[slot] = 1;
        p->count++;
        m->produced += produced;
        atomic_fetch_add(&stream_frames_enqueued, (long long)produced);
        UNLOCK();
        atomic_store(&m->producing, 0);
        return 1;
    }
    UNLOCK();
    free(chunk);                             /* player went away: keep ownership */
    m->underruns++;
    atomic_store(&m->producing, 0);
    return 0;
}

/* Restart the stream at the source extent head (used for looping). */
static void ms_restart(MusicStream *m)
{
    if (m->vorb) { stb_vorbis_flush_pushdata(m->vorb); stb_vorbis_close(m->vorb); m->vorb = NULL; }
    m->pos = 0;
    m->input_eof = 0;
    m->in_len = m->in_off = 0;
    m->frac = 0.0;
    m->src_pos = 0;
    m->drained = 0;
    m->eof_logged = 0;
    m->loops++;
    atomic_fetch_add(&stream_loops, 1);
}

#ifndef MS_QUIESCE_POLLS
#define MS_QUIESCE_POLLS 200 /* 100 ms nominal; timeout quarantines, never frees */
#endif
static void ms_teardown(MusicStream *m)
{
    /* The caller exclusively reserves zombie=1 before detaching.
     * Quiesce the producer first (Stage 5, §4C): if a producer is inside
     * ms_produce (touching the staging buffer / the owned fd), wait for it to
     * finish before we free the stage and close the descriptor. destroy() has
     * already cleared m->active/m->owner under the lock, so any NEW ms_produce
     * bails at the owner check without touching the stage; only an already
     * in-flight one needs waiting for, and it clears `producing` on exit. */
    {
        int spins = 0;
        while (atomic_load(&m->producing) || atomic_load(&m->workers)) {
            if (++spins > MS_QUIESCE_POLLS) {                /* timeout: producer STILL active */
                /* NEVER free the staging or close the owned descriptor while a
                 * producer may be using them. Quarantine: mark this stream a
                 * zombie (destroy() already detached it and bumped generation,
                 * so no new work is admitted) and let the producer sweep free
                 * it once, and only once, the in-flight ms_produce has finished. */
                int deferred_fd = m->fd;
                LOCK(); m->zombie = 2; UNLOCK();
                vita_log("[FD] quiesce timeout - producer still active; DEFERRING free (fd=%d)", deferred_fd);
                return;
            }
            sceKernelDelayThread(500);
        }
    }
    if (m->fd_owned && !m->fd_closed && m->fd >= 0) {
        int rc = shim_close(m->fd);              /* routed through the shim ledger */
        int e  = errno;
        if (rc != 0)
            vita_log("[FD] release fd=%d close_rc=%d errno=%d", m->fd, rc, e);
        m->fd_closed = 1;
        m->fd = -1;                              /* never touch a closed descriptor */
    }
    if (m->vorb) { stb_vorbis_close(m->vorb); m->vorb = NULL; }
    ms_drop_buffers(m);
    /* the de-interleaved resampler staging belongs to this stream */
    if (m->stage[0]) { free(m->stage[0]); m->stage[0] = NULL; }
    if (m->stage[1]) { free(m->stage[1]); m->stage[1] = NULL; }
    m->stage_len = 0;
    m->stage_cap = 0;
    atomic_fetch_sub(&stream_active, 1);
    LOCK(); m->zombie = 0; UNLOCK(); /* publish reusable only after cleanup */
}

/* Claim deferred cleanup under the same lock as allocation/detachment. */
static void ms_sweep(void)
{
    for (int i = 0; i < NPLAYERS; ++i) {
        MusicStream *m = &streams[i];
        LOCK();
        int ready = m->zombie == 2 && !m->active &&
                    !atomic_load(&m->producing) && !atomic_load(&m->workers);
        if (ready) m->zombie = 1;
        UNLOCK();
        if (ready) ms_teardown(m);
    }
}

/* The producer thread. It never runs in the mixer's real-time path: it does
 * bounded I/O and bounded decode work and only publishes finished chunks. */
static int stream_thread(SceSize argc, void *arg)
{
    (void)argc; (void)arg;
    for (;;) {
        int any = 0;
        ms_sweep();
        for (int i = 0; i < NPLAYERS; ++i) {
            Player *p = &players[i];
            LOCK();
            MusicStream *m = (p->used && p->stream) ? p->stream : NULL;
            if (m) atomic_fetch_add(&m->workers, 1);
            if (m && m->active && m->state == SL_PLAYSTATE_PLAYING && !m->failed) {
                atomic_fetch_add(&stream_active, 0);   /* keep the counter live */
                any = 1;
            }
            UNLOCK();
            if (!m) continue;
            if (!m->active || m->drained) goto release_stream;   /* drained: no work, no logging */

            /* bounded input first: opening needs the ogg/vorbis headers */
            if (!m->vorb && !m->headers_parsed) {
                if (ms_fill_input(m, 0) > 0) {
                    if (ms_produce(m)) { /* decoder opened, chunk published */ }
                }
                goto release_stream;
            }
            int made = 0;
            for (int k = 0; k < 4 && m->active && !m->failed && !m->drained; ++k) {
                if (ms_produce(m)) made = 1;
                else break;
            }
            /* --- terminal state: a drained stream must go quiet, not re-log ---
             * Stage 2 set `drained` but left `active` set and re-entered this
             * branch every 3 ms, producing ~30,000 identical "end of source"
             * lines (87% of the log). Once drained the producer must stop
             * doing work entirely; the queued PCM keeps playing out. */
            if (m->drained) goto release_stream;

            if (!made && m->active && !m->failed) {
                /* queue is full or input exhausted: loop if the engine asked */
                LOCK();
                int empty = (p->count == 0);
                int attached = p->used && p->stream == m;
                UNLOCK();
                if (empty && m->pos >= m->length && m->in_off >= m->in_len) {
                    if (m->loop && m->active && attached) {
                        ms_restart(m);
                        /* ms_restart clears `drained`, so this branch cannot
                         * be re-entered until the track drains again: the log
                         * is emitted once per real loop, not once per pass. */
                        vita_log("[AUDIO] music: loop restart (loops=%u after %lld source samples)",
                                 m->loops, m->decoded_frames);
                    } else {
                        /* Natural end of the track is NOT a failure: the
                         * decoder has simply delivered everything. Mark it
                         * drained so the [STREAM] report stops saying FAILED,
                         * and let the queue finish playing out. Logged once. */
                        m->drained = 1;
                        m->eof_logged = 1;
                        vita_log("[AUDIO] music: end of source - %lld source samples, %u packets, %lld decoded frames (not an error)",
                                 m->decoded_frames, m->frames, m->decoded_frames);
                    }
                }
            }
release_stream:
            atomic_fetch_sub(&m->workers, 1);
        }
        /* nothing live: idle rather than spin the CPU hot */
        if (!any) sceKernelDelayThread(8000);
        else sceKernelDelayThread(3000);
    }
    return 0;
}

static void stream_start_thread(void)
{
    if (stream_thread_started) return;
    if (stream_lock < 0) stream_lock = sceKernelCreateMutex("minz_astream", 0, 0, NULL);
    if (stream_tid >= 0) { stream_thread_started = 1; return; }
    SceUID t = sceKernelCreateThread("minz_astream", stream_thread, 0x10000100, 0x20000, 0, 0, NULL);
    if (t < 0) { vita_log("[AUDIO] stream thread create failed: 0x%X", t); return; }
    stream_tid = t;
    if (sceKernelStartThread(t, 0, NULL) < 0) {
        vita_log("[AUDIO] stream thread start failed");
        sceKernelDeleteThread(t); stream_tid = -1;
        return;
    }
    stream_thread_started = 1;
    vita_log("[AUDIO] bounded Vorbis streaming producer started");
}

static int audio_thread(SceSize argc, void *arg) {
    int16_t output[FRAMES*2];
    for (;;) {
        struct { Player *p; slBufferQueueCallback cb; void *ctx; SLuint32 generation; } done[NPLAYERS*NQUEUE];
        int ndone=0;
        audio_phase=1;
        LOCK();
        audio_phase=2;
        for (int frame=0; frame<FRAMES; ++frame) {
            float left=0, right=0;
            for (int i=0; i<NPLAYERS; ++i) {
                Player *p=&players[i];
                if (!p->used || p->state != SL_PLAYSTATE_PLAYING || !p->count) continue;
                unsigned h=p->head, stride=p->channels*(p->bits/8);
                unsigned index=(unsigned)p->cursor;
                if (index >= p->bytes[h]/stride) continue;
                float l,r;
                if (p->bits==16) {
                    int16_t sample[2];
                    memcpy(sample,p->data[h]+index*stride,stride);
                    l=sample[0]; r=p->channels==2 ? sample[1] : l;
                } else {
                    const uint8_t *s=p->data[h]+index*stride;
                    l=((int)s[0]-128)*256; r=p->channels==2 ? ((int)s[1]-128)*256 : l;
                }
                if (!p->mute) {
                    float pan = p->stereo_enabled ? p->stereo_position/1000.0f : 0;
                    left += l*p->gain*(pan>0 ? 1-pan : 1);
                    right += r*p->gain*(pan<0 ? 1+pan : 1);
                }
                p->position += (double)p->hz*p->speed/48000000.0;
                p->cursor+=(double)p->hz*p->speed/48000000.0;
                while (p->count && p->cursor >= p->bytes[p->head]/stride) {
                    p->cursor-=p->bytes[p->head]/stride;
                    /* Capture the frame count BEFORE anything frees or zeroes
                     * the slot, otherwise `consumed` reads back 0 forever. */
                    unsigned drained = p->head;       /* slot being retired */
                    unsigned drained_frames = p->bytes[drained] / stride;
                    /* streaming buffers belong to us, not to the engine */
                    if (p->owned[p->head]) {
                        free((void *)p->data[p->head]);
                        p->data[p->head]=NULL; p->bytes[p->head]=0; p->owned[p->head]=0;
                    }
                    if (p->stream)
                        atomic_fetch_add(&stream_frames_consumed,
                                         (long long)drained_frames);
                    p->head=(p->head+1)%NQUEUE; --p->count; ++p->played;
                    if (p->callback && ndone<NPLAYERS*NQUEUE) {
                        done[ndone].p=p; done[ndone].cb=p->callback; done[ndone].ctx=p->context; done[ndone++].generation=p->generation; ++p->callbacks;
                    }
                }
                if (!p->count) p->cursor=0;
            }
            output[2*frame]=(int16_t)(left>32767?32767:left< -32768?-32768:left);
            output[2*frame+1]=(int16_t)(right>32767?32767:right< -32768?-32768:right);
        }
        UNLOCK();
        audio_phase=3;
        int result = sceAudioOutOutput(audio_port,output);
        if (result < 0) {
            static unsigned failures;
            if (++failures == 1 || failures % 256 == 0)
                vita_log("[AUDIO] output failed: 0x%X", result);
            sceKernelDelayThread(10000);
        }
        ++audio_blocks;audio_phase=4;
        for (int i=0;i<ndone;++i) {
            LOCK(); int active=done[i].p->used && done[i].generation==done[i].p->generation; done[i].p->executing=active; UNLOCK();
            if (active) { audio_phase=5;done[i].cb((SLBufferQueueItf)&done[i].p->queue,done[i].ctx);++audio_completions;audio_phase=4; }
            LOCK(); done[i].p->executing=0; --done[i].p->callbacks; UNLOCK();
        }
    }
    return 0;
}
static SLresult realize(SLObjectItf self, SLboolean async) {
    if (async) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK();
    if (self==&engine_object) engine_realized=1;
    else if (self==&mix_object) mix_realized=1;
    else OWNER(self,object)->realized=1;
    UNLOCK(); return SL_RESULT_SUCCESS;
}
static SLresult object_state(SLObjectItf self, SLuint32 *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK();
    unsigned realized = self==&engine_object ? engine_realized : self==&mix_object ? mix_realized : OWNER(self,object)->realized;
    *out=realized ? SL_OBJECT_STATE_REALIZED : SL_OBJECT_STATE_UNREALIZED;
    UNLOCK(); return SL_RESULT_SUCCESS;
}
static void destroy(SLObjectItf self) {
    if (self==&engine_object || self==&mix_object) return;
    LOCK();
    Player *p=OWNER(self,object);
    p->retiring=1; p->used=0; p->callback=NULL; ++p->generation;
    for (unsigned i=0;i<NQUEUE;++i)
        if (p->owned[i]) { free((void *)p->data[i]); p->data[i]=NULL; p->bytes[i]=0; p->owned[i]=0; }
    p->count=0;
    /* detach the bounded producer first so it cannot publish into us */
    MusicStream *m=p->stream;
    if (m) { m->zombie=1; m->active=0; m->owner=NULL; ++m->generation; p->stream=NULL; }
    while (p->executing && sceKernelGetThreadId()!=audio_tid) { UNLOCK(); sceKernelDelayThread(1000); LOCK(); }
    UNLOCK();
    if (m) {
        ms_teardown(m);                 /* decoder + any outstanding buffers */
        atomic_fetch_add(&stream_generation, 1);
    }
    LOCK();
    vita_log("[AUDIO] PCM player destroyed (generation=%u callbacks_pending=%u stream=%s)",
             (unsigned)p->generation,(unsigned)p->callbacks,m?"detached":"-");
    p->retiring=0; UNLOCK();
}
static SLresult get_interface(SLObjectItf self, SLInterfaceID iid, void *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *(void **)out=NULL;
    SLuint32 state;
    object_state(self,&state);
    if (state!=SL_OBJECT_STATE_REALIZED) return SL_RESULT_PRECONDITIONS_VIOLATED;
    if (self==&engine_object && iid==SL_IID_ENGINE) { *(void **)out=&engine_interface; return 0; }
    if (self==&engine_object && iid==SL_IID_DYNAMICINTERFACEMANAGEMENT) { *(void **)out=&engine_dyninterface; return 0; }
    if (self==&engine_object || self==&mix_object) return SL_RESULT_FEATURE_UNSUPPORTED;
    Player *p=OWNER(self,object);
    if (iid==SL_IID_PLAY) *(void **)out=&p->play;
    else if (iid==SL_IID_BUFFERQUEUE) *(void **)out=&p->queue;
    else if (iid==SL_IID_VOLUME) *(void **)out=&p->volume;
    else if (iid==SL_IID_PLAYBACKRATE) *(void **)out=&p->rate;
    else if (iid==SL_IID_EFFECTSEND) *(void **)out=&p->effectsend;
    else if (iid==SL_IID_SEEK) *(void **)out=&p->seek;
    else return SL_RESULT_FEATURE_UNSUPPORTED;
    return 0;
}
static SLresult set_play(SLPlayItf self, SLuint32 state) {
    if (state<SL_PLAYSTATE_STOPPED || state>SL_PLAYSTATE_PLAYING) return SL_RESULT_PARAMETER_INVALID;
    LOCK();
    Player *p=OWNER(self,play);
#if MINIGORE2_ASTRA_SFX_DIAG
    if (!p->stream) {   /* PCM / SFX player only (music streams log elsewhere) */
        static _Atomic unsigned sfx_play_seen;
        unsigned n = ++sfx_play_seen;
        if (n<=64 || n%256==0) { int idx=(int)(p-players);
            vita_log("[SFX] player=%d gen=%u op=SetPlayState state=%u queue=%u", idx,(unsigned)p->generation,(unsigned)state,(unsigned)p->count); }
        (void)n;
    }
#endif
    p->state=state;
    /* the bounded producer follows the engine's own play state */
    if (p->stream) p->stream->state=(int)state;
    UNLOCK(); return 0;
}
static SLresult get_play(SLPlayItf self, SLuint32 *state) {
    if (!state) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); *state=OWNER(self,play)->state; UNLOCK(); return 0;
}
static SLresult duration(SLPlayItf self, SLmillisecond *out) { if (!out) return SL_RESULT_PARAMETER_INVALID; *out=SL_TIME_UNKNOWN; return 0; }
static SLresult enqueue(SLBufferQueueItf self, const void *buf, SLuint32 size) {
    Player *p=OWNER(self,queue);
    if (!buf || !size || size%(p->channels*(p->bits/8))) return SL_RESULT_PARAMETER_INVALID;
    LOCK();
    if (p->count==p->capacity) { UNLOCK(); return SL_RESULT_BUFFER_INSUFFICIENT; }
    unsigned n=(p->head+p->count)%NQUEUE; p->data[n]=buf; p->bytes[n]=size; p->owned[n]=0; ++p->count;
    UNLOCK(); return 0;
}
static SLresult clear(SLBufferQueueItf self) {
    LOCK(); Player *p=OWNER(self,queue); ++p->generation;
#if MINIGORE2_ASTRA_SFX_DIAG
    if (!p->stream) { static _Atomic unsigned sfx_clear_seen; unsigned n=++sfx_clear_seen;
        if (n<=64 || n%256==0) { int idx=(int)(p-players);
            vita_log("[SFX] player=%d gen=%u op=Clear queue=%u", idx,(unsigned)p->generation,(unsigned)p->count); } (void)n; }
#endif
    for (unsigned i=0;i<NQUEUE;++i)
        if (p->owned[i]) { free((void *)p->data[i]); p->data[i]=NULL; p->bytes[i]=0; p->owned[i]=0; }
    p->count=0;p->head=0;p->cursor=0;p->played=0;
    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}UNLOCK();return 0;
}
static SLresult queue_state(SLBufferQueueItf self, SLBufferQueueState *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); Player *p=OWNER(self,queue); out->count=p->count;out->playIndex=p->played;UNLOCK();return 0;
}
static SLresult queue_callback(SLBufferQueueItf self, slBufferQueueCallback cb, void *ctx) {
    LOCK(); Player *p=OWNER(self,queue);++p->generation;p->callback=cb;p->context=ctx;
    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}UNLOCK();return 0;
}
static SLresult set_volume(SLVolumeItf self, SLmillibel level) {
    if (level>0) return SL_RESULT_PARAMETER_INVALID;
    LOCK();Player *p=OWNER(self,volume);p->level=level;p->gain=powf(10.0f,level/2000.0f);UNLOCK();return 0;
}
static SLresult get_volume(SLVolumeItf self, SLmillibel *v) { if (!v) return SL_RESULT_PARAMETER_INVALID; LOCK();*v=OWNER(self,volume)->level;UNLOCK();return 0; }
static SLresult max_volume(SLVolumeItf self, SLmillibel *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;*v=0;return 0; }
static SLresult set_mute(SLVolumeItf self, SLboolean v) { LOCK();OWNER(self,volume)->mute=v;UNLOCK();return 0; }
static SLresult get_mute(SLVolumeItf self, SLboolean *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->mute;UNLOCK();return 0; }
static SLresult set_rate(SLPlaybackRateItf self, SLpermille v) {
    if (v<250 || v>4000) return SL_RESULT_PARAMETER_INVALID;
    LOCK();OWNER(self,rate)->speed=v;UNLOCK();return 0;
}
static SLresult get_rate(SLPlaybackRateItf self, SLpermille *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,rate)->speed;UNLOCK();return 0; }
static SLresult rate_constraints(SLPlaybackRateItf self, SLuint32 v) { return v & ~SL_RATEPROP_NOPITCHCORAUDIO ? SL_RESULT_FEATURE_UNSUPPORTED : SL_RESULT_SUCCESS; }
static SLresult rate_properties(SLPlaybackRateItf self, SLuint32 *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;*v=SL_RATEPROP_NOPITCHCORAUDIO;return 0; }
static SLresult rate_caps(SLPlaybackRateItf self, SLpermille rate, SLuint32 *v) { return rate<250 || rate>4000 ? SL_RESULT_PARAMETER_INVALID : rate_properties(self,v); }
static SLresult rate_range(SLPlaybackRateItf self, SLuint8 index, SLpermille *lo, SLpermille *hi, SLpermille *step, SLuint32 *caps) {
    if (index || !lo || !hi || !step || !caps) return SL_RESULT_PARAMETER_INVALID;
    *lo=250;*hi=4000;*step=1;*caps=SL_RATEPROP_NOPITCHCORAUDIO;return 0;
}
static SLresult create_mix(SLEngineItf self, SLObjectItf *out, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if (n && (!ids || !req)) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<n;++i) if (req[i]) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK(); mix_realized=0; *out=&mix_object; UNLOCK(); return 0;
}
/* ---- SL_IID_EFFECTSEND ------------------------------------------------
 * libminigore2.so imports SL_IID_EFFECTSEND and SL_IID_SEEK and requests
 * EFFECTSEND on every audio player (its import list proves it). The Vita has
 * no auxiliary-effect bus, so these are explicit success no-ops: refusing them
 * (the old allowlist) made CreateAudioPlayer return FEATURE_UNSUPPORTED for
 * every player and the game was completely silent. */
static SLresult effectsend_enable(SLEffectSendItf self, const void *pAuxEffect, SLboolean enable, SLmillibel initialLevel)
{
    (void)self; (void)pAuxEffect; (void)enable; (void)initialLevel;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_is_enabled(SLEffectSendItf self, const void *pAuxEffect, SLboolean *pEnable)
{
    (void)self; (void)pAuxEffect;
    if (pEnable) *pEnable = SL_BOOLEAN_FALSE;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_set_direct_level(SLEffectSendItf self, SLmillibel directLevel)
{
    OWNER(self,effectsend)->direct_level = directLevel;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_get_direct_level(SLEffectSendItf self, SLmillibel *pDirectLevel)
{
    Player *p = OWNER(self,effectsend);
    if (!pDirectLevel) return SL_RESULT_PARAMETER_INVALID;
    *pDirectLevel = p->direct_level;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_set_send_level(SLEffectSendItf self, const void *pAuxEffect, SLmillibel sendLevel)
{
    (void)self; (void)pAuxEffect; (void)sendLevel;
    return SL_RESULT_SUCCESS;                 /* no aux bus: send level is ignored */
}
static SLresult effectsend_get_send_level(SLEffectSendItf self, const void *pAuxEffect, SLmillibel *pSendLevel)
{
    (void)self; (void)pAuxEffect;
    if (pSendLevel) *pSendLevel = 0;
    return SL_RESULT_SUCCESS;
}

/* ---- SL_IID_SEEK ------------------------------------------------------
 * Buffer-queue players restart at the head buffer; seeking mid-buffer is not
 * supported. Reported honestly and never fatal, so the engine keeps playing. */
static SLresult seek_set_position(SLSeekItf self, SLmillisecond pos, SLuint32 seekMode)
{
    Player *p = OWNER(self,seek);
    static _Atomic unsigned logged;
    (void)seekMode;
    LOCK();
    p->cursor = 0;
    UNLOCK();
    if (++logged <= 4)
        vita_log("[AUDIO] seek to %d ms -> restart head buffer (mid-buffer seek unsupported)", pos);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_set_loop(SLSeekItf self, SLboolean loopEnable, SLmillisecond startPos, SLmillisecond endPos)
{
    Player *p = OWNER(self,seek);
    static _Atomic unsigned logged;
    LOCK();
    p->loop_enabled = !!loopEnable;
    /* Honor the engine's request on the decoder stream: the producer's EOF
     * branch checks m->loop, and until now that flag was never set here, so
     * SetLoop never actually looped (device log: loops=0, no "loop restart").
     * The engine drives looping itself in some builds; when it re-opens the
     * track it destroys this player first, so our loop cannot double up. */
    if (p->stream) p->stream->loop = !!loopEnable;
    UNLOCK();
    (void)startPos; (void)endPos;
    if (++logged <= 4)
        vita_log("[AUDIO] SetLoop(enable=%d, start=%dms end=%dms) - whole-track loop restarts at end of source; sample-exact seamless looping and sub-range loop points are not implemented",
                 (int)loopEnable, (int)startPos, (int)endPos);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_get_loop(SLSeekItf self, SLboolean *pLoopEnabled, SLmillisecond *pStartPos, SLmillisecond *pEndPos)
{
    Player *p = OWNER(self,seek);
    LOCK();
    if (pLoopEnabled) *pLoopEnabled = p->loop_enabled;
    UNLOCK();
    if (pStartPos) *pStartPos = 0;
    if (pEndPos) *pEndPos = SL_TIME_UNKNOWN;
    return SL_RESULT_SUCCESS;
}

/* ---- SL_IID_DYNAMICINTERFACEMANAGEMENT (engine object) ---------------- */
static SLresult dyninterface_add(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid, SLboolean async)
{
    (void)self; (void)async;
    if (iid == SL_IID_EFFECTSEND || iid == SL_IID_SEEK)
        return SL_RESULT_SUCCESS;             /* served directly by get_interface */
    return SL_RESULT_FEATURE_UNSUPPORTED;
}
static SLresult dyninterface_remove(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid)
{
    (void)self; (void)iid; return SL_RESULT_SUCCESS;
}
static SLresult dyninterface_resume(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid, SLboolean async)
{
    (void)self; (void)iid; (void)async; return SL_RESULT_SUCCESS;
}

static const char *sl_iid_name(const void *iid)
{
    if (iid == SL_IID_PLAY) return "PLAY";
    if (iid == SL_IID_BUFFERQUEUE) return "BUFFERQUEUE";
    if (iid == SL_IID_VOLUME) return "VOLUME";
    if (iid == SL_IID_PLAYBACKRATE) return "PLAYBACKRATE";
    if (iid == SL_IID_EFFECTSEND) return "EFFECTSEND";
    if (iid == SL_IID_SEEK) return "SEEK";
    if (iid == SL_IID_DYNAMICINTERFACEMANAGEMENT) return "DYNINTERFACEMGMT";
    return "(unknown)";
}

static SLresult create_player_impl(SLEngineItf self, SLObjectItf *out, SLDataSource *src, SLDataSink *sink, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if ((n && (!ids || !req)) || !sink || !sink->pLocator || !src || !src->pLocator) return SL_RESULT_PARAMETER_INVALID;
    MusicStream *pending_stream = NULL;   /* stream awaiting the player slot */
    /* NOTE: a refused player is a future SEGFAULT in this engine. When
     * CreateAudioPlayer fails, the engine keeps the dead channel object and
     * dereferences it on the next play() call (psp2core-1795923117:
     * playMusic -> Channel::play, fault 0x00043d377f). So anything servicable
     * is SANITIZED and served, never refused; only genuinely unusable requests
     * (null pointers) fail. */
    SLDataLocator_OutputMix *dest=sink->pLocator;
    if (dest->locatorType!=SL_DATALOCATOR_OUTPUTMIX || dest->outputMix!=&mix_object || !mix_realized)
        vita_log("[AUDIO] note: sink is not our output mix (type=%u mix=0x%08X realized=%u) - serving anyway",
                 (unsigned)dest->locatorType,(unsigned)(uintptr_t)dest->outputMix,(unsigned)mix_realized);
    SLuint32 locator=*(const SLuint32 *)src->pLocator;
    SLuint32 ch=2, bits=16, rate=8000000u; /* silent FD placeholder */
    if (locator!=SL_DATALOCATOR_ANDROIDFD) {
        if (!src->pFormat) return SL_RESULT_PARAMETER_INVALID;
    SLDataFormat_PCM *fmt=src->pFormat;
    ch   = (fmt->numChannels==1 || fmt->numChannels==2) ? fmt->numChannels : 2;
    bits = (fmt->bitsPerSample==8 || fmt->bitsPerSample==16) ? fmt->bitsPerSample : 16;
    rate = fmt->samplesPerSec;
    if (rate<8000000u) rate=8000000u; else if (rate>192000000u) rate=192000000u;
    if (fmt->formatType!=SL_DATAFORMAT_PCM || fmt->numChannels!=ch || fmt->bitsPerSample!=bits ||
        fmt->containerSize!=bits || fmt->endianness!=SL_BYTEORDER_LITTLEENDIAN || fmt->samplesPerSec!=rate)
        vita_log("[AUDIO] PCM request sanitized: type=%u ch=%u->%u bits=%u->%u container=%u rate=%u->%u endian=%u",
                 (unsigned)fmt->formatType,(unsigned)fmt->numChannels,(unsigned)ch,(unsigned)fmt->bitsPerSample,
                 (unsigned)bits,(unsigned)fmt->containerSize,(unsigned)fmt->samplesPerSec,(unsigned)rate,
                 (unsigned)fmt->endianness);
    }
    SLuint32 capacity;
    if (locator==SL_DATALOCATOR_ANDROIDFD) {
        /* FD placeholder path first; a real bounded Vorbis stream may replace
         * it just below. The disposition line is emitted AFTER the path is
         * decided, so it never claims a silent fallback on a working stream
         * (the old code logged this before updating `capacity`). */
        SLDataLocator_AndroidFD *fdl=(SLDataLocator_AndroidFD *)src->pLocator;
        capacity=4;
        /* ---- attempt a real bounded Vorbis stream -------------------------
         * Only replaces the placeholder when the source is genuinely Vorbis
         * inside the caller's extent; otherwise the historic behaviour above
         * stays in force, so nothing that works today can regress. */
        unsigned real_rate = 0, real_ch = 0;
        MusicStream *ms = NULL;
        LOCK();
        for (int si = 0; si < NPLAYERS; ++si)
            if (!streams[si].active && !streams[si].zombie) {
                ms = &streams[si];
                memset(ms, 0, sizeof(*ms));
                ms->zombie = 1; /* reserved until attach or validation failure */
                break;
            }
        UNLOCK();
        if (!ms) {
            vita_log("[AUDIO] music stream pool exhausted (live/reserved/quarantined); refusing reuse");
            return SL_RESULT_RESOURCE_ERROR;
        }
        if (ms && fdl->fd >= 0 && fdl->length > 0
            && fdl->offset >= 0
            && fdl->offset <= (SLAint64)INT32_MAX - fdl->length) {
            /* overflow-safe: the Vita's off_t is 32-bit, so the extent must
             * fit inside a signed 32-bit file offset */
            ms->fd        = fdl->fd;
            ms->fd_owned  = 0;                   /* set only if we take it (Vorbis) */
            ms->fd_closed = 0;
            ms->offset    = fdl->offset;
            ms->length    = fdl->length;
            ms->loop      = 0;
            ms->state     = SL_PLAYSTATE_STOPPED;
            ms->generation= 1;
            if (!ms_validate_source(ms, &real_rate, &real_ch)) {
                vita_log("[AUDIO] music: extent is not Vorbis (%lld bytes at %lld) - keeping the compatibility queue",
                         (long long)fdl->length, (long long)fdl->offset);
            } else {
                /* The audio player now solely consumes this fd (the engine hands
                 * it to CreateAudioPlayer and does not read the .ogg itself), so
                 * the player takes ownership and closes it once at teardown.
                 * This is the justified ownership transfer for AUD-FD-1: it stops
                 * the unbounded monotonic descriptor climb (asset fds 4..16 with no
                 * reuse) that the on-device log showed. */
                ms->fd_owned  = 1;
                ms->src_rate = (int)real_rate;
                ms->src_ch   = (int)real_ch;
                ms->active   = 1;
                atomic_fetch_add(&stream_active, 1);
                pending_stream = ms;
                ch=2; bits=16; rate=MIXER_MILLIHERTZ; /* decoded output is 48 kHz stereo */
                capacity=NQUEUE;
                vita_log("[AUDIO] FD locator: fd=%d offset=%lld length=%lld -> streaming Vorbis player (%u-buffer queue)",
                         (int)fdl->fd, (long long)fdl->offset, (long long)fdl->length, (unsigned)capacity);
                vita_log("[AUDIO] music: validated Vorbis %u Hz %u ch in a %lld byte extent -> 48 kHz stereo streaming",
                         real_rate, real_ch, (long long)fdl->length);
            }
            if (!pending_stream)
                vita_log("[AUDIO] FD locator: fd=%d offset=%lld length=%lld -> compatibility queue (fallback: not Vorbis)",
                         (int)fdl->fd, (long long)fdl->offset, (long long)fdl->length);
        }
        if (ms && !pending_stream) { LOCK(); ms->zombie=0; UNLOCK(); }
    } else if (locator==SL_DATALOCATOR_BUFFERQUEUE || locator==SL_DATALOCATOR_ANDROIDSIMPLEBUFFERQUEUE || locator==SL_DATALOCATOR_ANDROIDBUFFERQUEUE) {
        capacity=((SLDataLocator_BufferQueue *)src->pLocator)->numBuffers;
        if (!capacity || capacity>NQUEUE) {
            vita_log("[AUDIO] buffer-queue capacity=%u out of range -> using %d",(unsigned)capacity,4);
            capacity=4;
        }
    } else {
        vita_log("[AUDIO] unknown source locator=%u -> serving as a 4-buffer queue",(unsigned)locator);
        capacity=4;
    }
    for (SLuint32 i=0;i<n;++i)
        if (req[i] && ids[i]!=SL_IID_PLAY && ids[i]!=SL_IID_BUFFERQUEUE && ids[i]!=SL_IID_VOLUME && ids[i]!=SL_IID_PLAYBACKRATE && ids[i]!=SL_IID_EFFECTSEND && ids[i]!=SL_IID_SEEK)
            vita_log("[AUDIO] note: interface %u (%s) requested but not served (player still created)",i,sl_iid_name(ids[i]));
    LOCK();
    for (int i=0;i<NPLAYERS;++i) if (!players[i].used && !players[i].callbacks && !players[i].retiring) {
        Player *p=&players[i]; memset(p,0,sizeof(*p));p->used=1;
        p->object=&object_vt;p->play=&play_vt;p->queue=&queue_vt;p->volume=&volume_vt;p->rate=&rate_vt;
        p->effectsend=&effectsend_vt;p->seek=&seek_vt;
        p->capacity=capacity;p->state=SL_PLAYSTATE_STOPPED;p->channels=ch;p->hz=rate/1000;p->bits=bits;p->speed=1000;p->gain=1;
        if (pending_stream) {
            /* the bounded producer owns this player and feeds its queue */
            pending_stream->zombie = 0;
            pending_stream->owner = p;
            p->stream = pending_stream;
            pending_stream = NULL;
        }
        *out=&p->object;UNLOCK();
        {
            char list[128]; list[0]=0; int off=0;
            for (SLuint32 k=0;k<n;++k) {
                int space=(int)sizeof(list)-off;
                if (space<=1) break;             /* clamp: snprintf returns the would-be length */
                off+=snprintf(list+off,(size_t)space,"%s%s",k?",":"",sl_iid_name(ids[k]));
            }
            vita_log("[AUDIO] PCM player %d: %u Hz, %u ch, %u bits, capacity=%u, interfaces=[%s]",
                     i,p->hz,p->channels,p->bits,p->capacity,n?list:"");
        }
        return 0;
    }
    if (pending_stream) {           /* no player: release the reserved stream */
        pending_stream->active = 0;
        pending_stream->owner = NULL;
        /* Create failed: ownership remains with the caller. */
        pending_stream->fd_owned = 0;
        UNLOCK();
        ms_teardown(pending_stream);
        return SL_RESULT_RESOURCE_ERROR;
    }
    UNLOCK();return SL_RESULT_RESOURCE_ERROR;
}
static SLresult create_player(SLEngineItf self, SLObjectItf *out, SLDataSource *src, SLDataSink *sink, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    SLresult result=create_player_impl(self,out,src,sink,n,ids,req);
    if(result)vita_log("[AUDIO] CreateAudioPlayer rejected: result=%u interfaces=%u mix_realized=%u",(unsigned)result,(unsigned)n,(unsigned)mix_realized);
    return result;
}
static SLresult position(SLPlayItf self, SLmillisecond *out) {
    if(!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); Player *p=OWNER(self,play); *out=(SLmillisecond)(p->position*1000/p->hz); UNLOCK(); return 0;
}
static SLresult stereo_enable(SLVolumeItf self, SLboolean v) { LOCK();OWNER(self,volume)->stereo_enabled=!!v;UNLOCK();return 0; }
static SLresult stereo_enabled(SLVolumeItf self, SLboolean *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_enabled;UNLOCK();return 0; }
static SLresult stereo_set(SLVolumeItf self, SLpermille v) { if(v< -1000 || v>1000)return SL_RESULT_PARAMETER_INVALID;LOCK();OWNER(self,volume)->stereo_position=v;UNLOCK();return 0; }
static SLresult stereo_get(SLVolumeItf self, SLpermille *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_position;UNLOCK();return 0; }
/* Optional operations fail explicitly; no callable interface slot is NULL. */
static SLresult unsupported_object_vt_RegisterCallback(SLObjectItf self, slObjectCallback callback, void * pContext) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static void unsupported_object_vt_AbortAsyncOperation(SLObjectItf self) { (void)self; }
static SLresult unsupported_object_vt_SetPriority(SLObjectItf self, SLint32 priority, SLboolean preemptable) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_object_vt_GetPriority(SLObjectItf self, SLint32 *pPriority, SLboolean *pPreemptable) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_object_vt_SetLossOfControlInterfaces(SLObjectItf self, SLint16 numInterfaces, SLInterfaceID * pInterfaceIDs, SLboolean enabled) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateLEDDevice(SLEngineItf self, SLObjectItf * pDevice, SLuint32 deviceID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateVibraDevice(SLEngineItf self, SLObjectItf * pDevice, SLuint32 deviceID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateAudioRecorder(SLEngineItf self, SLObjectItf * pRecorder, SLDataSource *pAudioSrc, SLDataSink *pAudioSnk, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateMidiPlayer(SLEngineItf self, SLObjectItf * pPlayer, SLDataSource *pMIDISrc, SLDataSource *pBankSrc, SLDataSink *pAudioOutput, SLDataSink *pVibra, SLDataSink *pLEDArray, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateListener(SLEngineItf self, SLObjectItf * pListener, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_Create3DGroup(SLEngineItf self, SLObjectItf * pGroup, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateMetadataExtractor(SLEngineItf self, SLObjectItf * pMetadataExtractor, SLDataSource * pDataSource, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateExtensionObject(SLEngineItf self, SLObjectItf * pObject, void * pParameters, SLuint32 objectID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QueryNumSupportedInterfaces(SLEngineItf self, SLuint32 objectID, SLuint32 * pNumSupportedInterfaces) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QuerySupportedInterfaces(SLEngineItf self, SLuint32 objectID, SLuint32 index, SLInterfaceID * pInterfaceId) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QueryNumSupportedExtensions(SLEngineItf self, SLuint32 * pNumExtensions) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QuerySupportedExtension(SLEngineItf self, SLuint32 index, SLchar * pExtensionName, SLint16 * pNameLength) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_IsExtensionSupported(SLEngineItf self, const SLchar * pExtensionName, SLboolean * pSupported) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_RegisterCallback(SLPlayItf self, slPlayCallback callback, void *pContext) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetCallbackEventsMask(SLPlayItf self, SLuint32 eventFlags) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetCallbackEventsMask(SLPlayItf self, SLuint32 *pEventFlags) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetMarkerPosition(SLPlayItf self, SLmillisecond mSec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_ClearMarkerPosition(SLPlayItf self) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetMarkerPosition(SLPlayItf self, SLmillisecond *pMsec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetPositionUpdatePeriod(SLPlayItf self, SLmillisecond mSec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetPositionUpdatePeriod(SLPlayItf self, SLmillisecond *pMsec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static const struct SLObjectItf_ object_vt={.Realize=realize,.Resume=realize,.GetState=object_state,.GetInterface=get_interface,.Destroy=destroy,.RegisterCallback=unsupported_object_vt_RegisterCallback,.AbortAsyncOperation=unsupported_object_vt_AbortAsyncOperation,.SetPriority=unsupported_object_vt_SetPriority,.GetPriority=unsupported_object_vt_GetPriority,.SetLossOfControlInterfaces=unsupported_object_vt_SetLossOfControlInterfaces};
static const struct SLEngineItf_ engine_vt={.CreateAudioPlayer=create_player,.CreateOutputMix=create_mix,.CreateLEDDevice=unsupported_engine_vt_CreateLEDDevice,.CreateVibraDevice=unsupported_engine_vt_CreateVibraDevice,.CreateAudioRecorder=unsupported_engine_vt_CreateAudioRecorder,.CreateMidiPlayer=unsupported_engine_vt_CreateMidiPlayer,.CreateListener=unsupported_engine_vt_CreateListener,.Create3DGroup=unsupported_engine_vt_Create3DGroup,.CreateMetadataExtractor=unsupported_engine_vt_CreateMetadataExtractor,.CreateExtensionObject=unsupported_engine_vt_CreateExtensionObject,.QueryNumSupportedInterfaces=unsupported_engine_vt_QueryNumSupportedInterfaces,.QuerySupportedInterfaces=unsupported_engine_vt_QuerySupportedInterfaces,.QueryNumSupportedExtensions=unsupported_engine_vt_QueryNumSupportedExtensions,.QuerySupportedExtension=unsupported_engine_vt_QuerySupportedExtension,.IsExtensionSupported=unsupported_engine_vt_IsExtensionSupported};
static const struct SLPlayItf_ play_vt={.SetPlayState=set_play,.GetPlayState=get_play,.GetDuration=duration,.GetPosition=position,.RegisterCallback=unsupported_play_vt_RegisterCallback,.SetCallbackEventsMask=unsupported_play_vt_SetCallbackEventsMask,.GetCallbackEventsMask=unsupported_play_vt_GetCallbackEventsMask,.SetMarkerPosition=unsupported_play_vt_SetMarkerPosition,.ClearMarkerPosition=unsupported_play_vt_ClearMarkerPosition,.GetMarkerPosition=unsupported_play_vt_GetMarkerPosition,.SetPositionUpdatePeriod=unsupported_play_vt_SetPositionUpdatePeriod,.GetPositionUpdatePeriod=unsupported_play_vt_GetPositionUpdatePeriod};
static const struct SLBufferQueueItf_ queue_vt={.Enqueue=enqueue,.Clear=clear,.GetState=queue_state,.RegisterCallback=queue_callback};
static const struct SLVolumeItf_ volume_vt={.SetVolumeLevel=set_volume,.GetVolumeLevel=get_volume,.GetMaxVolumeLevel=max_volume,.SetMute=set_mute,.GetMute=get_mute,.EnableStereoPosition=stereo_enable,.IsEnabledStereoPosition=stereo_enabled,.SetStereoPosition=stereo_set,.GetStereoPosition=stereo_get};
static const struct SLPlaybackRateItf_ rate_vt={.SetRate=set_rate,.GetRate=get_rate,.SetPropertyConstraints=rate_constraints,.GetProperties=rate_properties,.GetCapabilitiesOfRate=rate_caps,.GetRateRange=rate_range};
static const struct SLEffectSendItf_ effectsend_vt={.EnableEffectSend=effectsend_enable,.IsEnabled=effectsend_is_enabled,.SetDirectLevel=effectsend_set_direct_level,.GetDirectLevel=effectsend_get_direct_level,.SetSendLevel=effectsend_set_send_level,.GetSendLevel=effectsend_get_send_level};
static const struct SLSeekItf_ seek_vt={.SetPosition=seek_set_position,.SetLoop=seek_set_loop,.GetLoop=seek_get_loop};
static const struct SLDynamicInterfaceManagementItf_ dyninterface_vt={.AddInterface=dyninterface_add,.RemoveInterface=dyninterface_remove,.ResumeInterface=dyninterface_resume};
static SLresult create_engine(SLObjectItf *out, SLuint32 nopts, const SLEngineOption *opts, SLuint32 nids, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if ((nopts && !opts) || (nids && (!ids || !req))) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<nids;++i) if (req[i] && ids[i]!=SL_IID_ENGINE) return SL_RESULT_FEATURE_UNSUPPORTED;
    if (lock_id<0) {
        lock_id=sceKernelCreateMutex("minz_audio",0,0,NULL);
        if (lock_id<0) return SL_RESULT_RESOURCE_ERROR;
        audio_port=sceAudioOutOpenPort(SCE_AUDIO_OUT_PORT_TYPE_BGM,FRAMES,48000,SCE_AUDIO_OUT_MODE_STEREO);
        if (audio_port<0) { vita_log("[AUDIO] port open failed: 0x%X",audio_port);sceKernelDeleteMutex(lock_id);lock_id=-1;return SL_RESULT_RESOURCE_ERROR; }
        SceUID thread=sceKernelCreateThread("minz_audio",audio_thread,0x10000100,0x10000,0,0,NULL);
        audio_tid=thread;
        int result=thread<0 ? thread : sceKernelStartThread(thread,0,NULL);
        if (result<0) { if(thread>=0)sceKernelDeleteThread(thread);sceAudioOutReleasePort(audio_port);sceKernelDeleteMutex(lock_id);lock_id=-1;return SL_RESULT_RESOURCE_ERROR; }
        vita_log("[AUDIO] 48 kHz stereo PCM mixer started");
        stream_start_thread();          /* bounded Vorbis producer for FD music */
    }
    *out=&engine_object;return 0;
}

SLresult slCreateEngine(SLObjectItf *out, SLuint32 nopts, const SLEngineOption *opts, SLuint32 nids, const SLInterfaceID *ids, const SLboolean *req) {
    while(atomic_flag_test_and_set_explicit(&init_gate,memory_order_acquire)) sceKernelDelayThread(1000);
    SLresult result=create_engine(out,nopts,opts,nids,ids,req);
    atomic_flag_clear_explicit(&init_gate,memory_order_release);
    return result;
}

void audio_report_progress(void) {
    vita_log("[PROGRESS] audio blocks=%u callbacks=%u phase=%u (1=lock 2=mix 3=output 4=dispatch 5=callback)",
        (unsigned)audio_blocks,(unsigned)audio_completions,(unsigned)audio_phase);
}
/* Bounded streaming music counters. Aggregates only - never per sample.
 *
 * Counter units, stated explicitly so the numbers can be read honestly:
 *   decoded  - source samples decoded from Vorbis (before resampling)
 *   packets  - Vorbis frames/packets decoded
 *   resamp   - 48 kHz frames produced by the resampler
 *   enqueued - frames handed to a player's queue
 *   consumed - frames drained by the mixer
 *   read     - bytes read from the source extent, cumulative
 *   probe    - the one-off bytes read to validate the Vorbis headers
 */
void audio_stream_report_progress(void) {
    long long decoded   = atomic_load(&stream_frames_decoded);
    long long packets   = atomic_load(&stream_packets_decoded);
    long long resamp    = atomic_load(&stream_frames_resampled);
    long long enqueued  = atomic_load(&stream_frames_enqueued);
    long long consumed  = atomic_load(&stream_frames_consumed);
    long long bytes     = atomic_load(&stream_bytes_read);
    long long probe     = atomic_load(&stream_bytes_probe);
    unsigned active     = atomic_load(&stream_active);
    unsigned loops      = atomic_load(&stream_loops);
    unsigned under      = atomic_load(&stream_underruns);
    for (int i = 0; i < NPLAYERS; ++i) {
        MusicStream *m = &streams[i];
        if (!m->active) continue;
        const char *tag = m->failed ? " FAILED" : (m->drained ? " DRAINED(eof)" : "");
        vita_log("[STREAM] player %d src=%dHz/%dch produced=%u packets=%u decoded=%lld "
                 "resamp=%lld enqueued=%lld consumed=%lld read=%lld(+%lld probe) "
                 "loops=%u underruns=%u state=%d%s",
                 i, m->src_rate, m->src_ch, m->produced, m->frames, m->decoded_frames,
                 resamp, enqueued, consumed, m->bytes_streamed, probe,
                 m->loops, m->underruns, m->state, tag);
    }
    vita_log("[STREAM] aggregate: players=%u decoded=%lld packets=%lld resamp=%lld "
             "enqueued=%lld consumed=%lld read=%lld(+%lld probe) loops=%u underruns=%u",
             active, decoded, packets, resamp, enqueued, consumed, bytes, probe,
             loops, under);
    {
        char fdl[160];
        if (ndk_shim_asset_fd_report(fdl, (int)sizeof(fdl)) >= 0)
            vita_log("%s", fdl);
    }
}

/* Stage 5 (TIMING-2): the music-stream teardown generation, bumped once per
 * music track the engine opens/closes. main.c polls this to emit a bounded
 * [TIMING] transition marker for each scene/map/shop music change (a proxy:
 * it marks that a new track started, not the exact input-accepted instant). */
int audio_stream_music_generation(void)
{
    return atomic_load(&stream_generation);
}
