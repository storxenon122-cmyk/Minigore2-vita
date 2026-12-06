"""Host tests for the COMPAT-02A bounded fixed-step catch-up policy.

compat02a_policy.h is pure, allocation-free, clock-injected and host-testable, so
every case runs with synthetic frame intervals under ASan/UBSan, like
test_mem02.py / test_boot01.py. No Vita, no OS, no real clock.

The arithmetic tests prove the PLANNING CONTRACT only: that a measured frame
rate maps to the intended simulation-time rate, that the bound is respected,
that overload is explicit, and that the neutral-at-target case is unchanged.
They do not and cannot prove the proprietary engine's physics, weapon or
animation equivalence; that is stated as a limitation in COMPAT02A_REPORT.md.
"""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parent

PREFIX = r'''
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>
#include <string.h>
#include <assert.h>
#include "compat02a_policy.h"
'''

SUFFIX = r'''
/* Run `frames` frames at a constant rendered frame rate and return the number of
 * simulation updates the engine plan performs (one engine update plus extras). */
static unsigned long run_fps(double fps, unsigned frames)
{
    Compat02aDebt d;
    compat02a_debt_init(&d);
    unsigned long updates = 0;
    double step = 1.0 / 60.0;
    double elapsed = 1.0 / fps;
    for (unsigned i = 0; i < frames; ++i)
        updates += 1u + compat02a_plan(elapsed, step, 1, &d);
    return updates;
}

static unsigned long extras_at(double fps, unsigned frames)
{
    return run_fps(fps, frames) - (unsigned long)frames;
}

int main(void)
{
    /* ---- 1. bound and neutral-at-target --------------------------------- */
    assert(COMPAT02A_MAX_EXTRA == 2u);
    assert(compat02a_frame_bound() == 3u);       /* 1 engine + 2 extras */

    /* At or above the target the plan must add NOTHING, so the observable
     * behaviour is identical to the unmodified engine. */
    for (double fps = 60.0; fps <= 120.0; fps += 15.0)
        assert(extras_at(fps, 400) == 0);
    /* a perfectly steady 60.0 f/s must be exactly zero extras */
    assert(extras_at(60.0, 1000) == 0);
    /* and a frame faster than the step must not manufacture owed time */
    assert(extras_at(120.0, 500) == 0);

    /* ---- 2. the simulation rate is what the authorization asks to fix ---- *
     * Long-run updates per second must equal the target rate (60), i.e. the
     * simulation advances one real second per real second. */
    struct { double fps; } cases[] = {
        { 50.0 }, { 40.0 }, { 33.0 }, { 30.0 }, { 25.0 }, { 20.0 }
    };
    for (unsigned c = 0; c < sizeof(cases) / sizeof(cases[0]); ++c) {
        double fps = cases[c].fps;
        unsigned frames = 6000;
        unsigned long updates = run_fps(fps, frames);
        double rate = (double)updates / ((double)frames / fps);
        /* within 0.5% of the target: exact in the long run, quantised by frame */
        assert(rate > 59.5 && rate < 60.5);
        /* but never above the bound: at most 3 updates in any one frame */
        assert(extras_at(fps, frames) <= (unsigned long)frames *
               (unsigned long)COMPAT02A_MAX_EXTRA);
    }
    printf("  50/40/33/30/25/20 FPS -> simulation rate restored to 60 steps/s\n");

    /* ---- 3. the bound holds and overload is explicit --------------------- */
    /* 15 FPS owes 4 steps per frame; the bound performs 3 and the rest is
     * discarded, so the simulation advances at 3/4 real time - deliberately,
     * never growing without limit. */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        double step = 1.0 / 60.0, elapsed = 1.0 / 15.0;   /* 4 steps owed */
        for (unsigned i = 0; i < 100; ++i)
            compat02a_plan(elapsed, step, 1, &d);
        assert(d.extra_total == 100u * COMPAT02A_MAX_EXTRA);
        assert(d.overload == 100u);          /* every frame hit the bound */
        assert(d.debt == 0.0);               /* discarded, never accumulated */
        /* and the simulation rate is exactly 3/4 of real time, bounded */
        unsigned long updates = 100u * (1u + COMPAT02A_MAX_EXTRA);
        double rate = (double)updates / (100.0 / 15.0);
        assert(rate > 44.5 && rate < 45.5);  /* 45 steps/s == 3/4 of 60 */
        assert(d.frames == 100u);
    }
    printf("  15 FPS -> 3 updates/frame, debt discarded, overload counted\n");

    /* 10 FPS owes 6 steps: still exactly 3 per frame, never unbounded */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        for (unsigned i = 0; i < 50; ++i)
            compat02a_plan(0.1, 1.0 / 60.0, 1, &d);
        assert(d.extra_total == 50u * COMPAT02A_MAX_EXTRA);
        assert(d.overload == 50u);
        assert(d.debt == 0.0);
    }

    /* ---- 4. irregular frame intervals ----------------------------------- *
     * A jittering frame rate must produce the same long-run rate as a steady
     * one, because the plan works from measured elapsed time, not frame count.
     * (a) the band the actual hardware report targets - 30-40 FPS jitter */
    {
        unsigned long seed = 12345u;
        Compat02aDebt d;
        compat02a_debt_init(&d);
        unsigned long updates = 0;
        double wall = 0.0;
        for (unsigned i = 0; i < 4000; ++i) {
            seed = seed * 1103515245u + 12345u;
            /* 25-33 ms: 1.5-2.0 steps owed, never above the 3-update bound */
            double ms = 25.0 + (double)((seed >> 16) % 800u) / 100.0;
            double elapsed = ms / 1000.0;
            updates += 1u + compat02a_plan(elapsed, 1.0 / 60.0, 1, &d);
            wall += elapsed;
        }
        double rate = (double)updates / wall;
        assert(rate > 59.0 && rate < 61.0);      /* real time restored */
        assert(d.overload == 0u);                /* the bound is never reached */
        assert(d.extra_total > 0u);              /* catch-up is really running */
        printf("  irregular 25-33ms frames -> %.2f steps/s, zero overloads\n",
               rate);
    }
    /* (b) a much wider band: the bound IS reached and the surplus is discarded
     *     explicitly. This is the documented overload behaviour, not a defect. */
    {
        unsigned long seed = 12345u;
        Compat02aDebt d;
        compat02a_debt_init(&d);
        unsigned long updates = 0;
        double wall = 0.0;
        for (unsigned i = 0; i < 4000; ++i) {
            seed = seed * 1103515245u + 12345u;
            double ms = 20.0 + (double)((seed >> 16) % 5000u) / 100.0;
            double elapsed = ms / 1000.0;
            unsigned e = compat02a_plan(elapsed, 1.0 / 60.0, 1, &d);
            assert(e <= COMPAT02A_MAX_EXTRA);   /* never above the bound */
            updates += 1u + e;
            wall += elapsed;
        }
        double rate = (double)updates / wall;
        /* borrowed time is bounded, so the rate is below real time - but it is
         * still BETTER than the unmodified engine, which would be 1 update per
         * frame = 22.2 steps/s on this schedule. */
        assert(rate > 45.0 && rate < 60.0);
        assert(d.overload > 0u);                /* discards are counted, not silent */
        assert(rate > 22.2);                    /* strictly better than stock */
        printf("  irregular 20-70ms frames -> %.2f steps/s, %u overloads "
               "(bounded, better than stock 22.2)\n", rate, d.overload);
    }

    /* ---- 5. temporary missed deadlines ---------------------------------- */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        double step = 1.0 / 60.0;
        /* one long hitch of 250 ms: owed 15 steps, bounded to 3 */
        compat02a_plan(0.250, step, 1, &d);
        assert(d.extra_total == COMPAT02A_MAX_EXTRA);
        assert(d.overload == 1u);
        assert(d.debt == 0.0);
        /* and steady frames afterwards return to zero extras */
        for (unsigned i = 0; i < 60; ++i)
            compat02a_plan(1.0 / 60.0, step, 1, &d);
        assert(d.extra_total == COMPAT02A_MAX_EXTRA);   /* no new extras */
    }
    printf("  a 250ms hitch -> bounded catch-up then steady state\n");

    /* ---- 6. the gate closes and drops the backlog ----------------------- *
     * Catch-up must never run across a pause/menu/overlay/shop boundary. */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        double step = 1.0 / 60.0;
        /* run a 40 FPS stream so the accumulator is in steady state */
        for (unsigned i = 0; i < 40; ++i)
            compat02a_plan(0.025, step, 1, &d);
        /* invariant: the accumulator never carries a whole owed step past a
         * frame, so the bound (not the debt) is what limits a frame */
        assert(d.debt >= 0.0 && d.debt < 1.0);

        /* the gate closes (overlay opens): catch-up stops, the debt is dropped */
        unsigned e = compat02a_plan(0.025, step, 0, &d);
        assert(e == 0u);
        assert(d.debt == 0.0);
        assert(d.gated_out == 1u);

        /* and nothing is RESUMED when gameplay returns: a fresh accumulator and
         * this one must produce identical plans for the same schedule */
        Compat02aDebt fresh;
        compat02a_debt_init(&fresh);
        for (unsigned i = 0; i < 500; ++i) {
            unsigned a = compat02a_plan(0.025, step, 1, &d);
            unsigned b = compat02a_plan(0.025, step, 1, &fresh);
            assert(a == b);
        }
        /* a steady 40 FPS stream still converges on the target rate */
        unsigned long updates = 0;
        for (unsigned i = 0; i < 2000; ++i)
            updates += 1u + compat02a_plan(0.025, step, 1, &d);
        double rate = (double)updates / (2000.0 / 40.0);
        assert(rate > 59.5 && rate < 60.5);
    }
    printf("  gate close -> backlog dropped, no resume, no jump\n");

    /* ---- 7. the gate edge resets the accumulator ------------------------ */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        double step = 1.0 / 60.0;
        for (unsigned i = 0; i < 5; ++i) compat02a_plan(0.05, step, 1, &d);
        assert(d.last_gate == 1);
        compat02a_plan(0.05, step, 0, &d);
        assert(d.last_gate == 0 && d.debt == 0.0);
        /* re-entry from a clean accumulator */
        assert(compat02a_plan(0.025, step, 1, &d) == 0u);
        assert(d.last_gate == 1);
    }

    /* ---- 8. degenerate inputs ------------------------------------------- */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        /* zero or negative step: no catch-up, no crash */
        assert(compat02a_plan(0.033, 0.0, 1, &d) == 0u);
        assert(compat02a_plan(0.033, -1.0, 1, &d) == 0u);
        /* zero or negative elapsed: no manufactured debt */
        assert(compat02a_plan(0.0, 1.0 / 60.0, 1, &d) == 0u);
        assert(compat02a_plan(-0.5, 1.0 / 60.0, 1, &d) == 0u);
        /* NaN elapsed: guarded */
        double nan = 0.0 / 0.0;
        assert(compat02a_plan(nan, 1.0 / 60.0, 1, &d) == 0u);
        assert(d.debt == 0.0);
        /* the accumulator may be reset at any time */
        compat02a_debt_reset(&d);
        assert(d.debt == 0.0);
        /* NULL-safe */
        assert(compat02a_plan(0.033, 1.0 / 60.0, 1, NULL) == 0u);
        compat02a_debt_init(NULL);
        compat02a_debt_reset(NULL);
    }
    printf("  zero/negative/NaN inputs and NULL accumulator are inert\n");

    /* ---- 9. debt clamping ----------------------------------------------- */
    {
        Compat02aDebt d;
        compat02a_debt_init(&d);
        double step = 1.0 / 60.0;
        /* a huge stall: 60 seconds owed = 3600 steps, all discarded at once */
        compat02a_plan(60.0, step, 1, &d);
        assert(d.extra_total == COMPAT02A_MAX_EXTRA);
        assert(d.overload == 1u);
        assert(d.debt <= (double)COMPAT02A_MAX_DEBT_STEPS + 1e-9);
    }

    printf("compat02a policy: all cases passed\n");
    return 0;
}
'''

with tempfile.TemporaryDirectory(dir=root / 'evidence/compat02a') as d:
    d = Path(d)
    (d / 't.c').write_text(PREFIX + SUFFIX)
    subprocess.run(['cc', '-std=gnu11', '-Wall', '-Werror',
                    '-fsanitize=address,undefined',
                    '-I', str(root), str(d / 't.c'), '-o', str(d / 't')],
                   check=True)
    subprocess.run([str(d / 't')], check=True)
print('COMPAT-02A policy: FPS matrix, bound, explicit overload, irregular '
      'intervals, gate handling and degenerate inputs passed')