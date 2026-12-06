/* timing_tool.h - Stage 5 (TIMING-1/2): pure, allocation-free timing helpers.
 *
 * Time is always INJECTED as a monotonic microsecond count by the caller
 * (main.c passes sceKernelGetProcessTimeWide(); the host test passes synthetic
 * values), so every function here is deterministic and host-testable with no
 * OS, clock or Vita dependency. Header-only `static inline` keeps it out of the
 * CMake source list and the build_all.sh heredoc snapshot entirely.
 *
 * Wall-clock is never used: the caller supplies the monotonic clock.
 */
#ifndef MINZ_TIMING_TOOL_H
#define MINZ_TIMING_TOOL_H
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>   /* snprintf for the formatters (guarded, bounded) */

/* ---- launch baseline ---------------------------------------------------- */
static inline void     timing_launch_reset(uint64_t now)  { (void)now; }
/* The baseline lives in the consuming TU; these operate on an injected base. */
static inline uint64_t timing_age(uint64_t base, uint64_t now) { return now >= base ? now - base : 0; }

/* ---- formatting ---------------------------------------------------------
 * 25000000 us  -> "25.00s (00:25.00)" : decimal seconds (round-half to centi)
 *                             and MM:SS.cc stopwatch (colon = sec:centi).
 * Correct rounding at minute rollover; minute field may exceed 59 for very
 * long intervals (spec notation is MM:SS.cc, no hour rollover).            */
static inline uint64_t timing_centis(uint64_t us) { return (us + 5000ull) / 10000ull; }

static inline double timing_seconds(uint64_t us)
{
    /* round to centiseconds so the decimal and the stopwatch agree exactly */
    return (double)timing_centis(us) / 100.0;
}

static inline void timing_stopwatch(uint64_t us, char *out, size_t cap)
{
    if (!out || !cap) return;
    uint64_t cs = timing_centis(us);
    uint64_t sec = cs / 100ull, hn = cs % 100ull;
    uint64_t mm = sec / 60ull, ss = sec % 60ull;
    /* guarded snprintf; -Werror clean */
    if (cap >= 1) {
        size_t n = (size_t)snprintf(out, cap, "%02llu:%02llu.%02llu",
                                    (unsigned long long)mm,
                                    (unsigned long long)ss,
                                    (unsigned long long)hn);
        (void)n;
    }
}

/* Writes "25.00s (00:25.00)". Returns out. */
static inline char *timing_fmt(uint64_t us, char *out, size_t cap)
{
    if (!out || !cap) { return out; }
    char sw[24];
    timing_stopwatch(us, sw, sizeof(sw));
    if (snprintf(out, cap, "%0.2fs (%s)", timing_seconds(us), sw) < 0 && cap) out[0] = 0;
    return out;
}

/* ---- bounded transition table (start -> complete), injected time --------
 * No allocation; fixed ring. Handles: duplicate begin (idempotent), complete
 * without begin, cancel, out-of-order completes. Each id maps to one slot.  */
#define TIMING_MAX_TRANS 64
typedef struct { int id; int open; uint64_t t; } TimingTrans;
static inline int timing_trans_begin(TimingTrans *tab, int ntab, int id, uint64_t now)
{
    if (!tab || ntab <= 0 || ntab > TIMING_MAX_TRANS) return -1;
    int free_slot = -1;
    for (int i = 0; i < ntab; ++i) {
        if (tab[i].id == id) {
            if (tab[i].open) return -1;          /* already open: idempotent */
            tab[i].open = 1; tab[i].t = now; tab[i].id = id;
            return 0;
        }
        if (free_slot < 0 && !tab[i].open && tab[i].id == -1) free_slot = i;
    }
    if (free_slot < 0) {                          /* recycle the oldest open slot */
        for (int i = 0; i < ntab; ++i) if (tab[i].id == -1) { free_slot = i; break; }
        if (free_slot < 0) { for (int i = 0; i < ntab; ++i) if (!tab[i].open) { free_slot = i; break; } }
        if (free_slot < 0) free_slot = 0;         /* full + all open: overwrite 0 */
    }
    tab[free_slot].id = id; tab[free_slot].open = 1; tab[free_slot].t = now;
    return 0;
}
static inline int timing_trans_complete(TimingTrans *tab, int ntab, int id, uint64_t now, uint64_t *elapsed_us)
{
    if (!tab || ntab <= 0 || ntab > TIMING_MAX_TRANS) return -1;
    for (int i = 0; i < ntab; ++i)
        if (tab[i].id == id && tab[i].open) {
            uint64_t e = now >= tab[i].t ? now - tab[i].t : 0;
            tab[i].open = 0; tab[i].id = -1;
            if (elapsed_us) *elapsed_us = e;
            return 0;
        }
    return -1;                                    /* not open */
}
static inline int timing_trans_cancel(TimingTrans *tab, int ntab, int id)
{
    if (!tab || ntab <= 0 || ntab > TIMING_MAX_TRANS) return -1;
    for (int i = 0; i < ntab; ++i)
        if (tab[i].id == id && tab[i].open) { tab[i].open = 0; tab[i].id = -1; return 0; }
    return -1;
}

#endif /* MINZ_TIMING_TOOL_H */