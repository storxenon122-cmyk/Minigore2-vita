/* compat02a_policy.h - COMPAT-02A bounded fixed-step catch-up planning.
 *
 * Pure, allocation-free, clock-injected and host-testable, exactly like
 * timing_tool.h / boot01_policy.h / mem02_policy.h. Nothing here does I/O,
 * takes a clock, logs, touches errno, or reads engine memory: the device caller
 * (main.c) supplies the measured elapsed time, the engine step and the port's
 * gameplay-mode classification, and owns all shared state.
 *
 * WHY THIS EXISTS
 *
 * The original engine's GameLoopStaticFPS::update performs ONE fixed-step
 * application update per rendered frame and then discards any elapsed time
 * beyond half a step (verified from the engine disassembly: at 0x1916c2 the
 * leftover is compared against 0.5*step and the scheduled timestamp is reset
 * to "now" when it exceeds it). At 40 executed frames/sec with step 1/60 the
 * simulation therefore advances roughly two thirds of a real second per real
 * second. That is an unintended, frame-dependent slowdown, distinct from the
 * intentional game-controlled time scaling (StateChallengeCompleted) which
 * this file never touches.
 *
 * THE REPAIR
 *
 * Keep the engine update exactly as it is - one call per frame, one
 * beginUpdate/endUpdate pair per frame, render remainder 0 - and add a
 * BOUNDED number of extra pure-simulation updates afterwards, decided by a
 * port-owned sub-step debt accumulator. Because the extra updates are direct
 * AppMinigore::update(float) calls, the input path is never re-entered: no
 * duplicate event drain, no repeated producer run, no duplicate button
 * activation, no repeated purchases.
 *
 * BOUND AND OVERLOAD BEHAVIOUR (explicit, per the COMPAT-02A authorization)
 *
 *   COMPAT02A_MAX_EXTRA bounds the extra updates per frame, so a frame costs
 *   at most (1 + MAX_EXTRA) simulation updates no matter how far behind real
 *   time runs. When the accumulator still owes a step at that bound the debt
 *   is DISCARDED and counted as an overload: sustained rendering below
 *   1/(1+MAX_EXTRA) of the target rate therefore still advances the simulation
 *   slower than real time, by design and without unbounded catch-up. With
 *   MAX_EXTRA = 2 the bound is 3 updates per frame, i.e. catch-up holds real
 *   time down to about 20 FPS and degrades deliberately below that.
 *
 * TIMING NEUTRALITY AT TARGET
 *
 * When the frame rate meets or exceeds the target the accumulator receives
 * exactly one step per frame, the original update consumes it, and the plan
 * returns zero extras. The observable behaviour is then identical to the
 * unmodified engine: this is asserted directly by the host suite at 60, 75 and
 * 120 FPS.
 */
#ifndef MINZ_COMPAT02A_POLICY_H
#define MINZ_COMPAT02A_POLICY_H
#include <stdint.h>
#include <stddef.h>

/* Bounded catch-up: at most two extra simulation updates per frame, so a frame
 * performs at most three. One would leave a 40 FPS encounter at two thirds
 * real time; three or more raises CPU cost in exactly the CPU-bound combat
 * this repair targets without a measured need. Two is the chosen bound. */
#define COMPAT02A_MAX_EXTRA 2u

/* Debt is clamped to this many steps so a very long stall (suspend, loading)
 * cannot accumulate an unbounded backlog before the first frame after it. */
#define COMPAT02A_MAX_DEBT_STEPS 4.0

typedef struct {
    double   debt;          /* sub-step debt owed, in steps (may be negative) */
    unsigned frames;        /* frames planned                                       */
    unsigned extra_total;   /* extra simulation updates performed                 */
    unsigned gated_out;     /* frames where the gate refused catch-up            */
    unsigned overload;      /* times the bound discarded owed debt               */
    int      last_gate;     /* previous gameplay-gate value, for edge reset      */
} Compat02aDebt;

static inline void compat02a_debt_init(Compat02aDebt *d)
{
    if (!d) return;
    d->debt = 0.0;
    d->frames = 0;
    d->extra_total = 0;
    d->gated_out = 0;
    d->overload = 0;
    d->last_gate = -1;
}

/* Drop every owed step. Called on a lifecycle boundary: the gameplay gate
 * closing, a mode change, pause/loading/suspend, or a disabled catch-up. */
static inline void compat02a_debt_reset(Compat02aDebt *d)
{
    if (!d) return;
    d->debt = 0.0;
}

/* Plan this frame's extra simulation updates.
 *
 *   elapsed_sec    measured wall time since the previous frame (same clock the
 *                  engine's scheduler uses, so the two agree)
 *   step_sec       the engine's fixed step, 1/targetFPS
 *   gameplay       the port's own routing classification: 1 only while active
 *                  gameplay input is enabled (not menu, pause, overlay or shop)
 *   d              port-owned accumulator
 *
 * Returns the number of EXTRA updates to perform after the engine's own update
 * (0..COMPAT02A_MAX_EXTRA). Pure: no clocks, no engine memory, no I/O.
 */
static inline unsigned compat02a_plan(double elapsed_sec, double step_sec,
                                      int gameplay, Compat02aDebt *d)
{
    if (!d) return 0;
    d->frames++;

    /* Gate: catch-up only while active gameplay input is enabled. Closing the
     * gate drops the backlog so no simulation jump happens across a pause,
     * overlay, shop, loading or suspend interval. */
    if (!gameplay) {
        compat02a_debt_reset(d);
        d->gated_out++;
        d->last_gate = 0;
        return 0;
    }
    /* A gate edge (menu -> gameplay) also starts from a clean accumulator. */
    if (d->last_gate == 0) compat02a_debt_reset(d);
    d->last_gate = 1;

    if (!(step_sec > 0.0) || !(elapsed_sec > 0.0)) return 0;

    double want = elapsed_sec / step_sec;      /* steps owed this frame */
    if (!(want >= 0.0)) return 0;               /* NaN guard */

    d->debt += want;
    d->debt -= 1.0;                             /* the engine update does one */

    /* Never run ahead of the target: a frame faster than the step (or a
     * duplicated measurement) must not manufacture owed time. */
    if (d->debt < -1.0) d->debt = -1.0;

    unsigned extra = 0;
    while (d->debt >= 1.0 && extra < COMPAT02A_MAX_EXTRA) {
        d->debt -= 1.0;
        extra++;
    }
    /* Bound reached with time still owed: discard it, explicitly counted. */
    if (d->debt >= 1.0) {
        d->debt = 0.0;
        d->overload++;
    }
    if (d->debt > COMPAT02A_MAX_DEBT_STEPS) {
        d->debt = COMPAT02A_MAX_DEBT_STEPS;
    }
    d->extra_total += extra;
    return extra;
}

/* The worst-case number of simulation updates a single frame can perform. */
static inline unsigned compat02a_frame_bound(void)
{
    return 1u + COMPAT02A_MAX_EXTRA;
}

#endif /* MINZ_COMPAT02A_POLICY_H */