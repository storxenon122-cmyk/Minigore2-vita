/* boot03a_policy.h - BOOT-03A bounded image-decoder reference capture.
 *
 * Pure, allocation-free, clock-injected and host-testable, exactly like
 * timing_tool.h / boot01_policy.h / boot02_assets.h. Nothing here does I/O,
 * takes a clock, logs, or touches errno; the device caller (main.c) does those.
 *
 * Purpose (BOOT03A_REPORT.md sections 7-12): capture an equivalence reference
 * corpus for the original image decoder at each startup image call, so BOOT-03B
 * can evaluate whether an alternative decoder / persistent cache can be proven
 * equivalent.
 *
 * Hard rules enforced in this header:
 *  - bounded record count with explicit overflow accounting (never grows);
 *  - checked arithmetic for every dimension and byte count (no overflow, no
 *    multiplication that can wrap);
 *  - a read extent is only derived AFTER checked arithmetic succeeds, and is
 *    additionally clamped by per-image and cumulative caps - a record that
 *    would exceed a cap is SKIPPED, never read partially;
 *  - the decoded output is only READ (digest); never modified, retained or
 *    freed. Engine ownership/lifetime is untouched.
 *  - BOOT-03A-R2: the ENCODED input has its own independent cap. The decoded
 *    caps above say nothing about how many encoded bytes may be hashed, so a
 *    bogus `in_len` could name more bytes than the engine owns. The encoded
 *    digest is now gated by BOOT03A_MAX_ENCODED_BYTES before any read.
 *
 * BOOT-03A-R1 synchronization contract (fixes the four defects recorded in
 * BOOT03A_DEPLOYMENT_BLOCKED.md). Every function below that reads or writes
 * shared capture state MUST be called by a caller that holds the single capture
 * mutex; the caller re-checks its own gate while holding it. The functions are
 * split into two strictly separated phases so the mutex is never held across an
 * expensive digest:
 *
 *   phase 1  boot03a_open_record()  - admission, unique slot + sequence
 *                                     allocation, byte-budget reservation
 *   phase 2  (caller, no lock held) - the digests themselves
 *   phase 3  boot03a_publish()      - completion of the reserved record
 *
 * Record identity is the (slot, seq) pair. The slot index is unique because it
 * is allocated by open_record under the mutex; the sequence is unique because
 * it comes from a monotone allocator. publish() accepts only the exact pair it
 * was handed, and only while that record is still PENDING, so no two threads
 * can reserve or publish into the same record, and no already-settled record
 * can ever be resurrected.
 */
#ifndef MINZ_BOOT03A_POLICY_H
#define MINZ_BOOT03A_POLICY_H
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>
#include <string.h>

/* ---- limits (documented in BOOT03A_REPORT.md section 6) ----------------- *
 * Records: expected ~12 startup image calls (verified in BOOT-02 hardware
 *   evidence); hard maximum 24 with overflow accounting, so a pathological
 *   launch cannot grow the table or the log.
 * Per-image read extent: derived from the verified image inventory
 *   (evidence/boot03/image-inventory.json) whose largest decoded output is
 *   2048 * 2048 * 4 = 16 MiB.
 * Cumulative read extent: 12 x 16 MiB, matching the expected startup count.
 * ACCOUNTING NOTE (BOOT-03A-R1 section 6): the cumulative budget covers the
 * DECODED read extent only, i.e. the bytes actually fed to the output digest.
 * The encoded input length is recorded per record and totalled as in_bytes, but
 * it is deliberately NOT charged against the 192 MiB cap: encoded sizes are
 * bounded by the shipped assets, they are not the digest cost this cap defends
 * against, and charging them would cause spurious skips. out_reserved is the
 * live reservation figure the cap is tested against; out_bytes is the
 * cumulative amount actually hashed. */
#define BOOT03A_MAX_RECORDS      24
#define BOOT03A_MAX_IMAGE_BYTES  (16ull * 1024ull * 1024ull)
#define BOOT03A_MAX_TOTAL_BYTES  (192ull * 1024ull * 1024ull)
/* Independent encoded-input cap (BOOT-03A-R2).
 *
 * Derivation, from evidence/boot03/image-inventory.json (19 PNG/JPEG files):
 *   largest encoded asset  3,851,126 bytes  (3.673 MiB, Texture2048/StoreAtlas.png)
 *   every other asset      smaller
 * A 16 MiB cap therefore covers the whole verified inventory with 4.36x
 * headroom, and is symmetric with BOOT03A_MAX_IMAGE_BYTES. A 4 MiB cap would
 * leave only 1.09x headroom and a single larger asset shipped later would
 * start producing spurious skips, so 16 MiB was chosen.
 *
 * This cap constrains DIAGNOSTIC HASHING ONLY. It never rejects or alters the
 * original engine decoder call, which still receives the original arguments
 * and whose return value is still forwarded unchanged. */
#define BOOT03A_MAX_ENCODED_BYTES (16ull * 1024ull * 1024ull)

/* skip reasons (stable, so the report can be parsed without ambiguity) */
#define BOOT03A_SKIP_NONE          0
#define BOOT03A_SKIP_TABLE_FULL    1
#define BOOT03A_SKIP_PER_IMAGE     2
#define BOOT03A_SKIP_TOTAL         3
#define BOOT03A_SKIP_OVERFLOW      4
#define BOOT03A_SKIP_NULL_OUT      5
#define BOOT03A_SKIP_BAD_PARAMS    6
#define BOOT03A_SKIP_FAILED        7
#define BOOT03A_SKIP_FROZEN        8
#define BOOT03A_SKIP_INPUT_CAP     9    /* encoded input over the R2 cap  */
#define BOOT03A_SKIP_INPUT_INVALID 10   /* NULL / non-positive encoded len */

/* Highest defined skip reason, so a test can iterate the whole range. */
#define BOOT03A_SKIP_MAX BOOT03A_SKIP_INPUT_INVALID

/* Record lifecycle. An admitted record is in exactly one state at any moment,
 * and every transition is made while the caller holds the capture mutex. A
 * PENDING record is never serialized as a successful capture: the report code
 * only ever prints PENDING as "capture=pending", and freeze() settles every
 * PENDING record before any report is emitted. */
#define BOOT03A_ST_PENDING    0    /* slot reserved, digests not yet published */
#define BOOT03A_ST_COMPLETED  1    /* digests published: a valid reference     */
#define BOOT03A_ST_SKIPPED    2    /* settled without digests (reason in skip) */

typedef struct {
    uint32_t seq;                /* unique identity allocated at admission   */
    int      state;              /* BOOT03A_ST_*                             */
    int      skip;               /* BOOT03A_SKIP_* when state == SKIPPED     */
    uint32_t in_len;             /* encoded input length (bytes)             */
    uint32_t out_w, out_h;       /* decoded dimensions from the decoder      */
    int32_t  out_comp;           /* reported SOURCE channel count            */
    int32_t  req_comp;           /* REQUESTED output channels                */
    int32_t  eff_comp;           /* effective output channels produced       */
    uint64_t out_len;            /* checked decoded byte extent (reserved)   */
    uint64_t decode_us;          /* ORIGINAL decoder duration only           */
    uint64_t digest_in_us;       /* input digest cost, measured separately   */
    uint64_t digest_out_us;      /* output digest cost, measured separately   */
    uint8_t  in_sha32[32];       /* SHA-256 of the exact encoded input       */
    uint8_t  out_sha32[32];      /* SHA-256 of the decoded pixel buffer      */
} Boot03aImage;

typedef struct {
    Boot03aImage rec[BOOT03A_MAX_RECORDS];
    unsigned     count;          /* slots admitted (any state)               */
    unsigned     valid_count;    /* COMPLETED records                        */
    unsigned     overflow;       /* calls that found no free record slot     */
    unsigned     next_seq;       /* monotone sequence allocator (1-based)    */
    uint64_t     in_bytes;       /* cumulative ENCODED bytes hashed          */
    uint64_t     out_bytes;      /* cumulative DECODED bytes hashed          */
    uint64_t     out_reserved;   /* DECODED bytes reserved, not yet hashed   */
    uint64_t     decode_us;      /* cumulative original decoder time         */
    uint64_t     digest_in_us;   /* cumulative input digest time             */
    uint64_t     digest_out_us;  /* cumulative output digest time            */
    uint64_t     skipped;        /* skipped calls + settled records          */
    int          enabled;        /* 1 while the startup window is open       */
    int          reported;
} Boot03aCapture;

static inline void boot03a_capture_init(Boot03aCapture *c)
{
    if (!c) return;
    memset(c, 0, sizeof(*c));
}

/* stbi contract: a zero request means "give me the source channel count";
 * otherwise the requested count is what the decoder produced. Deriving this
 * wrong would mis-size the read extent, so it is computed here, once. */
static inline int32_t boot03a_effective_channels(int32_t req_comp, int32_t src_comp)
{
    if (req_comp > 0) return req_comp;
    if (src_comp > 0) return src_comp;
    return 0;
}

/* Checked w * h * channels with saturation to BOOT03A_MAX_IMAGE_BYTES+1 so a
 * failure is distinguishable from a legitimate length, and never wraps. */
static inline uint64_t boot03a_expected_len(uint32_t w, uint32_t h, int32_t channels)
{
    if (!w || !h || channels <= 0) return 0;
    if (w > 0xFFFFFFFFu / (uint64_t)h) return UINT64_MAX;
    uint64_t pixels = (uint64_t)w * (uint64_t)h;
    if (pixels > UINT64_MAX / (uint64_t)(unsigned)channels) return UINT64_MAX;
    uint64_t bytes = pixels * (uint64_t)(unsigned)channels;
    return bytes;
}

/* Saturating total-bytes update; returns 0 if the cumulative cap would be
 * crossed (the record must then be skipped, not truncated). */
static inline int boot03a_reserve_total(uint64_t *total, uint64_t add)
{
    if (!total) return 0;
    if (add > BOOT03A_MAX_TOTAL_BYTES || *total > BOOT03A_MAX_TOTAL_BYTES - add)
        return 0;
    *total += add;
    return 1;
}

/* Give a reserved byte budget back. Saturating downwards, so a double release
 * can never wrap the accumulator below zero. */
static inline void boot03a_release_reserved(uint64_t *reserved, uint64_t bytes)
{
    if (!reserved) return;
    if (*reserved >= bytes) *reserved -= bytes;
    else *reserved = 0;
}

/* Human-readable skip reason (bounded, no allocation). */
static inline const char *boot03a_skip_name(int skip)
{
    switch (skip) {
    case BOOT03A_SKIP_TABLE_FULL: return "table_full";
    case BOOT03A_SKIP_PER_IMAGE:  return "per_image_cap";
    case BOOT03A_SKIP_TOTAL:      return "total_cap";
    case BOOT03A_SKIP_OVERFLOW:   return "arithmetic_overflow";
    case BOOT03A_SKIP_NULL_OUT:   return "null_output";
    case BOOT03A_SKIP_BAD_PARAMS: return "bad_dimensions";
    case BOOT03A_SKIP_FAILED:     return "decoder_failed";
    case BOOT03A_SKIP_FROZEN:     return "frozen_after_startup";
    case BOOT03A_SKIP_INPUT_CAP:    return "encoded_input_cap";
    case BOOT03A_SKIP_INPUT_INVALID: return "encoded_input_invalid";
    default:                      return "none";
    }
}

/* BOOT-03A-R2: decide whether an encoded input may be hashed at all.
 *
 * Three conditions, all of which must hold before a single byte is read:
 *   1. the encoded pointer is non-NULL;
 *   2. the length is strictly positive;
 *   3. the length is within BOOT03A_MAX_ENCODED_BYTES.
 *
 * Returns 1 when the input is safe to hash; 0 otherwise, with the precise
 * reason in *reason_out (0 when accepted). This is the gate the caller applies
 * BEFORE calling boot03a_sha256(); it never truncates and never hashes
 * partially, so an oversized input cannot reach the digest function at all.
 *
 * `in_len` arrives as the engine's own int argument. On the Vita target size_t
 * is 32-bit, so a strictly positive int always converts to size_t without
 * loss; the cap check is performed on the uint64_t value so the comparison is
 * done at full width on every target. */
static inline int boot03a_encoded_length_ok(const void *encoded, int in_len,
                                            int *reason_out)
{
    if (reason_out) *reason_out = 0;
    if (!encoded || in_len <= 0) {
        if (reason_out) *reason_out = BOOT03A_SKIP_INPUT_INVALID;
        return 0;
    }
    if ((uint64_t)(uint32_t)in_len > BOOT03A_MAX_ENCODED_BYTES) {
        if (reason_out) *reason_out = BOOT03A_SKIP_INPUT_CAP;
        return 0;
    }
    return 1;
}

/* PHASE 1 - admit one call: reserve a UNIQUE record slot and sequence, and
 * reserve its decoded byte budget. Returns 1 when the record was admitted (the
 * caller then computes the digests and calls publish() with exactly this slot
 * and seq), or 0 when the call must be skipped, with the reason in *skip_out.
 *
 * `decoded` is only tested for NULL; it is never dereferenced here. No digest,
 * no clock, no logging and no I/O happens in this function, so it is safe to
 * call while holding the capture mutex. Never writes out of bounds; never
 * mutates the caller's data. */
static inline int boot03a_open_record(Boot03aCapture *c, uint32_t in_len,
                                      uint32_t out_w, uint32_t out_h,
                                      int32_t out_comp, int32_t req_comp,
                                      const void *decoded, uint64_t decode_us,
                                      unsigned *slot_out, uint32_t *seq_out,
                                      int *skip_out)
{
    if (skip_out) *skip_out = BOOT03A_SKIP_NONE;
    if (slot_out) *slot_out = 0;
    if (seq_out) *seq_out = 0;
    if (!c) return 0;
    /* Freeze defence: the device caller also re-checks its gate under the same
     * mutex, but the policy enforces the window itself so the totals can never
     * describe anything beyond startup. */
    if (!c->enabled) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_FROZEN; return 0; }
    if (!decoded) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_NULL_OUT; return 0; }
    if (!out_w || !out_h) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_BAD_PARAMS; return 0; }

    int32_t eff = boot03a_effective_channels(req_comp, out_comp);
    if (eff <= 0) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_BAD_PARAMS; return 0; }
    uint64_t want = boot03a_expected_len(out_w, out_h, eff);
    if (want == 0) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_BAD_PARAMS; return 0; }
    if (want == UINT64_MAX) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_OVERFLOW; return 0; }
    if (want > BOOT03A_MAX_IMAGE_BYTES) { c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_PER_IMAGE; return 0; }
    /* Reserve the budget BEFORE taking a slot, so concurrent admissions can
     * never jointly overshoot the cumulative cap. */
    if (!boot03a_reserve_total(&c->out_reserved, want)) {
        c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_TOTAL; return 0;
    }
    if (c->count >= BOOT03A_MAX_RECORDS) {
        /* table saturated: give the reservation back, capture nothing more */
        boot03a_release_reserved(&c->out_reserved, want);
        c->overflow++; c->skipped++; if (skip_out) *skip_out = BOOT03A_SKIP_TABLE_FULL; return 0;
    }

    unsigned slot = c->count;
    Boot03aImage *r = &c->rec[slot];
    memset(r, 0, sizeof(*r));
    r->seq = ++c->next_seq;              /* unique while the caller holds */
    r->state = BOOT03A_ST_PENDING;
    r->in_len = in_len;
    r->out_w = out_w;
    r->out_h = out_h;
    r->out_comp = out_comp;
    r->req_comp = req_comp;
    r->eff_comp = eff;
    r->out_len = want;
    r->decode_us = decode_us;
    c->count = slot + 1u;
    c->decode_us += decode_us;
    if (slot_out) *slot_out = slot;
    if (seq_out) *seq_out = r->seq;
    if (skip_out) *skip_out = BOOT03A_SKIP_NONE;
    return 1;                     /* caller now hashes, then calls publish() */
}

/* PHASE 3 - complete a reserved record. Safe to call while holding the capture
 * mutex: it copies 32-byte digests and accumulates counters, nothing else.
 * Returns 1 when the record became a valid reference, 0 when it was settled as
 * skipped or ignored.
 *
 * Ignored (returns 0, changes nothing) when the (slot, seq) pair is not the
 * one this thread reserved, or when the record has already been settled by a
 * freeze - so a late completion can never resurrect, double-count, or publish
 * into a record another thread settled.
 *
 * `fail_reason` (BOOT-03A-R2) lets the caller name WHY a record cannot be
 * completed - e.g. BOOT03A_SKIP_INPUT_CAP when the encoded input was over the
 * independent cap and was therefore never hashed. It takes precedence over the
 * generic digest-failure reason so the log records the specific cause. 0 keeps
 * the previous behaviour. A record is only ever COMPLETED when both digests
 * succeeded, so a skipped or incomplete digest can never be published as a
 * valid reference. */
static inline int boot03a_publish(Boot03aCapture *c, unsigned slot, uint32_t seq,
                                  const uint8_t in_sha32[32],
                                  const uint8_t out_sha32[32],
                                  uint64_t digest_in_us, uint64_t digest_out_us,
                                  int ok_in, int ok_out, int fail_reason)
{
    if (!c || slot >= BOOT03A_MAX_RECORDS) return 0;
    Boot03aImage *r = &c->rec[slot];
    /* Identity check first: only the reserving thread, only once. */
    if (r->state != BOOT03A_ST_PENDING || r->seq != seq) return 0;

    int reason = 0;
    if (fail_reason)          reason = fail_reason;        /* caller's precise reason */
    else if (!ok_in || !ok_out) reason = BOOT03A_SKIP_FAILED;  /* digests failed   */
    else if (!c->enabled)     reason = BOOT03A_SKIP_FROZEN;    /* window closed    */

    if (reason) {
        /* Settle without publishing. The reservation is released so the budget
         * never leaks past startup, and the record is reported as skipped. */
        r->state = BOOT03A_ST_SKIPPED;
        r->skip = reason;
        c->skipped++;
        boot03a_release_reserved(&c->out_reserved, r->out_len);
        return 0;
    }

    memcpy(r->in_sha32, in_sha32, 32);
    memcpy(r->out_sha32, out_sha32, 32);
    r->digest_in_us = digest_in_us;
    r->digest_out_us = digest_out_us;
    c->digest_in_us += digest_in_us;
    c->digest_out_us += digest_out_us;
    r->state = BOOT03A_ST_COMPLETED;
    c->valid_count++;
    c->in_bytes += r->in_len;
    c->out_bytes += r->out_len;
    boot03a_release_reserved(&c->out_reserved, r->out_len);
    return 1;
}

/* Close the startup window: late completions are rejected, matching BOOT-02's
 * freeze semantics so totals describe startup, not the whole session.
 *
 * Every PENDING (in-flight) record is settled here as SKIPPED/frozen, and its
 * byte reservation released. A publisher that arrives afterwards finds a
 * non-PENDING record and changes nothing, so freeze racing an in-flight
 * capture can neither double-count a record nor serialize it as successful. */
static inline void boot03a_freeze(Boot03aCapture *c)
{
    if (!c) return;
    c->enabled = 0;
    for (unsigned i = 0; i < c->count && i < BOOT03A_MAX_RECORDS; ++i) {
        Boot03aImage *r = &c->rec[i];
        if (r->state != BOOT03A_ST_PENDING) continue;
        r->state = BOOT03A_ST_SKIPPED;
        r->skip = BOOT03A_SKIP_FROZEN;
        c->skipped++;
        boot03a_release_reserved(&c->out_reserved, r->out_len);
    }
}

/* Records still in flight. Zero after a freeze, and reported explicitly so a
 * pending record can never be mistaken for a completed one. */
static inline unsigned boot03a_pending_count(const Boot03aCapture *c)
{
    unsigned n = 0;
    if (!c) return 0;
    for (unsigned i = 0; i < c->count && i < BOOT03A_MAX_RECORDS; ++i)
        if (c->rec[i].state == BOOT03A_ST_PENDING) ++n;
    return n;
}

/* ---- reporting (bounded, deterministic; caller owns the output buffer) ---- */
static inline void boot03a_hex32(const uint8_t d[32], char *out, size_t cap)
{
    if (!out || cap < 65) { if (out && cap) out[0] = 0; return; }
    static const char hx[] = "0123456789abcdef";
    for (int i = 0; i < 32; ++i) {
        out[2*i]   = hx[(d[i] >> 4) & 0xF];
        out[2*i+1] = hx[d[i] & 0xF];
    }
    out[64] = 0;
}

/* One line per record: `[BOOT03A] image seq=.. ...`
 * A PENDING record is reported as capture=pending and NEVER as valid. */
static inline void boot03a_record_line(const Boot03aImage *r, char *out, size_t cap)
{
    if (!out || !cap) return;
    if (!r) { out[0] = 0; return; }
    char in[65], od[65];
    boot03a_hex32(r->in_sha32, in, sizeof(in));
    boot03a_hex32(r->out_sha32, od, sizeof(od));
    if (r->state == BOOT03A_ST_COMPLETED) {
        snprintf(out, cap,
            "[BOOT03A] image seq=%u in_len=%u in_sha256=%s out=%ux%u src_comp=%d req_comp=%d eff_comp=%d "
            "out_len=%llu out_sha256=%s decode_us=%llu digest_in_us=%llu digest_out_us=%llu capture=valid",
            (unsigned)r->seq, (unsigned)r->in_len, in,
            (unsigned)r->out_w, (unsigned)r->out_h,
            (int)r->out_comp, (int)r->req_comp, (int)r->eff_comp,
            (unsigned long long)r->out_len, od,
            (unsigned long long)r->decode_us,
            (unsigned long long)r->digest_in_us,
            (unsigned long long)r->digest_out_us);
    } else if (r->state == BOOT03A_ST_PENDING) {
        snprintf(out, cap,
            "[BOOT03A] image seq=%u in_len=%u out=%ux%u src_comp=%d req_comp=%d eff_comp=%d "
            "capture=pending out_len=%llu decode_us=%llu",
            (unsigned)r->seq, (unsigned)r->in_len,
            (unsigned)r->out_w, (unsigned)r->out_h,
            (int)r->out_comp, (int)r->req_comp, (int)r->eff_comp,
            (unsigned long long)r->out_len,
            (unsigned long long)r->decode_us);
    } else {
        snprintf(out, cap,
            "[BOOT03A] image seq=%u in_len=%u out=%ux%u src_comp=%d req_comp=%d eff_comp=%d "
            "capture=skipped reason=%s decode_us=%llu",
            (unsigned)r->seq, (unsigned)r->in_len,
            (unsigned)r->out_w, (unsigned)r->out_h,
            (int)r->out_comp, (int)r->req_comp, (int)r->eff_comp,
            boot03a_skip_name(r->skip), (unsigned long long)r->decode_us);
    }
}

/* Summary line body (no newline): expected/actual, valid, skipped, overflow,
 * in-flight, reservations. */
static inline void boot03a_summary(const Boot03aCapture *c, char *out, size_t cap)
{
    if (!out || !cap) return;
    if (!c) { out[0] = 0; return; }
    snprintf(out, cap,
        "expected_calls~12 max_records=%d admitted=%u valid=%u skipped=%llu overflow=%u pending=%u "
        "in_bytes_hashed=%llu out_bytes_hashed=%llu out_bytes_reserved=%llu decode_us=%llu "
        "digest_in_us=%llu digest_out_us=%llu per_image_cap=%llu total_cap=%llu",
        BOOT03A_MAX_RECORDS, (unsigned)c->count, (unsigned)c->valid_count,
        (unsigned long long)c->skipped, (unsigned)c->overflow,
        (unsigned)boot03a_pending_count(c),
        (unsigned long long)c->in_bytes, (unsigned long long)c->out_bytes,
        (unsigned long long)c->out_reserved,
        (unsigned long long)c->decode_us, (unsigned long long)c->digest_in_us,
        (unsigned long long)c->digest_out_us,
        (unsigned long long)BOOT03A_MAX_IMAGE_BYTES,
        (unsigned long long)BOOT03A_MAX_TOTAL_BYTES);
}

#endif /* MINZ_BOOT03A_POLICY_H */