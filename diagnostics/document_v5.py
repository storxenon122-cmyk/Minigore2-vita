from pathlib import Path
p=Path('PROJECT_STATUS.md');s=p.read_text();p.write_text('''# v5 hardware follow-up — 2026-11-27

Current build tag: `v5-boot-audio-input`. Hardware validation is pending.

The v4 test log was pulled after the user requested "pull". It confirms the
v4 tag, completion of constructors, and a failed compile of ambient.vert
followed by the deliberate fatal exit. No crash dump files were listed in
ux0:data. CPU percentages alone do not diagnose the failure.

The loader previously loaded libshacccg directly, without initializing
vitaShaRK. Its shader compiler init then tried default system paths, not the
bundled app0 path. v5 calls shark_init on the bundled path and logs its result.
A direct compiler callback records errors even when the SDK's vitaGL library
was built without HAVE_SHARK_LOG. This fix still needs hardware verification.

Other changes since v3:
- Android base-AAPCS bridges for imported scalar float/double math, graphics,
  strtod and difftime. Motion-event float returns use the Android ABI.
  ARM disassembly confirms moves from r0-r3 into s0-s3 before glClearColor.
- Eager GLSL compilation with global varying bindings; check compilation
  before linking. Failures log and exit instead of passing invalid programs
  into GXM. First/60th/every-600th presented frame is logged.
- Dynamic symbol lookup uses the same wrappers as static imports.
- Correct memmem pointer return, errno thread-local pointer, and fputwc.
- fstat translates to the 104-byte Android ARM layout instead of clearing
  256 bytes of caller memory. Compile-time size/offset assertions included.
- Replaced unsafe OpenSL generic pointer-writing functions with typed object,
  engine, play, PCM buffer queue, volume and playback-rate interfaces. Real
  48 kHz stereo Vita audio output mixes 8/16-bit mono/stereo queued PCM.
  Correct success code (0), interface indirection, completion callbacks,
  queue bounds and destruction synchronization. Host-tested, not yet heard
  on hardware. Compressed FD/URI music streaming, effects, and several
  optional OpenSL methods remain unsupported; this is not full OpenSL ES.
- Enabled analog and front-touch sampling. Touch report counts and stable
  IDs are used. Both sticks share proper Android multi-pointer gestures.
  The event queue uses atomic producer/consumer indexes and does not
  overwrite an event being consumed; full-queue transitions retry.

Validation: clean Vita build with -Wall -Werror and zero warnings; ASan/UBSan
host suites test EABI memory helpers, allocation behavior, configuration
buffers, PCM output, callbacks, queue limits, volume and touch transitions.
These checks do not establish playable status. v4's uploaded test binaries
are preserved in diagnostics/v4-test; the next build is preserved separately.

OpenSL headers are unmodified Khronos/AOSP headers from android-5.1.1_r38:
https://android.googlesource.com/platform/frameworks/wilhelm/+/android-5.1.1_r38/include/SLES/
Their license notices remain in the headers. Vita shader initialization was
verified from local SDK library disassembly and vitaGL commit e1473ff.

Build with `bash build_all.sh --no-deploy`, or omit --no-deploy to run the
checked FTP deployment. After source edits run sync_build_sources.py first.
Tests: test_shim_regressions.py, test_audio.py, test_input.py (host cc required).

---
The following v3 report is historical; its "current" claims refer to v3.

'''+s)
p=Path('package_sources.py');s=p.read_text().replace("'main.c', 'ndk_shim.c', 'build_all.sh'", "'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c', 'build_all.sh'").replace("'test_shim_regressions.py', 'package_sources.py',", "'test_shim_regressions.py', 'test_audio.py', 'test_input.py', 'package_sources.py',\n    'third_party/SLES/OpenSLES.h', 'third_party/SLES/OpenSLES_Platform.h',").replace("'diagnostics/v3-build.log'", "'diagnostics/v5-build.log', 'diagnostics/v4-live-log.txt'").replace('minigore2-v3-cleanup-sources.zip','minigore2-v5-boot-sources.zip');p.write_text(s)
