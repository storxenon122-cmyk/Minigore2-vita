from pathlib import Path
for name in ('ndk_shim.c','bridge.c','opensl_audio.c'):
 p=Path(name);s=p.read_text().replace('extern void vita_log(const char *fmt, ...);','extern void vita_log(const char *fmt, ...) __attribute__((format(printf, 1, 2)));').replace('extern void vita_log(const char *, ...);','extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));');p.write_text(s)
p=Path('bridge.c');s=p.read_text().replace('#define ANDROID_ABI', '_Static_assert(sizeof(time_t)==4, "Android difftime arguments are 32-bit");\n#define ANDROID_ABI',1);p.write_text(s)
p=Path('CMakeLists.txt');s=p.read_text().replace('    # note: no audio stub - OpenSL ES is emulated entirely in ndk_shim.c','    # OpenSL PCM interfaces are implemented in opensl_audio.c.');p.write_text(s)
p=Path('PROJECT_STATUS.md');old=p.read_text();p.write_text('''# v6 audit — 2026-11-27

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

'''+old)
