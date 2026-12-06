/* boot03a_engine.h - BOOT-03A reference capture interface.
 *
 * Declarations only. Must be included BEFORE boot02_engine.h so the BOOT-02
 * guarded image wrapper can call into the capture without a second hook.
 *
 * This deliberately REUSES the BOOT-02 guarded wrapper and identity mechanism
 * rather than adding a new hook, so there remains exactly one patched PLT slot
 * for stbi_load_from_memory and exactly one set of guards to keep correct:
 *
 *   - the engine identity check and symbol resolution already performed by
 *     nav_install before engine threads start;
 *   - the Thumb entry bit, the 8-byte prologue signature comparison, and the
 *     R_ARM_JUMP_SLOT-only patching in boot02_bind();
 *   - "if a guard fails, leave the original implementation intact": the JUMP_SLOT
 *     is never touched when the signature does not match, and capture is then
 *     simply unavailable (reported, never faked).
 *
 * Only measurement is added. The original decoder is still called with the
 * exact original arguments and its return value is forwarded unchanged, so the
 * engine retains ownership of both the encoded input and the decoded output.
 * Nothing is modified, retained, freed or replaced.
 */
#ifndef MINZ_BOOT03A_ENGINE_H
#define MINZ_BOOT03A_ENGINE_H
#include <stdint.h>

/* 1 while the startup capture window is open; cheap compare, no clock read. */
int boot03a_capture_enabled(void);

/* Record one image call. Called after the original decoder returns and OUTSIDE
 * the timed decoder span, so digests and bookkeeping never inflate the
 * measured decode duration. `decoded` may be NULL (a failed decode) and the
 * x/y/comp pointers may be NULL; both are handled defensively.
 *
 * Synchronization contract (BOOT-03A-R1): this entry point is thread-safe and
 * may run concurrently from several engine threads. Its own two-phase design is
 * documented in boot03a_policy.h; it holds the shared capture mutex only for
 * bounded bookkeeping, never for a digest, a log line or file I/O. The caller
 * (boot02_stbi) is responsible for preserving errno across this call. */
void boot03a_capture_note(const void *encoded, int in_len,
                           int out_w, int out_h, int out_comp, int req_comp,
                           const void *decoded, uint64_t decode_us);

#endif /* MINZ_BOOT03A_ENGINE_H */