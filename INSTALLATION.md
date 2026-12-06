# Installation — Minigore 2: Zombies PS Vita Port v2.0

This is an unofficial fan port. You must supply your own legally obtained copy
of the original *Minigore 2: Zombies* game data and a compatible shader
compiler. Neither is redistributed from this project.

## 1. Install a compatible shader compiler

The port compiles GLSL shaders through a GLSL-to-Cg compiler module. The module
is proprietary and is **not** included in this package. Install one at:

- `ur0:data/libshacccg.suprx`, or
- `ur0:data/external/libshacccg.suprx`

(the port checks the bundled copy first, then these locations, then
`pd0:data/`). Without a compiler the game starts but shaders cannot compile.

Your homebrew environment normally provides this module; do not download it
from unofficial redistribution sites.

## 2. Install the VPK

1. Copy the release VPK anywhere convenient on the memory card.
2. Open VitaShell, navigate to the file, and install it.
3. The install bubble appears with title ID `MINZ00001`.

`ux0:ajans/` was only the developer's transfer directory. It is **not** a
required install location — any folder you can reach in VitaShell works.

## 3. Supply the game data

The port needs the original game files, which you must provide from your own
legitimately obtained copy of *Minigore 2: Zombies* (Android, ARM) version 1.28:

- `ux0:data/minigore2/libminigore2.so` — exactly 2,518,520 bytes,
  SHA-256 `925ae1351a5b4da4fcf0271323a864b100f23c1542460f5c8ff37b073248bf91`
- `ux0:data/minigore2/assets/` — the original game asset directory

The launcher reports the expected engine size and digest at startup if the file
is missing or wrong. No game download links are provided here.

Supported clocks and graphics settings (tested): CPU 500 MHz, GPU 111 MHz,
XBAR 166 MHz, native 960×544, 2× MSAA, 60 FPS target.

## 4. Upgrading from v1.7

- Install the v2.0 VPK over the existing bubble (title ID `MINZ00001` is
  unchanged, so the installation replaces v1.7 in place).
- **Do not delete your existing saves.** They live in
  `ux0:data/minigore2/saves/` and are picked up automatically; the save format
  is unchanged.
- Keep the game data files as they are.

## 5. Play

Launch the bubble. The startup log at `ux0:data/minigore2/log.txt` records the
engine identity check, the hook installation, the scheduler splice and the
shader-compiler module used.