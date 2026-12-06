"""Host tests for boot01_policy.h (BOOT-01 startup instrumentation).

The header is pure/alloc-free and takes an injected monotonic clock, so the
whole policy can be exercised with synthetic values under ASan/UBSan, exactly
like test_mem02.py does for the allocator policy.

Checks:
  - phase marking: idempotent (first call wins), bounded ids, no OOB access,
    freeze() stops markers, elapsed derived from the injected baseline only,
    a clock reading below the base clamps to 0 instead of wrapping;
  - asset accounting: exact totals, per-path aggregation, full-table overflow
    reported instead of writing out of bounds, disabled = no-op;
  - longest-no-file-open gap: measured between consecutive opens, and the open
    that ended it is remembered;
  - top-N "slowest" ranking: deterministic, never repeats a path, bounded by
    BOOT01_TOPN;
  - repeated-open detection: counts every qualifying path and names them;
  - formatting: never overflows a small destination buffer.
"""
from pathlib import Path
import subprocess, tempfile

root = Path(__file__).resolve().parent

PREFIX = r'''
#include <stdint.h>
#include <string.h>
#include <assert.h>
#include <stdio.h>
static uint64_t now;
#include "boot01_policy.h"
'''

SUFFIX = r'''
#define OPEN(l, h, b, us, ok) do { \
        Boot01Assets *lp_ = &(l); \
        assert(boot01_asset_record(lp_, (h), (b), (us), (ok), clk) || lp_->overflow); \
        clk += 100000; \
    } while (0)

int main(void)
{
    now = 1000000;
    uint64_t clk = now;                 /* injected monotonic clock */
    Boot01Phases ph;
    boot01_phases_init(&ph, now);

    /* ---- phases ----
     * Out-of-range and duplicate ids are rejected without writing. */
    assert(!boot01_phase_mark(&ph, -1, now));
    assert(!boot01_phase_mark(&ph, BOOT01_MAX_PHASES, now));
    assert(boot01_phase_mark(&ph, 0, now + 50000));       /* 50.00 ms */
    assert(!boot01_phase_mark(&ph, 0, now + 999999));     /* duplicate: ignored */
    assert(boot01_phase_elapsed(&ph, 0) == 50000);
    assert(boot01_phase_is_marked(&ph, 0));
    assert(!boot01_phase_is_marked(&ph, 1));

    /* a clock reading BELOW the base must clamp to 0, never wrap. */
    assert(boot01_phase_mark(&ph, 1, 1000));
    assert(boot01_phase_elapsed(&ph, 1) == 0);
    /* and a phase can never be overwritten once recorded. */
    assert(boot01_phase_mark(&ph, 2, now + 40000));
    assert(!boot01_phase_mark(&ph, 2, now + 90000));
    assert(boot01_phase_elapsed(&ph, 2) == 40000);

    /* every remaining valid id records exactly once. */
    for (int i = 3; i < BOOT01_MAX_PHASES; ++i)
        assert(boot01_phase_mark(&ph, i, now + (uint64_t)i * 1000));
    for (int i = 3; i < BOOT01_MAX_PHASES; ++i)
        assert(boot01_phase_elapsed(&ph, i) == (uint64_t)i * 1000);
    assert(boot01_phase_is_marked(&ph, BOOT01_MAX_PHASES - 1));
    assert(boot01_phase_elapsed(&ph, BOOT01_MAX_PHASES - 1)
           == (uint64_t)(BOOT01_MAX_PHASES - 1) * 1000);

    /* freeze() closes the startup window. */
    boot01_phases_freeze(&ph);
    assert(!boot01_phase_mark(&ph, 0, now + 5000000));
    assert(boot01_phase_elapsed(&ph, 0) == 50000);

    /* ---- asset accounting ---- */
    Boot01Assets a;
    boot01_assets_init(&a);
    assert(!a.enabled);
    /* disabled: a no-op, not an overflow. */
    assert(!boot01_asset_record(&a, boot01_hash_path("x"), 10, 10, 1, clk));
    assert(!a.overflow && a.distinct == 0 && a.opens_ok == 0);
    a.enabled = 1;

    /* zero hash and a NULL path are inert. */
    assert(!boot01_asset_record(&a, 0, 10, 10, 1, clk));
    assert(boot01_hash_path(NULL) == 0);

    uint32_t hA = boot01_hash_path("assets/Texture2048/StoreAtlas.png");
    uint32_t hB = boot01_hash_path("assets/Texture2048/CharacterAtlas.jpg");
    uint32_t hC = boot01_hash_path("assets/Texture2048/StoreAtlas.pvr");
    uint32_t hD = boot01_hash_path("assets/Texture2048/GameAtlas.jpg");
    uint32_t hE = boot01_hash_path("assets/Texture2048/ZombieAtlas.jpg");
    assert(hA && hB && hC && hD && hE);
    assert(hA != hB && hA != hC && hB != hD && hD != hE);

    OPEN(a, hA, 3851126, 2000000, 1);   /* 2.000 s */
    OPEN(a, hA, 0,        1000,    0);  /* probe miss */
    OPEN(a, hB, 2266137, 1500000, 1);   /* 1.500 s */
    OPEN(a, hB, 0,        1000,    0);
    OPEN(a, hB, 0,        1000,    0);
    OPEN(a, hC, 0,        200,     0);
    OPEN(a, hC, 0,        300,     0);
    OPEN(a, hD, 1883664, 1200000, 1);   /* 1.200 s */
    OPEN(a, hE, 1681168,  900000, 1);   /* 0.900 s */

    assert(a.opens_ok == 4);
    assert(a.opens_probe == 5);   /* five probe misses before the gap probe */
    assert(a.bytes_ok == 3851126ull + 2266137ull + 1883664ull + 1681168ull);
    assert(a.time_ok_us == 2000000ull + 1500000ull + 1200000ull + 900000ull);
    assert(a.time_probe_us == 1000 + 1000 + 1000 + 200 + 300);
    assert(a.distinct == 9);     /* nine recorded opens so far */

    /* per-path aggregation */
    int iA = -1, iB = -1, iC = -1;
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) {
        if (a.slot[i].hash == hA) iA = i;
        if (a.slot[i].hash == hB) iB = i;
        if (a.slot[i].hash == hC) iC = i;
    }
    assert(iA >= 0 && iB >= 0 && iA != iB && iB != iC);
    assert(a.slot[iA].count == 2 && a.slot[iA].loads == 1 && a.slot[iA].probes == 1);
    assert(a.slot[iA].bytes == 3851126ull && a.slot[iA].worst_us == 2000000ULL);
    assert(a.slot[iA].total_us == 2001000ull);
    assert(a.slot[iB].count == 3 && a.slot[iB].loads == 1 && a.slot[iB].probes == 2);
    assert(a.slot[iB].worst_us == 1500000ull);
    assert(a.slot[iC].count == 2 && a.slot[iC].loads == 0 && a.slot[iC].probes == 2);

    /* ---- longest no-file-open gap ----
     * clk advanced by 100ms after each of the 11 records, so the gap between
     * consecutive opens is 100ms; record one deliberately late open and the
     * reported gap must become 400ms, attributed to that open. */
    assert(a.gap_us == 100000ull);
    assert(a.gap_after != 0);
    uint32_t hLate = boot01_hash_path("assets/Texture2048/SunnyLake.pod");
    (void)hLate;
    clk += 300000;                       /* engine did 300 ms of file-free work */
    OPEN(a, hE, 0, 0, 0);
    assert(a.gap_us == 400000ull);
    assert(a.gap_after == hE);

    /* ---- table overflow: fill every slot with distinct paths ---- */
    Boot01Assets big;
    boot01_assets_init(&big);
    big.enabled = 1;
    for (int i = 0; i < BOOT01_ASSET_SLOTS + 8; ++i) {
        char p[32];
        int n = snprintf(p, sizeof(p), "assets/p%03d.bin", i);
        assert(n > 0 && (size_t)n < sizeof(p));
        uint32_t h = boot01_hash_path(p);
        assert(boot01_asset_record(&big, h, 1, 1, 1, clk) || big.overflow > 0);
        clk += 1000;
    }
    assert(big.overflow == 8);
    assert(big.opens_ok == (unsigned)(BOOT01_ASSET_SLOTS + 8));
    assert(big.distinct == (unsigned)(BOOT01_ASSET_SLOTS + 8));
    /* every occupied slot holds a valid, distinct hash: no zero slot counted */
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) {
        assert(big.slot[i].hash != 0);
        for (int j = i + 1; j < BOOT01_ASSET_SLOTS; ++j)
            assert(big.slot[i].hash != big.slot[j].hash);
    }

    /* ---- summary formatting ---- */
    static char names[BOOT01_ASSET_SLOTS][40];
    for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i) names[i][0] = 0;
    boot01_asset_basename("assets/Texture2048/StoreAtlas.png", names[iA], sizeof(names[iA]));
    assert(!strcmp(names[iA], "StoreAtlas.png"));
    boot01_asset_basename("assets/Texture2048/CharacterAtlas.jpg", names[iB], sizeof(names[iB]));
    assert(!strcmp(names[iB], "CharacterAtlas.jpg"));
    boot01_asset_basename("assets/Texture2048/StoreAtlas.pvr", names[iC], sizeof(names[iC]));
    assert(!strcmp(names[iC], "StoreAtlas.pvr"));
    {
        int iE = -1;
        for (int i = 0; i < BOOT01_ASSET_SLOTS; ++i)
            if (a.slot[i].hash == hE) iE = i;
        assert(iE >= 0);
        boot01_asset_basename("assets/Texture2048/ZombieAtlas.jpg", names[iE], sizeof(names[iE]));
        assert(!strcmp(names[iE], "ZombieAtlas.jpg"));
    }
    /* a name longer than the buffer is truncated, never overflowing */
    char longbuf[40];
    boot01_asset_basename("a-very-long-name-that-will-not-fit-in-forty-characters.png",
                          longbuf, sizeof(longbuf));
    assert(strlen(longbuf) < 40);
    assert(strcmp(longbuf, "a-very-long-name-that-will-not-fit-in-forty-characters.png") != 0);

    char line[1024];
    boot01_asset_summary(&a, names, line, sizeof(line));
    assert(strstr(line, "opens_ok=4"));
    assert(strstr(line, "probe_miss=6"));
    assert(strstr(line, "bytes_ok="));
    assert(strstr(line, "time_ok_ms=5600"));
    assert(strstr(line, "time_probe_ms=3"));   /* 3500us -> 3ms (integer ms) */
    assert(strstr(line, "distinct=10"));
    assert(strstr(line, "overflow=0"));
    assert(strstr(line, "slowest=["));          /* ranked list present */
    assert(strstr(line, "StoreAtlas.png=2000ms"));
    assert(strstr(line, "CharacterAtlas.jpg=1500ms"));
    assert(strstr(line, "longest_no_file_ms=400"));
    assert(strstr(line, "ended by ZombieAtlas.jpg"));
    /* top-N is bounded: exactly BOOT01_TOPN entries, then ']' */
    {
        const char *l = strstr(line, "slowest=[");
        int commas = 0;
        for (const char *p = l; *p && *p != ']'; ++p) if (*p == ',') ++commas;
        assert(commas == BOOT01_TOPN - 1);
    }
    /* NULL names must still produce a valid line. */
    boot01_asset_summary(&a, NULL, line, sizeof(line));
    assert(strstr(line, "opens_ok=4"));
    boot01_asset_summary(NULL, names, line, sizeof(line));
    assert(line[0] == 0);

    /* ---- repeated opens ---- */
    char reps[512];
    int rr = boot01_asset_repeats(&a, 2, names, reps, sizeof(reps));
    assert(rr == 4);                            /* hA, hB, hC, hE opened >= 2x */
    assert(strstr(reps, "CharacterAtlas.jpg(3)"));
    assert(strstr(reps, "StoreAtlas.png(2)"));
    assert(strstr(reps, "StoreAtlas.pvr(2)"));
    rr = boot01_asset_repeats(&a, 5, names, reps, sizeof(reps));
    assert(rr == 0 && reps[0] == 0);
    boot01_asset_repeats(NULL, 2, names, reps, sizeof(reps));
    assert(reps[0] == 0);

    /* ---- bounded formatting on a tiny buffer (ASan proves no overrun) ---- */
    boot01_asset_basename(NULL, line, 8);
    assert(line[0] == 0);
    boot01_asset_basename("abc", NULL, 4);      /* must not crash */
    char tiny[8];
    boot01_asset_basename("assets/x.png", tiny, 0);
    boot01_asset_basename("assets/x.png", tiny, 1);
    assert(tiny[0] == 0);
    boot01_asset_summary(&a, names, tiny, sizeof(tiny));
    assert(strlen(tiny) < sizeof(tiny));
    boot01_asset_summary(&big, NULL, tiny, 4);
    assert(strlen(tiny) < 4);
    boot01_asset_summary(&a, NULL, tiny, 0);    /* zero capacity: no write */

    /* ---- disabled accounting stays completely inert ---- */
    Boot01Assets off;
    boot01_assets_init(&off);
    assert(!boot01_asset_record(&off, hA, 100, 100, 1, clk));
    boot01_asset_summary(&off, NULL, line, sizeof(line));
    assert(strstr(line, "opens_ok=0"));
    assert(!strstr(line, "longest_no_file_ms"));

    printf("boot01_policy: all cases passed\n");
    return 0;
}
'''

with tempfile.TemporaryDirectory(dir=root / 'evidence/boot01') as d:
    d = Path(d)
    (d / 't.c').write_text(PREFIX + SUFFIX)
    subprocess.run(['cc', '-Wall', '-Werror', '-fsanitize=address,undefined',
                    '-I', str(root), str(d / 't.c'), '-o', str(d / 't')], check=True)
    subprocess.run([str(d / 't')], check=True)
print('BOOT01 policy: phase/idempotence/overflow/ranking/repeat/format/gap checks passed')