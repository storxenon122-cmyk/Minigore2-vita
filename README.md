# Minigore 2: Zombies for PS Vita

An unofficial, noncommercial **fan port** of *Minigore 2: Zombies* to
PlayStation Vita. All runtime development, hardware acceptance and the v2.0
release packaging are complete.

This port does **not** contain the original game. You must supply your own
legitimately obtained copy of the original game data. No original game files,
engine, assets, or the proprietary shader compiler are redistributed here.

- Version: `02.00`
- Title ID: `MINZ00001`
- Runtime data location: `ux0:data/minigore2/`

## What is new in v2.0

- Native **960×544** rendering with **2× MSAA**.
- Gameplay targeting **up to 60 FPS**, with improved frame pacing and a
  simulation catch-up so movement and combat keep their intended pace when
  rendering slows in heavy combat.
- Faster, more stable startup loading.
- Restored and corrected music playback, pitch and looping, with audio queue
  and stream fixes for tapping, stuttering and track-change instability.
- Improved dual-analog and touchscreen input, including simultaneous mixed
  input and more reliable menu navigation.
- Safer, bounded shop transitions with improved cleanup.
- More reliable save and purchase handling; save persistence after death and
  after exiting mid-fight was tested during development.
- A corrected startup OpenGL compatibility warning (invalid enum).
- A smaller VPK, because the proprietary shader compiler is no longer bundled
  and is supplied from your own environment.

Details are in `CHANGELOG_V2.0.md`; the limitations that remain are listed in
`KNOWN_ISSUES_V2.0.md`.

## Requirements

- A hacked PlayStation Vita (Vita 1000 tested).
- A compatible shader compiler installed at `ur0:data/libshacccg.suprx`
  (or `ur0:data/external/libshacccg.suprx`). The port does not bundle this
  module; it is proprietary and must come from your own environment.
- kubridge (`ku*` entry points are used by the loader).
- Your own copy of *Minigore 2: Zombies* v1.28 (Android, ARM) for the game data
  (engine `libminigore2.so` and the original asset directory).
- Recommended / tested configuration: CPU 500 MHz, GPU 111 MHz, XBAR 166 MHz,
  native resolution, 2× MSAA, 60 FPS target.

See `INSTALLATION.md` for the full, step-by-step setup (compiler, VPK install,
game data placement, saves and upgrades from v1.7).

## Build from source

- VitaSDK with `VITASDK` set, CMake, Make, Python 3 and Bash.
- On Linux or a VitaSDK-enabled shell:

  ```bash
  export VITASDK=/usr/local/vitasdk
  bash build_all.sh --no-deploy
  ```

- Run the source-level regression/preflight checks with `python3 preflight.py`.
- The LGPL dependencies (vitaGL, vitaShaRK, so_util) are vendored at pinned
  revisions under `compliance/sources/` with their license texts; the
  production relinking route is documented in `RELINKING_INSTRUCTIONS.md`.

The build produces the Vita package; it never connects to FTP and never deploys
automatically.

## Legal and credits

*Minigore 2: Zombies* is a game by **Mountain Sheep**. This is an unofficial,
noncommercial fan port. No game data is included or redistributed; you must
supply your own. All rights in the original game remain with their owners.

The existing LiveArea artwork is retained unchanged; third-party
redistribution permission for that artwork is handled separately and is not
implied by this repository.

Dependency credits: vitaGL and vitaShaRK and the so_util extension by
Rinnegatamante (so_util builds on TheFloW's original; MIT copyright Andy
Nguyen); stb_vorbis by Sean Barrett; OpenSL ES headers by Khronos; GCC runtime,
newlib and the VitaSDK under their respective terms. See
`THIRD_PARTY_NOTICES.md`.

This port was developed with the assistance of AI tools; all changes were
reviewed and verified against the source and on hardware.

## Releases

Public release availability, download links and VitaDB submission are handled
separately and are pending the artwork redistribution decision. No private
release candidate, game data, or proprietary compiler is distributed from this
repository.