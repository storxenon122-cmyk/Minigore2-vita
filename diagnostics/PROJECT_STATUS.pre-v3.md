# Minigore 2: Zombies — PS Vita Port: Status & Fix List
_Updated: 2026-11-27 (after the 21:55 run with probes)_

## 1. Where the port stands (verified, not assumed)

Boot chain works end to end:
vitaGL init → `ndk_shim_init` (261 dynlib entries) → engine load at `0x91800000`
(7191 dynsym / 6765 rel.dyn / 4357 rel.plt) → **317 imports resolved, 0 unresolved**
→ `.init_array` entries **0 → 145 of 159** executed.

**The original crash is ROOT-CAUSED, FIXED and PROBE-VERIFIED:**
`__aeabi_memset4` (ARM EABI order `(dest, n, c)`) was mapped straight to `memset`
(order `(dest, c, n)`). Every hash-table `-1` fill therefore wrote **255 bytes of the
count value** (`n=16 → 0x10101010`, `n=112 → 0x70`) into tiny blocks, poisoning
bucket entries and node `next` fields → `rehash()` computed
`entries + 0x10101010*40` → SIGSEGV at `rehash+0x60` (`0x9197F0D2`).
Current build proves the fix live:
```
[LINK] RESOLVED __aeabi_memset4 -> 0x8107F799        (the wrapper; addresses shift per build)
[MEM ] PROBE __aeabi_memset4(dest=0x81505950, n=32, c=0xFF) -> memset(dest, c, n)
```
`0x10101010` is gone, init_array passed the old crash point (141 → 145).

## 2. OPEN ITEM (top priority): crash at `.init_array[145/159]`

- Dump downloaded: `psp2core-1794632153` → `latest.psp2dmp` (newest; older = `1794621144`).
- Last log line: `[INIT] .init_array[145/159] @ 0x918922FD`.
- Register blob contains eboot pointers (`0x810F70CE` PC candidate; frames
  `0x811150E0`, `0x81115B20`, `0x813D0FE0` — likely our shim functions).
- **Next step:** run `map_dump_pcs.py latest.psp2dmp` against the CURRENT build
  (never hardcode addresses — they shift every rebuild), then disassemble the mapped
  site. If the PC lands in our shims, ctor 145 is calling a shim with unexpected
  arguments; if in the engine, disassemble around it and check for another EABI
  helper or a Vita-unsupported path. (One earlier parse of the blob was
  inconsistent between runs — re-verify before concluding.)

## 3. Bugs / debris to remove (priority order)

1. **HASHTABLE GUARD is now actively dangerous.** It fired 12× at 21:55:52 zeroing
   words in the tracked `0xA0` block — but that block was **freed** when
   `rehash(32)` grew the entry pool (allocations move), and the values it "fixed"
   were live data (the five ReflectType pointers `0x81762E20/0x81782F00/0x81792FB0/
   0x817A3060`). → Delete the guard + `hashtable_maybe_track` entirely: the
   corruption was our memset4 bug, now fixed and probe-proven.
2. **`MEMALIGN_SLACK = 0x10000` (64 KB per allocation)** — hundreds of allocations
   means tens of MB plus a 64 KB memset each (slow). The paint-sentinel theory it
   existed for is dead. → drop to `0x1000` (or 0), keep the zeroing.
3. **Log spam:** 2 lines per `memalign` × hundreds = thousands of noise lines, and
   the asset phase will spam far more. → log first N + every 256th only; keep
   OVERRUN / GUARD / PROBE / `[FATAL]` / `[MISSING SYMBOL]` / `[ASSET]` / `[LINK]`.
4. **Probes** (`[LINK] RESOLVED …`, `[MEM ] PROBE …`): keep until the 145 crash is
   identified, then remove or gate behind a debug define.
5. **`shim_realloc` bookkeeping:** `g_mem_last` can be fooled by realloc'd blocks —
   low priority, correctness of the copy is already fixed.
6. **General rule:** any "track this allocation address" logic must handle the
   allocator moving/freeing blocks.

## 4. Deployment & debug-cycle hygiene (these cost 3 cycles)

- **Always delete `ux0:app/MINZ00001` before installing** — old bubbles shadow new
  installs silently; the "fix didn't work" report was actually the old bubble.
- **Log a build tag at boot** (e.g. `[BOOT] build=…`) so any run can be attributed
  to a binary instantly.
- **Confirm a new run happened** before analyzing: newest banner timestamp must be
  newer than the deploy; count runs.
- **Dumps accumulate in `ux0:data/`** — always take the highest numeric
  `psp2core-*` ID (1794632153 fresh, 1794621144 stale).
- **This Vita's FTP rejects `NLST` (502)** — use `cwd('ux0:data') + LIST`
  (`analyze_run.py`/`hunt_dump.py` need this; already fixed in the pull scripts).
- **Symbol addresses shift every rebuild** (wrapper `0x810027FC → 0x8107F799`) —
  analysis must always `nm` the current build.
- **Precheck before every build** (heredoc ↔ source diff, `-Wall` compile, brace
  balance) — this ended the string of failed builds.

## 5. Preferences / environment rules (unchanged)

- Data: `ux0:data/minigore2/` · VPK: `ux0:ajans/` · FTP `192.168.1.189:1337`.
- `build_all.sh` is the master generator; every fix must be mirrored in its heredocs.
- `vita_log`: timestamped append to `log.txt`, flush + close per call.
- `__android_log_print` must always resolve (`forced_android_log_print`) — the
  engine must never hit the unresolved-symbol abort.
- Shell work goes through helper scripts in the opencode temp dir (PowerShell
  mangles `$(...)`, `$var`, `<`, `|`).
- WSL awk is mawk (no `strtonum`) — use Python for symbol mapping.
- Crash mapping: `link = runtime − (runtime_base − 0x81000000)`; engine base
  `0x91800000`; binary is Thumb-2.
- User supplies `log.txt` + newest `.psp2dmp` per cycle; never rebuild/redeploy
  mid-test.

## 6. Asset flattening (this task)

- `C:\Users\fjisjigi\Downloads\minigore2_flat` — **4650 files + `_manifest.txt`,
  145.8 MB**, all directories flattened; 1086 basename collisions renamed with the
  full relative path encoded.
- **NOT deployable as game data:** the engine resolves assets by path from
  `ux0:data/minigore2/assets` via the AAssetManager shim. The flat copy is a
  transfer/backup set; reconstruct folders from `_manifest.txt` if needed (or just
  upload the original tree — the Vita FTP deploy handles folders).
- Note: the tree also contains `Minigore2.apk` (54.3 MB) and `classes.dex`
  (6.2 MB) — the original Android package (reference only; not used on Vita).