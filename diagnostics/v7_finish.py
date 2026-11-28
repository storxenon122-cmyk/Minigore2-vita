from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text().replace('if (!a->fp || fseek(a->fp, (long)a->pos, SEEK_SET)) return -1;', '/* read/seek/getBuffer keep the stream and logical cursor synchronized.\n         * Seeking before every read discards stdio read-ahead during Ogg decoding. */\n        if (!a->fp) return -1;');p.write_text(s)
p=Path('test_io_regressions.py');s=p.read_text().replace('  assert(!memcmp(AAsset_getBuffer(a),"abcdef",6));', '  assert(AAsset_read(a,out,2)==2 && !memcmp(out,"cd",2));\n  assert(AAsset_seek(a,-2,SEEK_CUR)==2);\n  assert(!memcmp(AAsset_getBuffer(a),"abcdef",6));');p.write_text(s)
p=Path('PROJECT_STATUS.md');s=p.read_text();p.write_text('''# v7 tutorial stall diagnostic build — 2026-11-27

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
'''+s)
p=Path('package_sources.py');s=p.read_text().replace('minigore2-v6-audited-sources.zip','minigore2-v7-tutorial-sources.zip').replace('diagnostics/v6-build.log','diagnostics/v7-build.log');p.write_text(s)
