/* boot01_policy.h - BOOT-01 startup instrumentation: pure, allocation-free.
 *
 * Same contract as timing_tool.h: the monotonic microsecond clock is INJECTED
 * by the caller (main.c / ndk_shim.c pass sceKernelGetProcessTimeWide(); the
 * host test passes synthetic values), so everything here is deterministic and
 * host-testable with no OS, clock or Vita dependency. Header-only `static
 * inline` keeps it out of the CMake source list and the build_all.sh snapshot.
 *
 * Purpose (BOOT-01 §10): the MEM-02 startup proxy ("first main-loop frame with
 * input pumped") cannot attribute wall-clock time. These helpers add bounded
 * phase markers plus asset-open accounting so a hardware run produces a real
 * breakdown instead of a single 51.xx second number.
 *
 * Hard rules enforced here:
 *  - no allocation; bounded tables with checked indexes;
 *  - no logging and no I/O: the caller formats and emits one line per phase;
 *  - no wall clock: only the injected monotonic value is used;
 *  - aggregate output only (nothing is emitted per file operation).
 */
#ifndef MINZ_BOOT01_POLICY_H
#define MINZ_BOOT01_POLICY_H
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>   /* snprintf only; guarded and bounded */

/* ---------------------------------------------------------------- phases -- */
#define BOOT01_MAX_PHASES 24

/* Phase ids: the device contract shared by main.c, ndk_shim.c and bridge.c.
 * They only index the table; the *device* supplies names when it logs.
 * Ordered along the real startup path so deltas form a readable breakdown. */
#define BOOT01_PHASE_MAIN_ENTRY        0   /* process entry (baseline)       */
#define BOOT01_PHASE_LOGGER_READY      1   /* log dir + mutex ready          */
#define BOOT01_PHASE_SHADER_COMPILER   2   /* vitaShaRK loaded               */
#define BOOT01_PHASE_GL_INIT           3   /* vglInitExtended                */
#define BOOT01_PHASE_GL_FIRST_SWAP     4   /* first clear + swap             */
#define BOOT01_PHASE_NDK_SHIM          5   /* shim table built               */
#define BOOT01_PHASE_SO_LOAD           6   /* engine .so mapped              */
#define BOOT01_PHASE_SO_RELOCATE       7   /* dynamic relocations applied    */
#define BOOT01_PHASE_SO_LINK_RESOLVE   8   /* imports + hooks resolved       */
#define BOOT01_PHASE_INIT_ARRAY        9   /* static constructors run        */
#define BOOT01_PHASE_ACTIVITY_CREATE  10   /* ANativeActivity_onCreate done  */
#define BOOT01_PHASE_ACTIVITY_HANDOFF 11   /* glue/thread warm-up wait      */
#define BOOT01_PHASE_LIFECYCLE        12   /* lifecycle dispatched           */
#define BOOT01_PHASE_FIRST_ASSET      13   /* engine's first asset open      */
#define BOOT01_PHASE_MAIN_LOOP        14   /* main pump loop entered         */
#define BOOT01_PHASE_FIRST_FRAME      15   /* first presented frame          */
#define BOOT01_PHASE_ENGINE_READY     16   /* existing "input pumped" proxy  */
#define BOOT01_PHASE_COUNT            17

typedef struct {
    int      id;        /* BOOT01_PHASE_* ; -1 = unused slot */
    int      recorded;  /* 0 = not yet completed, 1 = completed (first wins) */
    uint64_t elapsed;   /* us since the injected launch baseline */
} Boot01Phase;

typedef struct {
    Boot01Phase v[BOOT01_MAX_PHASES];
    int         n;         /* valid slot count */
    uint64_t    base;      /* launch baseline, us (monotonic) */
    int         complete;  /* 1 = startup window closed, markers ignored */
} Boot01Phases;

static inline void boot01_phases_init(Boot01Phases *p, uint64_t base)
{
    if (!p) return;
    for (int i = 0; i < BOOT01_MAX_PHASES; ++i) {
        p->v[i].id = -1; p->v[i].recorded = 0; p->v[i].elapsed = 0;
    }
    p->n = BOOT01_MAX_PHASES;
    p->base = base;
    p->complete = 0;
}

/* Record the completion of a phase. Idempotent: the first call wins, so a
 * duplicate marker can never overwrite a recorded phase. Returns 1 when the
 * phase was recorded, 0 when the call was ignored. */
static inline int boot01_phase_mark(Boot01Phases *p, int id, uint64_t now)
{
    if (!p || id < 0 || id >= BOOT01_MAX_PHASES) return 0;
    if (p->complete) return 0;
    Boot01Phase *s = &p->v[id];
    if (s->recorded) return 0;
    s->id = id;
    s->recorded = 1;
    s->elapsed = now >= p->base ? now - p->base : 0;
    return 1;
}

static inline int boot01_phase_is_marked(const Boot01Phases *p, int id)
{
    if (!p || id < 0 || id >= BOOT01_MAX_PHASES) return 0;
    return p->v[id].recorded;
}

static inline uint64_t boot01_phase_elapsed(const Boot01Phases *p, int id)
{
    if (!p || id < 0 || id >= BOOT01_MAX_PHASES) return 0;
    return p->v[id].recorded ? p->v[id].elapsed : 0;
}

/* Stop accepting markers: the startup window is closed. */
static inline void boot01_phases_freeze(Boot01Phases *p)
{
    if (p) p->complete = 1;
}

/* ------------------------------------------------------- asset accounting -- */
/* Bounded per-path accounting for the startup window only. One slot per
 * distinct path hash; a full table reports an overflow count instead of
 * growing. elapsed_us is the cost of THIS open alone, measured by the caller
 * around the real file operation, so it includes Vita filesystem latency
 * (open + read), not just a memcpy. */
#define BOOT01_ASSET_SLOTS 128
#define BOOT01_TOPN        5

typedef struct {
    uint32_t hash;      /* 0 = empty slot */
    uint32_t count;     /* opens of this path (loaded + probe) */
    uint32_t loads;     /* opens that succeeded */
    uint32_t probes;    /* opens that failed (expected optional fallback) */
    uint64_t bytes;     /* bytes delivered by successful opens */
    uint64_t worst_us;  /* slowest single open of this path */
    uint64_t total_us;  /* total time inside this path's opens */
} Boot01AssetSlot;

typedef struct {
    Boot01AssetSlot slot[BOOT01_ASSET_SLOTS];
    uint32_t        opens_ok;
    uint32_t        opens_probe;
    uint64_t        bytes_ok;
    uint64_t        time_ok_us;    /* spent inside successful opens */
    uint64_t        time_probe_us; /* spent inside failed probes */
    uint32_t        distinct;      /* distinct paths seen, incl. overflow */
    uint32_t        overflow;      /* distinct paths that found no slot */
    /* Longest wall-clock interval with NO asset open at all while tracking was
     * enabled. `gap_after` names the open that ENDED the gap, so a silent
     * engine block (CPU work, no file access) is attributable to the point it
     * resumed. A busy engine that never touches files shows a gap bounded only
     * by startup length - exactly the signal wanted. */
    uint64_t        gap_us;
    uint32_t        gap_after;     /* hash of the open that ended the gap */
    uint64_t        gap_end;       /* monotonic instant of that open */
    int             enabled;
    int             reported;
} Boot01Assets;

static inline void boot01_assets_init(Boot01Assets *a)
{
    if (!a) return;
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) {
        a->slot[i].hash = 0; a->slot[i].count = 0; a->slot[i].loads = 0;
        a->slot[i].probes = 0; a->slot[i].bytes = 0;
        a->slot[i].worst_us = 0; a->slot[i].total_us = 0;
    }
    a->opens_ok = 0; a->opens_probe = 0;
    a->bytes_ok = 0; a->time_ok_us = 0; a->time_probe_us = 0;
    a->distinct = 0; a->overflow = 0;
    a->gap_us = 0; a->gap_after = 0; a->gap_end = 0;
    a->enabled = 0; a->reported = 0;
}

/* FNV-1a over a NUL-terminated path. Pure; a table key only - never used as a
 * cache identity or security value. */
static inline uint32_t boot01_hash_path(const char *s)
{
    uint32_t h = 2166136261u;
    if (!s) return 0;
    for (const unsigned char *p = (const unsigned char *)s; *p; ++p) {
        h ^= (uint32_t)*p;
        h *= 16777619u;
    }
    return h ? h : 1u;
}

/* Store a bounded display name for one slot: the basename of `path`, truncated
 * to fit. Pure string work, no allocation; the device caller invokes this only
 * when it first records a path, never per operation. */
static inline void boot01_asset_basename(const char *path, char *out, size_t cap)
{
    if (!out || !cap) return;
    out[0] = 0;
    if (!path) return;
    size_t n = 0;
    while (path[n] && n + 1 < cap) { out[n] = path[n]; ++n; }
    out[n] = 0;
    const char *base = out;
    for (const char *p = out; *p; ++p)
        if (*p == '/' || *p == '\\') base = p + 1;
    if (base == out) return;
    size_t i = 0;
    while (base[i] && i + 1 < cap) { out[i] = base[i]; ++i; }
    out[i] = 0;
}

/* Record one open observed at monotonic instant `now` (the END of the open, so
 * the gap measurement is not polluted by this open's own duration).
 * Returns 1 when a slot was updated, 0 for a no-op (disabled, NULL log, zero
 * hash) or when every slot was already occupied by a different path (the path
 * is counted in `distinct` and `overflow`, never dropped from the totals). */
static inline int boot01_asset_record(Boot01Assets *a, uint32_t hash,
                                      uint64_t bytes, uint64_t elapsed_us,
                                      int ok, uint64_t now)
{
    if (!a || !a->enabled || !hash) return 0;

    /* gap between the previous recorded open and this one */
    if (a->gap_end) {
        uint64_t gap = now >= a->gap_end ? now - a->gap_end : 0;
        if (gap > a->gap_us) { a->gap_us = gap; a->gap_after = hash; }
    }
    a->gap_end = now;

    a->distinct++;
    if (ok) { a->opens_ok++; a->bytes_ok += bytes; a->time_ok_us += elapsed_us; }
    else    { a->opens_probe++; a->time_probe_us += elapsed_us; }

    int idx = -1, free_slot = -1;
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) {
        if (a->slot[i].hash == hash) { idx = i; break; }
        if (free_slot < 0 && a->slot[i].hash == 0) free_slot = i;
    }
    if (idx < 0) {
        if (free_slot < 0) { a->overflow++; return 0; }
        idx = free_slot;
        a->slot[idx].hash = hash;
    }

    Boot01AssetSlot *s = &a->slot[idx];
    s->count++;
    if (ok) { s->loads++; s->bytes += bytes; }
    else    { s->probes++; }
    s->total_us += elapsed_us;
    if (elapsed_us > s->worst_us) s->worst_us = elapsed_us;
    return 1;
}

/* Deterministic top-N over the slot table. `used[i]` marks slots already
 * emitted so a single call never reports the same path twice. Returns the
 * winning slot index, or -1 when no eligible slot remains. */
static inline int boot01_pick(const Boot01Assets *a, const unsigned char *used,
                              unsigned min_count, uint64_t min_worst)
{
    int best = -1;
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) {
        if (!a->slot[i].hash) continue;
        if (used && used[i]) continue;
        if (a->slot[i].count < min_count) continue;
        if (a->slot[i].worst_us < min_worst) continue;
        if (best < 0) { best = i; continue; }
        if (a->slot[i].worst_us != a->slot[best].worst_us) {
            if (a->slot[i].worst_us > a->slot[best].worst_us) best = i;
            continue;
        }
        if (a->slot[i].count != a->slot[best].count) {
            if (a->slot[i].count > a->slot[best].count) best = i;
            continue;
        }
        if (a->slot[i].hash > a->slot[best].hash) best = i;
    }
    return best;
}

/* Writes the compact summary line body (no newline) into `out`.
 * names[i] supplies the display name for the i-th slot (may be empty).
 * Appends "slowest=[name=Nms,...]" for the top BOOT01_TOPN worst single opens,
 * then "longest_no_file_ms=N" - the longest silent wall-clock stretch - naming
 * the open that ended it. */
static inline void boot01_asset_summary(const Boot01Assets *a,
                                         const char (*names)[40],
                                         char *out, size_t cap)
{
    if (!out || !cap) return;
    out[0] = 0;
    if (!a) return;
    int n = snprintf(out, cap,
        "opens_ok=%u probe_miss=%u bytes_ok=%llu time_ok_ms=%llu time_probe_ms=%llu "
        "distinct=%u overflow=%u",
        (unsigned)a->opens_ok, (unsigned)a->opens_probe,
        (unsigned long long)a->bytes_ok,
        (unsigned long long)(a->time_ok_us / 1000u),
        (unsigned long long)(a->time_probe_us / 1000u),
        (unsigned)a->distinct, (unsigned)a->overflow);
    if (n < 0 || (size_t)n >= cap) { if (cap) out[cap - 1] = 0; return; }
    size_t len = (size_t)n;

    unsigned char used[BOOT01_ASSET_SLOTS];
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) used[i] = 0;
    int emitted = 0;
    for (int rank = 0; rank < BOOT01_TOPN; ++rank) {
        int best = boot01_pick(a, used, 1u, 1u);
        if (best < 0) break;
        used[best] = 1;
        const char *nm = names ? names[best] : "";
        int m = snprintf(out + len, cap - len, "%s%s=%llums",
                         emitted ? "," : " slowest=[",
                         nm[0] ? nm : "(unnamed)",
                         (unsigned long long)(a->slot[best].worst_us / 1000u));
        if (m < 0 || (size_t)m >= cap - len) break;
        len += (size_t)m;
        ++emitted;
    }
    if (emitted && len + 2 < cap) {
        out[len++] = ']';
        out[len] = 0;
    }

    /* longest silent stretch: wall time with no asset open at all */
    if (a->gap_us && len + 2 < cap) {
        const char *gn = "";
        if (names)
            for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i)
                if (a->slot[i].hash == a->gap_after) { gn = names[i]; break; }
        int m = snprintf(out + len, cap - len, " longest_no_file_ms=%llu (ended by %s)",
                         (unsigned long long)(a->gap_us / 1000u),
                         gn[0] ? gn : "(unnamed)");
        if (m > 0 && (size_t)m < cap - len) len += (size_t)m;
    }
}

/* Repeated opens: how many distinct paths were opened at least `min` times.
 * Fills `out` (may be NULL) with up to BOOT01_TOPN names and their counts. */
static inline int boot01_asset_repeats(const Boot01Assets *a, unsigned min,
                                        const char (*names)[40],
                                        char *out, size_t cap)
{
    if (out && cap) out[0] = 0;
    if (!a) return 0;
    unsigned char used[BOOT01_ASSET_SLOTS];
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) used[i] = 0;
    int total = 0, emitted = 0;
    while (emitted < BOOT01_TOPN) {
        int best = boot01_pick(a, used, min, 0u);
        if (best < 0) break;
        used[best] = 1;
        ++total;
        ++emitted;
        if (!out || !cap) continue;
        const char *nm = names ? names[best] : "";
        size_t used_len = 0;
        while (used_len < cap && out[used_len]) ++used_len;
        if (used_len + 1 >= cap) break;
        int m = snprintf(out + used_len, cap - used_len, "%s%s(%u)",
                         emitted > 1 ? "," : "",
                         nm[0] ? nm : "(unnamed)",
                         (unsigned)a->slot[best].count);
        if (m < 0 || (size_t)m >= cap - used_len) break;
    }
    if (total) {
        for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i)
            if (a->slot[i].hash && a->slot[i].count >= min && !used[i]) ++total;
    }
    return total;
}

#endif /* MINZ_BOOT01_POLICY_H */