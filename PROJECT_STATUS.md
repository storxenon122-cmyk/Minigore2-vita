# v12 fixed joystick geometry — November 27, 2026

User confirms v11 controls work; backward movement is biased/near-neutral.
Latest pull: diagnostics/v6-live-20261127-215408, scale=1 and finite engine/UI
coordinates. Newest global dump is still unrelated infinity_blade_probe.

Disassembly of StateGame::updateControls calls getTouchAsPad (fixed pads), not
getTouchAsDynamicPad. Env centers use virtualStickSize/2 from the bottom edge.
The shim's guessed centers (240,400)/(720,400) were therefore incorrect.
v12 resolves getVirtualStickSize by symbol, using its Android base AAPCS float
return ABI. On the engine thread before exposing events, map synthetic IDs 0/1
around the real centers: x=int(radius) or int(960-radius), y=543-int(radius).
Radius is half the engine's current virtual stick size, including UI scaling.
Normalize negative/positive travel by 128/127, remove the radial dead zone,
and cap diagonal travel to the radius. Physical touch coordinates are unchanged.
The producer still stores raw synthetic coordinates; only consumed events map.

Tests cover both centers, all four full directions, partial backward speed,
diagonal radius and untouched physical input; input/scale regressions pass.
Build tag v12-stick-centers. Hardware verification remains pending.

---

# v11 platform input scale correction — November 27, 2026

Tag: v11-input-coordinate-scale. v10 hardware logs proved scale=(inf,inf)
and saturated INT_MAX coordinates at engine enqueue, processing and UI.
Vita input is already converted to 960x544 pixels; vitaGL uses that same fixed
framebuffer, and the window shim ignores Android buffer resizing requests.
Set the symbol-resolved native-to-buffer ratio to (1,1) on the engine thread
BEFORE returning each input event. This repairs the transform before the
Android handler multiplies and converts coordinates. Do not try to recover
coordinates after saturation. Log the previous ratio when corrected.

This is an explicit Vita platform mapping; the original Android dimension
initialization fault remains unexplained. No hardcoded symbol addresses.
Tests cover infinity, NaN, zero/stale ratios, exact sample pixel coordinates,
null binding, and normalization before event exposure. Input/looper regression
tests passed. Hardware confirmation of controls remains pending.

---

# Latest hardware result: v10 input still broken — November 27, 2026

Pulled diagnostics/v6-live-20261127-214328/. Confirmed v10 tag.
Raw touch (865,421) becomes (2147483647,2147483647) at engine enqueue,
with g_nativeToBufferRatio=(inf,inf). INPUT STATE and INPUT UI confirm the
invalid coordinates propagate into the UI. v10 timing changes did not cure
controls. Investigate native/window/buffer dimension initialization and scale
writers; a zero divisor is a hypothesis, not yet a proven cause.

Newest downloaded dump belongs to infinity_blade_probe / INBL00001 and is
unrelated to Minigore 2. No executable changes or redeployment in this pull.
See PROJECT_HANDOFF.txt for the consolidated source/build/evidence handoff.

---

# v10 input delivery correction — 2026-11-27

Build tag: `v10-input-frame-delivery`.
Latest pulled run: diagnostics/v6-live-20261127-212240/log.txt (v9 tag).
User confirms damage no longer freezes the game; the log shows rendering
continues after death/menu entry and input events are fetched and finished.
Touchscreen/menu and Vita stick interaction remain hardware-unverified for v10.

Disassembly explains a real event-timing hazard. GameLoopStaticFPS::update
and GameLoopDynamicFPS::update drain EventQueue before Application::update,
then call Input::endUpdate. Input::processEvent changes a touch phase from
0 (began) to 1 (moved) when a later MOVE for the same ID is drained. The old
producer emitted neutral DOWN and displaced MOVE together for a stick and
sampled physical touches every 8 ms, faster than rendering in this run. Thus
an update could miss a began state; complete short taps could also be folded
into released before the UI observed a pressed frame. This is a proven
ordering hazard, not yet proof that it explains every reported input failure.

Changes:
- Return at most one motion snapshot per engine input update. A symbol-resolved
  PLT wrapper calls the original Input::endUpdate, then releases the next event.
  Both getEvent and looper readiness obey this boundary. Lifecycle pipe commands
  still have priority; a blocked input batch returns timeout so update can run.
- Coalesce consecutive pending MOVE snapshots to the newest one when consuming,
  retaining all DOWN, UP and pointer transitions, including across ring wrap.
- Analog dead zone uses 32 to begin and 24 to release, avoiding near-neutral
  drift and threshold chatter; unavailable hardware samples are not processed.
- Correct preDispatchEvent and historical coordinate accessor prototypes.
- Sample traces at enqueueTouchEvent, processEvent and setInputMultiTouch show
  raw-to-engine coordinates, scale, phases and UI receipt. Resolve all hooks and
  scale data by exported symbol and relocation name; no instruction addresses.
  A missing required binding stops explicitly rather than silently disabling input.

ARM evidence (offsets describe this supplied .so, never used as patch constants):
- MOVE at 0x94322 loads mapped ID to r0, sets r1=1 and r2=&xy before enqueue.
- processEvent at 0x191fb4 stores phase 1 at touchState+24, overwriting phase 0
  written by the began path at 0x191fa0. Both are drained before app update.
- StateMinigore::update gathers phase<3 into active UI touches and phase==3 into
  released touches, explaining why preserving a pressed update matters for taps.
- Coordinate scale is buffer size / native size, calculated with vdiv.f32. The
  mapped coordinate is raw*scale followed by vcvt.s32.f32, truncating toward zero.
  The new trace reads the exported scale to verify it on the actual hardware.

Validation: actual shim function bodies are exercised by ASan/UBSan tests for
DOWN/MOVE separation, newest-movement coalescing, release/repress and ring wrap,
full-queue rollback, multitouch IDs, stick hysteresis and unavailable samples.
Looper tests include a blocked batch with an infinite timeout and verify it
returns immediately, lifecycle pipe readiness remains available, and input
resumes after the update boundary. Clean -Wall -Werror build completed with zero warnings. Heredoc matching,
braces, Bash syntax and source/artifact fingerprints passed. All existing
shim/audio/IO/pipe/sync/RNG tests passed, plus the expanded input/looper tests.
All four hook functions and unique PLT relocations were verified from the ELF.

Uploaded to ux0:ajans/minigore2.vpk and read back over FTP using LIST.
Size: 2,373,556 bytes. SHA-256:
fa4b7e01296c4e3a7ea7bb6b804d10e51b9fd52d4d0ed31ec5576f08d7dc295d
Matching ELF/VELF/SELF/VPK and preflight hashes: diagnostics/v10-test/.
Hardware validation of gameplay/menu remains pending; install the VPK first.

---

## Additional v9 disassembly evidence

PAPI::PASource::Execute multiplies lrand48 by 0x30000000 (float 2^-31),
then forms x=2*u-1 and y=2*v-1. It branches back while x*x+y*y>1 or ==0.
Old output <=0xffffff means x,y<=-0.984375, so x*x+y*y>=1.93798: the
acceptance condition is impossible. This proves an infinite loop when this
particle path runs, consistent with shooting/hit effects. The regression
also checks 10,000 accepted particle samples with the corrected RNG. Actual
hardware confirmation that this was the observed stall is still pending.

# v9 random-number correction — 2026-11-27

Build tag: `v9-rng-audio-trace`. The latest v8 run stopped at 240 completed
swaps after 236 input events. Audio output continued for minutes, and queued
input accumulated. Sampled touchscreen events have plausible coordinates and
DOWN/MOVE actions; user reports initial tutorial movement works.

Found a definite libc compatibility bug: old lrand48 returned state>>40 from
a 64-bit state, producing at most 24 bits despite a 31-bit API. Replaced the
generator and seeding with the POSIX 48-bit LCG, protected across threads.
Host regression compares exact sequences to libc lrand48 for positive and
negative 32-bit seeds and checks the upper output range. This could affect
engine random selection/rejection loops; causation of the shooting/damage
freeze remains unverified. No gameplay bypass or hardcoded address patch.

Added explicit logging of unsuccessful OpenSL player creation so silent
failure paths are visible in the next test. Existing input/render/audio
progress diagnostics retained. No separate touchscreen cure is claimed.

# v8 input investigation

Latest v7 run fetched/finished 448 input events, then stalled at 193 completed
swaps. No dump was listed. Source disassembly confirms the engine accepts
source 0x1002 and reads coordinates via the base AAPCS return convention.

v8 starts virtual analog-stick touches at their neutral anchors before
emitting displacement. Previously a stick already held off-center started
DOWN at the displaced position, so a floating joystick could treat that as
neutral. Sampled event traces now show actions, source, IDs and coordinates
actually returned to the engine. This does not establish the cause of physical
touchscreen non-response or the damage freeze; both still need investigation.

# v7 tutorial stall diagnostic build — 2026-11-27

Build tag: `v7-tutorial-progress`. v6 reached the tutorial on hardware.
Latest v6 run: frame 60 at 19:55:00, last allocation activity at 19:55:05,
loader heartbeat through 19:56:54; no fatal line or dump. The freeze's exact
cause remains unproven. Frame logging was sampled, so the last frame marker
is not an exact freeze timestamp.

Changes:
- Keep the log descriptor open while writing each line immediately, with
  short-write handling and reopen after errors. Avoid open/close overhead
  on every asset/allocation line. No user-space log buffering was added.
- Avoid redundant fseek before sequential asset reads; read, seek and whole
  buffer conversion preserve a consistent logical/FILE cursor. This retains
  stdio read-ahead during decoding instead of repeatedly discarding it.
- Positive looper waits now check arriving input/pipe data in <=2 ms slices;
  avoid signed overflow in timeout-to-microseconds multiplication.
- Every loader heartbeat reports atomic render entry/return counts and last
  stage/age, looper/input counts, and audio output/callback progress. Render
  stages cover drawArrays, drawElements, swap, finish and flush. Snapshots
  never take the rendering/audio mutex, so a blocked worker cannot block the
  reporter. Values are independent snapshots, not a transactional trace.

Clock mapping was checked against SDK clock_gettime disassembly and retained.
4 KB memalign slack and all prior ABI repairs remain. This is a performance
and diagnostic iteration, not a verified cure for the tutorial freeze.

---
# v6 audit — 2026-11-27

Current local build tag: `v6-audit-assets-audio-clock`.
The Vita FTP copy remains v5; no deployment or log pull was performed during
this audit. v6 requires a hardware boot test. No claim of bug-free or playable
status is made. The latest measured hardware failure is still v4's logged
ambient.vert compile failure and intentional exit.

## Confirmed defects repaired in this audit

- Fixed mistakes in the v5 audio implementation: every advertised vtable slot
  now has a typed handler; unsupported operations return a real error.
  Queue Clear/RegisterCallback invalidate deferred callbacks, and wait for an
  executing callback when called from another thread. Queue capacity honors
  the source declaration. Invalid source/sink/interface arrays are rejected.
  Realize/GetState have a real unrealized/realized transition; asynchronous
  realization is explicitly unsupported. Output errors back off instead of
  consuming a core. Engine initialization is serialized. Stereo-position
  controls and playback-position queries are implemented.
- Asset buffering no longer consumes the logical read cursor. Stream and
  buffer reads share consistent offsets; invalid seeks leave the offset
  unchanged. Truncated paths, failed ftell/seek and short whole-file reads
  fail instead of returning a partial or uninitialized asset buffer.
- __android_log_write treats its message literally, including percent signs.
  __android_log_print returns int. Logger format checking is enabled.
- Android CLOCK_REALTIME=0 and CLOCK_MONOTONIC=1 are translated to the SDK's
  1 and 4. Both target time_t and timespec sizes match Android, verified by
  target compile assertions. Android struct tm is 44 bytes versus this SDK's
  36; calendar conversion wrappers provide the extra timezone fields.
  nanosleep validates times, preserves sub-millisecond requests and avoids
  integer overflow on long sleeps.
- Android pthread_once_t is four bytes; direct PTE pthread_once accesses
  offsets +4 and +8 beyond it. The replacement touches only the control word.
  Android static mutex initializers (0, 0x4000, 0x8000) are translated to
  native normal/recursive/errorcheck handles. Static conditions initialize
  lazily. Thread creation uses public attribute accessors, preserves the
  caller's attributes and detach/scheduling settings, and checks API results.
- Synthetic pipes use a reserved descriptor range, avoiding real file fd
  collisions. Blocking transfer, zero-length reads, EOF, end validation,
  close wakeups and bounded slot reuse are implemented. In-flight references
  prevent reusing a slot while a blocked call wakes. The exit flag is atomic.
- memmem loop arithmetic and calloc failure errno were corrected. Touch
  report scans are bounded by the physical report array capacity.

## Audit evidence and validation

Vita pre-flight requires matching heredocs, balanced braces, shell syntax,
-Wall -Werror compilation, and source/artifact hashes before FTP. The six
host suites cover memory/configuration, audio, input, asset/log/time/thread
operations, pipes, and synchronization initializer translation. All use
ASan/UBSan; pipe and once tests use real host threads. Host kernel stand-ins
cannot verify Vita scheduling or GPU behavior.

The supplied engine has 22 external GLOB_DAT, 293 JUMP_SLOT and two ABS32
relocations. Both external ABS32 addends are zero; no address-based patch or
speculative relocation rewrite was introduced. ARM bridge disassembly is
checked against the locally built ELF. Existing EABI memset wrappers, 4 KB
slack, allocation log sampling and removed hash-table guard are retained.

OpenSL remains a PCM buffer-queue subset: compressed FD/URI music streaming,
effects, async realization and several optional methods are unsupported.
The fake JNI and looper are still game-specific compatibility layers, not
complete Android services. Shader compiler initialization, graphics, audio,
controls and gameplay require verification on the actual Vita.

Build locally with `bash build_all.sh --no-deploy`. Default `bash build_all.sh`
also performs the pre-flight-checked FTP deployment. Source archive extracts
at the project root; keep existing game data and proprietary shader module.

ABI references used: checked-in Khronos OpenSL headers, local SDK headers and
library disassembly, and AOSP android-5.1.1_r38 bionic pthread.h/time.h:
https://android.googlesource.com/platform/bionic/+/android-5.1.1_r38/libc/include/

---
The v5 and v3 reports below are historical.

# v5 hardware follow-up — 2026-11-27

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

# Minigore 2: Zombies — v3 cleanup and ABI correction
Updated 2026-11-27. Build tag: `[BOOT] Build Tag: v3-cleanup-config-abi`.

## Result and limits

The sources build into a VPK with VitaSDK under WSL, with `-Wall -Werror`
and zero compiler warnings. Host regression tests pass under AddressSanitizer
and UBSan. No FTP connection or deployment was performed.

The supplied files are newer than the handoff description. Both `log.txt`
(16:22 run) and `log_run3.txt` (17:00 run) report constructor 145 DONE, complete
158 non-null entries out of 159 slots, and enter `ANativeActivity_onCreate`.
The later log loads splash.jpg and both ambient shaders. The previous status
file is preserved locally as `diagnostics/PROJECT_STATUS.pre-v3.md`.

**This is a compiled cleanup and verified ABI repair, not a claim that the game
now runs on hardware or that the reported 0x810F70CE crash has been reproduced.**
Neither supplied dump records that value as a thread PC. The original dump
identified as 1794632153 cannot be identified as such from these local files.
A matching historical dump and executable are needed to establish that exact
crash site's instruction and cause. Do not map an old dump using a rebuilt ELF.

## Changes

- Confirmed there is no active hash-table guard or `hashtable_maybe_track` in
  either the C source or the builder. Removed stale guard documentation and
  the unused `mem_check_all_paint` declaration/no-op. No allocation addresses
  are retained or scanned after free/realloc; no engine data is repaired.
- Set `MEMALIGN_SLACK` explicitly to `0x1000`. Incoming sources had already
  removed the old 64 KB slack entirely. This implements the requested 4 KB
  cushion and zeroes both payload and cushion. malloc/calloc/realloc use
  ordinary sizes. Oversized malloc/memalign/realloc requests fail instead of
  silently returning an undersized allocation; failed realloc retains the old
  allocation. Invalid memalign alignment fails with EINVAL.
- Successful memalign logging is exactly calls 1..32, 256, 512, etc., using
  an atomic sequence counter. Failures remain visible. No global log filter
  was added: PROBE, FATAL, ASSET, LINK and other diagnostic messages remain.
  The incoming source had already removed the OVERRUN scanner; it has not
  been reintroduced, nor has any OVERRUN log message been filtered out.
- Corrected `AConfiguration_getLanguage` / `getCountry` to Android's void,
  two-argument ABI, writing exactly two bytes, without a terminating NUL.
  The incoming source wrongly wrote `out[2]` and claimed it matched Bionic.
  The earlier three-argument implementation mentioned in the handoff would
  also read an unspecified r2 as a length. That implementation is not present
  in the supplied source, and is not attributed to a dump without proof.
- Corrected NativeActivity.sdkVersion to integer 23 and the saved-state
  callback type to `void *(*)(ANativeActivity *, size_t *)`.
- Added the boot tag. The existing correct EABI memset wrappers and probe
  remain intact.
- Added `preflight.py` and `sync_build_sources.py`. All five generator heredocs
  must match the source files before any regeneration. Pre-flight checks
  brace balance, Bash syntax and Vita C syntax with `-Wall -Werror`.
  The builder clean-builds the VPK and records source/artifact SHA-256 hashes.
  `deploy.sh` refuses stale or unverified builds before opening FTP.
- Added `--no-deploy` to the builder. Default invocation still builds and
  uploads to the configured Vita. Explicit VPK uploads no longer skip a
  changed file just because its size matches. Fixed the uploader's invalid
  nested exception tuple so FTP retry handling can actually catch errors.
  No NLST is used; this uploader does not need directory listings. Any future
  listing must use LIST, per this Vita's FTP restriction.
- Replaced the misleading `map_dump_pcs.py` word-scanner with a compatibility
  entry point for `inspect_crash.py`. The new tool parses every thread's
  actual registers and stop reason, uses each module segment's runtime base,
  and refuses symbol lookup when the packaged VELF sizes differ. Matching
  sizes are a sanity check, not proof of identical build provenance.

## Constructor 145: ARM/Thumb math

These are offsets from the supplied engine binary, not addresses used in code.
The logged function pointer is 0x918922FD. Bit 0 selects Thumb state; clear it
and subtract the logged engine load base: 0x918922FC - 0x91800000 = 0x922FC.

```text
engine + 0x922FC:  b.w  0x204E3C
engine + 0x204E3C: bx   pc              ; switch from Thumb to ARM
engine + 0x204E3E: nop                 ; alignment padding
engine + 0x204E40: ldr  ip, [pc, #0]    ; read literal at 0x204E48
engine + 0x204E44: add  pc, ip, pc
engine + 0x204E48: .word 0xFFE87A68
```

In ARM state the visible PC is instruction address + 8. Thus the ADD uses
0x204E4C. The signed literal 0xFFE87A68 is -0x178598; adding it yields 0x8C8B4.
That is the PLT entry for `xt::Image::registerType()`, verified by objdump and
engine symbols. Its GOT slot is 0x8C8BC + 0x100000 + 0xD9000 + 0xB5C = 0x266418.
The exported registration function's code is at engine offset 0x19B45C.
Its prologue saves 16 bytes and reserves 56 bytes (72 total, divisible by 8),
so this prologue preserves an already aligned stack. The veneer itself does
not change SP. There is no direct AAssetManager call in constructor 145.

Calls into the Vita executable are normal when the engine reaches a resolved
libc/NDK shim through its GOT. The module containing an address alone does
not prove a bad shim or stack alignment failure.

## What the supplied dumps actually show

`latest.psp2dmp`:
- Faulting `pthread` has stop reason 0x30004, PC 0x8108ABF0, LR 0x810A01FA,
  SP 0x89780FA8, DFSR 0x807 and DFAR 0x89781000. SP is 8-byte aligned.
  The fault address is the end of the captured 256 KB thread stack.
- Its executable text segment starts at 0x8100C000. The saved pre-change VELF
  differs in size from this dump's executable; exact function attribution
  using that binary is not reliable and the new tool refuses it.
- 0x811150E0, 0x81115B20 and 0x813D0FE0 are respectively r4, r7 and SP in the
  **waiting vitaGL Garbage Collector thread**, whose PC is 0xE0007774 in
  SceLibKernel and whose stop reason is zero. They are not an unwound crash
  backtrace. The old mapper mixed ordinary register values with code pointers.

`dump_run3.psp2dmp`:
- Some later notes are truncated; thread/module records are available.
- Faulting pthread: PC 0xE009A974 in SceGxm, LR 0x8108C363, r0=0, DFAR=0x24,
  SP 0x89880C90 (8-byte aligned). This is a data abort, not an alignment fault.
- The preserved pre-change VELF segment sizes match this dump. Using its
  recorded executable text base, clear LR bit 0 and map per segment:
  0x8108C362 - 0x81061000 + 0x81000000 = ELF 0x8102B362.
  This maps to `glLinkProgram+0x80A`, immediately after a call to
  `sceGxmProgramGetParameterCount`. The zero register/fault address is
  consistent with a null program-related dereference inside GXM, but a
  matching size alone does not prove identical executable contents.
- This later shader-link failure is NOT repaired or declared solved here.
  In fact the preserved executable has null checks before that call, so a
  fresh tagged run and its exact ELF/VELF are needed before blaming shader
  compilation or bypassing checks. Do not patch fixed addresses into the shim.

The verified two-byte ABI fix removes a real buffer overrun irrespective of
whether it explains either historical dump. Asset shims are not changed based
on an unverified PC candidate.

## Build, test and deploy

Extract the ZIP directly into the existing project directory, overwriting the
included source/helper files. It does not include the APK, proprietary assets,
engine .so, SDK libraries, dumps, or compiled VPK. Keep the existing data/ tree
and libshacccg.suprx.

```bash
export VITASDK=/home/fjisjigi/vitasdk   # adjust to your installation
export PATH="$VITASDK/bin:$PATH"
bash build_all.sh --no-deploy         # clean compile, verify, no FTP
python3 test_shim_regressions.py       # optional host cc + ASan/UBSan
bash build_all.sh                     # clean compile, pre-flight, then FTP
```

If editing sources later, run `python3 sync_build_sources.py` explicitly to
update heredocs before building. This avoids silently discarding local edits.
The default remote targets remain 192.168.1.189:1337,
`ux0:data/minigore2/`, and `ux0:ajans/minigore2.vpk`.
Install the VPK and confirm the new boot tag before interpreting a log.
No automatic deletion of the installed Vita application was added.

For each hardware run retain build/minigore2, build/minigore2.velf,
build/minigore2.self, build/preflight.json, the complete log, and the new dump.
Use the executable from THAT run:

```bash
python3 inspect_crash.py newest.psp2dmp --elf saved-build/minigore2
```

The tool finds saved-build/minigore2.velf alongside the ELF, or accepts --velf.
Pre-change binaries and input hashes were preserved locally in
`diagnostics/v3-before/`; they are not shipped in the source ZIP.

## Validation performed

- All five heredocs byte-for-byte equivalent after newline normalization.
- Brace balance and Bash syntax checks passed.
- Clean VitaSDK C compilation, link, VELF, SELF and VPK generation succeeded
  with -Wall -Werror; zero warnings in the build log.
- ASan/UBSan regression harness exercises the actual source function bodies:
  two-byte language/country canaries; all three EABI memset/memclr variants;
  zeroed 4 KB slack and alignment; 512 allocation calls / 34 sampled logs;
  oversized requests; realloc failure preservation and growth.
- No hardware execution or FTP deployment was performed.

## References used to verify ABI and dump layout

- Android configuration ABI (two bytes, no NUL, void return):
  https://android.googlesource.com/platform/frameworks/native/+/d317ecf/include/android/configuration.h
- NativeActivity layout/callback ABI:
  https://android.googlesource.com/platform/development/+/f3c3a93/ndk/platforms/android-16/include/android/native_activity.h
- Vita dump record layouts:
  https://github.com/bgK/vita-core-dump/blob/master/vc_core.c
