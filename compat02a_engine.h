/* compat02a_engine.h - COMPAT-02A scheduler integration interface.
 *
 * Declarations only. Included from main.c after the existing engine hooks.
 *
 * The integration is a GAME-LOOP VTABLE SPLICE on the heap-allocated loop
 * object, not a switch to the engine's dynamic scheduler and not a factory
 * change. Verified from the engine's own relocations:
 *
 *   _ZTVN2xt17GameLoopStaticFPSE (base, 20 bytes)
 *     +8   complete destructor
 *     +12  deleting destructor
 *     +16  update(xt::Application&, float&)   <- divert this slot
 *   The constructor stores vptr = vtable_base + 8, so android_main reaches
 *   update through [vptr + 8] (confirmed at 0x92d44-0x92d4a).
 *
 *   _ZTV11AppMinigore (base, 48 bytes)
 *     +16  getTargetFPS()      -> [app_vptr + 8]   returns int
 *     +20  handleInputEvent()  -> [app_vptr + 12]
 *     +24  update(float)       -> [app_vptr + 16]  returns void
 *     +28  draw(float)         -> [app_vptr + 20]
 *
 * The engine's own vtable lives in GNU_RELRO (0x25b550-0x267000) and is
 * read-only after relocation, so it is NEVER written. Instead the loader-owned
 * copy of the 20 table words is redirected at the loop OBJECT's vptr word,
 * which is heap memory and writable. Only the update word differs; both
 * destructor words are copied verbatim so engine teardown is unchanged.
 */
#ifndef MINZ_COMPAT02A_ENGINE_H
#define MINZ_COMPAT02A_ENGINE_H
#include <stdint.h>

/* Install the splice. Idempotent and safe to call before the loop exists:
 * without a loop object it does nothing and reports "deferred".
 * Returns 1 when installed, 0 when deferred or refused by a guard. */
int compat02a_install(so_module *m);

/* Re-assert the splice once per loader frame. Cheap: a handful of loads, and
 * it repairs the splice if the engine replaces its game loop. */
void compat02a_poll(void);

/* True while the splice is active on the current loop object. */
int compat02a_active(void);

/* One-line state report for the log. */
void compat02a_report(void);

#endif /* MINZ_COMPAT02A_ENGINE_H */