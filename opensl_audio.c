/* OpenSL PCM buffer-queue backend. Official Android headers define every slot. */
#include "third_party/SLES/OpenSLES.h"
#include "third_party/SLES/OpenSLES_Android.h"   /* SL_DATALOCATOR_ANDROIDFD for music streaming */
#include <psp2/audioout.h>
#include <psp2/kernel/threadmgr.h>
#include <stdint.h>
#include <stddef.h>
#include <string.h>
#include <math.h>
#include <stdatomic.h>
#include <stdio.h>   /* snprintf for the player interface list log */
extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));
#define NPLAYERS 32
#define NQUEUE 8
#define FRAMES 256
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
    int used, callbacks, executing;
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
    slBufferQueueCallback callback;
    void *context;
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
    LOCK(); Player *p=OWNER(self,object); p->used=0; p->count=0; p->callback=NULL; ++p->generation;
    while (p->executing && sceKernelGetThreadId()!=audio_tid) { UNLOCK(); sceKernelDelayThread(1000); LOCK(); }
    UNLOCK();
    vita_log("[AUDIO] PCM player destroyed (generation=%u callbacks_pending=%u)",(unsigned)p->generation,(unsigned)p->callbacks);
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
    LOCK(); OWNER(self,play)->state=state; UNLOCK(); return 0;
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
    unsigned n=(p->head+p->count)%NQUEUE; p->data[n]=buf; p->bytes[n]=size; ++p->count;
    UNLOCK(); return 0;
}
static SLresult clear(SLBufferQueueItf self) { LOCK(); Player *p=OWNER(self,queue); ++p->generation;p->count=0;p->head=0;p->cursor=0;p->played=0;
    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}UNLOCK();return 0; }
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
    static unsigned logged;
    (void)seekMode;
    p->cursor = 0;
    if (++logged <= 4)
        vita_log("[AUDIO] seek to %d ms -> restart head buffer (mid-buffer seek unsupported)", pos);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_set_loop(SLSeekItf self, SLboolean loopEnable, SLmillisecond startPos, SLmillisecond endPos)
{
    Player *p = OWNER(self,seek);
    static unsigned logged;
    p->loop_enabled = !!loopEnable;
    (void)startPos; (void)endPos;
    if (++logged <= 4)
        vita_log("[AUDIO] SetLoop(enable=%d) stored; seamless looping is not supported", (int)loopEnable);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_get_loop(SLSeekItf self, SLboolean *pLoopEnabled, SLmillisecond *pStartPos, SLmillisecond *pEndPos)
{
    Player *p = OWNER(self,seek);
    if (pLoopEnabled) *pLoopEnabled = p->loop_enabled;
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
    if ((n && (!ids || !req)) || !sink || !sink->pLocator || !src || !src->pFormat || !src->pLocator) return SL_RESULT_PARAMETER_INVALID;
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
    SLDataFormat_PCM *fmt=src->pFormat;
    SLuint32 ch   = (fmt->numChannels==1 || fmt->numChannels==2) ? fmt->numChannels : 2;
    SLuint32 bits = (fmt->bitsPerSample==8 || fmt->bitsPerSample==16) ? fmt->bitsPerSample : 16;
    SLuint32 rate = fmt->samplesPerSec;
    if (rate<8000000u) rate=8000000u; else if (rate>192000000u) rate=192000000u;
    if (fmt->formatType!=SL_DATAFORMAT_PCM || fmt->numChannels!=ch || fmt->bitsPerSample!=bits ||
        fmt->containerSize!=bits || fmt->endianness!=SL_BYTEORDER_LITTLEENDIAN || fmt->samplesPerSec!=rate)
        vita_log("[AUDIO] PCM request sanitized: type=%u ch=%u->%u bits=%u->%u container=%u rate=%u->%u endian=%u",
                 (unsigned)fmt->formatType,(unsigned)fmt->numChannels,(unsigned)ch,(unsigned)fmt->bitsPerSample,
                 (unsigned)bits,(unsigned)fmt->containerSize,(unsigned)fmt->samplesPerSec,(unsigned)rate,
                 (unsigned)fmt->endianness);
    SLuint32 locator=*(SLuint32 *)src->pLocator;
    SLuint32 capacity;
    if (locator==SL_DATALOCATOR_ANDROIDFD) {
        /* Android file-descriptor locator - this is how the engine streams
         * music. The engine asked AAsset_openFileDescriptor() first (the shim
         * now hands back the asset's real fd) and passes that fd here. With a
         * PCM format the engine decodes the .ogg itself (libvorbis is linked
         * into libminigore2.so) and enqueues samples, so a normal buffer-queue
         * player is exactly what it needs. REFUSING this locator used to make
         * xt::SoundSystem::playMusic() hand xt::Channel::play() a dead channel
         * and segfault (psp2core fault 0x00043d377f, MINZ00001 - the same crash
         * reported on Vita Slim, Phat/OLED and PSTV). */
        SLDataLocator_AndroidFD *fdl=(SLDataLocator_AndroidFD *)src->pLocator;
        capacity=4;
        vita_log("[AUDIO] FD locator: fd=%d offset=%lld length=%lld -> serving as a %u-buffer queue",
                 (int)fdl->fd,(long long)fdl->offset,(long long)fdl->length,(unsigned)capacity);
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
    for (int i=0;i<NPLAYERS;++i) if (!players[i].used && !players[i].callbacks) {
        Player *p=&players[i]; memset(p,0,sizeof(*p));p->used=1;
        p->object=&object_vt;p->play=&play_vt;p->queue=&queue_vt;p->volume=&volume_vt;p->rate=&rate_vt;
        p->effectsend=&effectsend_vt;p->seek=&seek_vt;
        p->capacity=capacity;p->state=SL_PLAYSTATE_STOPPED;p->channels=ch;p->hz=rate/1000;p->bits=bits;p->speed=1000;p->gain=1;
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
