#ifndef MINZ_GL01_COMPAT_H
#define MINZ_GL01_COMPAT_H
/* GL-01: OpenGL ES compatibility filter, pure policy (host-testable).
 *
 * The engine's startup state block disables three capabilities that the linked
 * vitaGL build does not implement at all:
 *
 *   0x0BD0 GL_DITHER
 *   0x809E GL_SAMPLE_ALPHA_TO_COVERAGE
 *   0x80A0 GL_SAMPLE_COVERAGE
 *
 * vitaGL's glDisable switch (verified against the linked executable: the
 * accepted set is 0x0B44..0x0B60 from the subw/tbh table plus 0x0B71, 0x0B90,
 * 0x0BA1, 0x0BC0, 0x0BE2, 0x0C11, 0x2A01, 0x2A02, 0x0DE0, 0x0DE1,
 * 0x3000..0x3006, 0x4000..0x4007, 0x8037, 0x8861 and 0x8DB9) falls through to a
 * store of 0x500 (GL_INVALID_ENUM) into its error slot for every other value.
 * The engine's CheckGLErrors(692) then reports the retained error:
 *
 *   [LOGCAT] prio=6 native-activity: (692) OpenGL error: Invalid enum
 *
 * Why dropping these three calls is a no-op on this backend rather than a
 * behaviour change:
 *
 *   - vitaGL exposes no dither and no sample-coverage capability at all: there
 *     is no glEnable case for them, so no engine call can turn them on either;
 *   - the engine imports no glIsEnabled, glSampleCoverage or glCoverageMask,
 *     so it never queries the disabled state it asked for;
 *   - every other enum, including the ones it does enable, is forwarded
 *     unchanged, so no unrelated error or state is touched.
 *
 * The intended original state (these capabilities disabled) is therefore
 * already guaranteed by the backend, and the calls are pure compatibility
 * noise. This file changes no rendering: it only stops the engine from asking
 * the backend for a capability the backend does not have.
 */
#define GL01_CAP_DITHER             0x0BD0u   /* GL_DITHER */
#define GL01_CAP_SAMPLE_ALPHA_TO_COVERAGE 0x809Eu   /* GL_SAMPLE_ALPHA_TO_COVERAGE */
#define GL01_CAP_SAMPLE_COVERAGE    0x80A0u   /* GL_SAMPLE_COVERAGE */

static inline int gl01_cap_unsupported(unsigned cap) {
    switch (cap) {
    case GL01_CAP_DITHER:
    case GL01_CAP_SAMPLE_ALPHA_TO_COVERAGE:
    case GL01_CAP_SAMPLE_COVERAGE:
        return 1;
    default:
        return 0;
    }
}

/* Bounded, allocation-free name list for one startup log line. */
static inline const char *gl01_cap_name(unsigned cap) {
    switch (cap) {
    case GL01_CAP_DITHER:             return "GL_DITHER";
    case GL01_CAP_SAMPLE_ALPHA_TO_COVERAGE: return "GL_SAMPLE_ALPHA_TO_COVERAGE";
    case GL01_CAP_SAMPLE_COVERAGE:    return "GL_SAMPLE_COVERAGE";
    default:                          return "other";
    }
}
#endif