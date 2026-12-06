# Relinking instructions — v2.0 (corrected, commands tested)

These instructions let you modify the LGPL-licensed libraries statically linked
into the Minigore 2: Zombies PS Vita Port executable and relink a compatible
application. They replace `evidence/license01b/RELINKING_INSTRUCTIONS.md`.
Every command below was executed during validation; the untested alternatives
are marked as such.

## Libraries and versions

| Library | License | Revision you need |
|---|---|---|
| vitaGL | LGPL-3.0-or-later | `2bdbe895ddc6a7e410a9ea55a8f53d8173c61ad8` |
| vitaShaRK | LGPL-3.0-or-later | release `v.1.7` → `df24065e65098b2d1ac533760109ad4367573f28` |
| so_util | MIT | `c4732373e33d808cd885dec3c2c75302cc4c739b` |

The corresponding source ships with the compliance bundle **as extracted source
directories** (not as tar.gz archives): `sources/vitaGL/`,
`sources/vitaShaRK/`, `sources/so_util/`.

## Install location note (corrected)

The application does **not** have to live at any particular path. `ux0:ajans/`
was only this project's development FTP transfer directory. Copy the finished
VPK anywhere convenient on the memory card and install it through VitaShell.
The title ID stays `MINZ00001`, and the runtime data stays at
`ux0:data/minigore2/` (`libminigore2.so` plus `assets/`), which is what your
existing saves are tied to.

## Prerequisites

- A VitaSDK toolchain (any location; set `VITASDK` or pass `-s`), providing
  `arm-vita-eabi-gcc`, `arm-vita-eabi-gcc-ar`, `vita-elf-create`,
  `vita-make-fself` and `vita-pack-vpk`.
- kubridge for the `ku*` entry points (already required by the loader itself).
- The application object files shipped in the compliance bundle
  (`objects/CMakeFiles/minigore2.dir/*.obj`).
- The three dependency source directories in `sources/`.

## 1. Rebuild a library you want to modify

```bash
cd sources/vitaGL        # the extracted upstream tree
# ...apply your modification to source/...
make CFLAGS='-g -Wl,-q -O3 -ffast-math -mtune=cortex-a9 -mfpu=neon \
  -Wno-incompatible-pointer-types -Wno-stringop-overflow -mfp16-format=ieee \
  -DVGL_GIT_HASH=\"2bdbe89\" -Isource'
cp libvitaGL.a /path/to/your/modified-libraries/
```

vitaShaRK builds with the same pattern (`make` with the SDK on `PATH`, its
Makefile sets `PREFIX=arm-vita-eabi`). so_util has no Makefile:

```bash
cd sources/so_util
arm-vita-eabi-gcc -std=gnu11 -O2 -Wl,-q -fno-strict-aliasing -c so_util.c -o so_util.o
arm-vita-eabi-gcc-ar rcs libso_util.a so_util.o
```

The `VGL_GIT_HASH` define reproduces the revision string the shipped library
carries (`2bdbe89`); the Makefile normally reads it from `git rev-parse`, and
the staged tree has no git metadata.

**Note on library size.** The installed archives were produced by the SDK
packager, so a local rebuild is not byte-identical (typically a few kilobytes
different). `vita-elf-create` needs the first loadable segment to stay under
about 913,848 bytes on this layout; a rebuilt vitaGL at `-O3` can exceed that.
Two options that were tested successfully: build the modified library with
`-Os`, or use a modification that does not grow the code. If the conversion
fails with "Cannot allocate 3656 bytes for SCE data", check the segment size
first.

## 2. Relink the application

```bash
./relink.sh -i objects -o relink-output -s "$VITASDK" -m /path/to/your/modified-libraries
```

`relink.sh` is the tested helper in this bundle. It links the five application
object files in the exact production order, puts your modified library
directory ahead of the SDK path so your libraries are selected, writes only
into the output directory, and exits nonzero if any input is missing.

The equivalent raw command:

```bash
arm-vita-eabi-gcc -Wl,-q -Wl,-z,nocopyreloc \
  objects/CMakeFiles/minigore2.dir/main.c.obj \
  objects/CMakeFiles/minigore2.dir/ndk_shim.c.obj \
  objects/CMakeFiles/minigore2.dir/bridge.c.obj \
  objects/CMakeFiles/minigore2.dir/opensl_audio.c.obj \
  objects/CMakeFiles/minigore2.dir/third_party/stb/stb_vorbis.c.obj \
  -o minigore2.elf \
  -L/path/to/your/modified-libraries \
  -lvitaGL -lvitashark -lSceGxm_stub -lSceKernelDmacMgr_stub -lSceShaccCg_stub \
  -lSceShaccCgExt -ltaihen_stub_weak -lSceAppMgr_stub -lSceCommonDialog_stub \
  -lSceDisplay_stub -lSceAudio_stub -lSceCtrl_stub -lSceTouch_stub \
  -lSceLibKernel_stub -lSceKernelThreadMgr_stub -lSceSysmem_stub \
  -lSceSysmodule_stub -lSceIofilemgr_stub -lmathneon -lso_util -lstdc++ \
  -lsupc++ -lkubridge_stub -lm -lpthread
```

Note: `vita-elf-create` and `vita-make-fself` take no `-ss`/`-a` options for
this project; the production conversion is the plain pair below.

## 3. Convert and package

```bash
vita-elf-create minigore2.elf minigore2.velf
vita-make-fself -c minigore2.velf eboot.bin
vita-pack-vpk -s param.sfo -b eboot.bin Minigore2-Vita.vpk     # title id MINZ00001
```

Then copy the VPK anywhere on the memory card and install it through VitaShell.

## What was validated

- Relinking the shipped objects against the installed libraries reproduces the
  released executable **byte for byte** (`608c3f8de3452ab9119f1d03318ac8dc…`,
  1,970,524 bytes).
- All three pinned revisions build from the staged sources with the recipes
  above. The rebuilt archives are not byte-identical to the installed ones
  (SDK packager toolchain and `ar` member timestamps), which is stated rather
  than glossed over.
- A test-only modification was consumed by the application link: the marker
  appears in the relinked ELF, in the VELF and in the decompressed SELF
  segments (the SELF stores its segments compressed, so a raw byte search of
  the `.self` does not find it).
- The full chain ELF → VELF → SELF was completed for a modified **so_util** and
  for a modified **vitaGL** rebuilt with `-Os` (see
  `evidence/package01b/modified-conversion-result.json` for exact commands,
  exit codes, sizes and hashes).
- `relink.sh` was executed end to end, including its missing-object failure
  path.

## Not validated

- No modified executable was deployed or hardware-tested, and none is claimed.
- No legal clearance is claimed beyond what the verified materials support.