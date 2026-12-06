# Minigore 2: Zombies for PS Vita

An unofficial fan port of *Minigore 2: Zombies* to PlayStation Vita — play the
game natively on your Vita with improved performance, restored audio, native
resolution and enhanced controls.

This is a free, noncommercial fan project. *Minigore 2: Zombies* is a game by
Mountain Sheep; all rights in the original game remain with their owners.

**Version: v2.0** · **Title ID: `MINZ00001`** · Tested on PS Vita 1000.

## About

*Minigore 2: Zombies* is a game by Mountain Sheep. This project lets you run it
on a hacked PlayStation Vita using the port's executable together with your own
copy of the original Android game files.

## What's new in v2.0

- Native **960×544** resolution with **2× MSAA**.
- Up to **60 FPS** with improved frame pacing (heavy combat may still dip).
- Improved game feel and timing during action.
- Restored and improved music and sound effects (playback, looping, stutter).
- Improved dual-analog and touchscreen controls.
- Faster startup and loading.
- Safer, more stable shop transitions.
- More reliable saves and purchases.

See **Known issues** below.

## Requirements

- A homebrew-enabled PlayStation Vita (Vita 1000 tested).
- **kubridge** installed.
- A compatible **libshacccg.suprx** shader compiler at
  `ur0:data/libshacccg.suprx`. Most homebrew setups already have this — if it is
  already installed in a supported location, you do not need to reinstall it.
- Your own copy of the compatible *Minigore 2: Zombies* game data (Android, ARM,
  version 1.28 — the build this port was tested against).

You do **not** need to compile anything to play the game.

## Download

The **v2.0** (latest) and **v1.7** (previous) releases are being finalized and
are **not published yet** — no download is available from this repository at
this time. This repository does not redistribute the original game data; you
provide it yourself from your own copy of the game.

## Installation

You can install using whichever method you prefer: **VitaShell**, **WinSCP**
(FTP), or **USB**.

**1. Copy the VPK to your Vita** using one of:

- **VitaShell** — enable FTP (`SELECT` in VitaShell) or use USB mode, then copy
  the `.vpk` to any folder (e.g. `ux0:`) with VitaShell's file browser.
- **WinSCP** — connect to your Vita over the network (FTP) and transfer the
  `.vpk` to the memory card. WinSCP transfers files over FTP only.
- **USB cable** — use the Vita's USB storage mode (or a content manager), then
  drag the file across.

**2. Install** with VitaShell: open the `.vpk` and choose Install. The bubble
appears as **Minigore 2: Zombies** (`MINZ00001`). Upgrading from an earlier
version installs over the existing bubble — keep your saves.

**3. Add the game data** so the folder looks like this:

```
ux0:data/minigore2/
├── libminigore2.so
└── assets/
```

Create `ux0:data/minigore2/` and place your own copy of the compatible Android
`libminigore2.so` engine and the `assets/` folder there. The port reads its data
from this location only.

**4. Launch** *Minigore 2: Zombies* from the LiveArea bubble. Existing saves in
`ux0:data/minigore2/saves/` are picked up automatically.

### Recommended settings (optional, for performance)

Tested configuration: CPU 500 MHz, GPU 111 MHz, XBAR 166 MHz, native 960×544,
2× MSAA, 60 FPS target. These are performance recommendations only — they are
not required to play, and the rendering settings are not user-adjustable.

## Known issues

- Startup and loading take some time and vary with your memory card and system
  conditions.
- Returning from the shop to gameplay has a noticeable re-entry delay.
- Movement is paused while an achievement is on screen.
- Frame rate can dip during heavy combat (the port targets up to 60 FPS).

These are accepted for this release.

## Licensing

The port's own source code is licensed under the **MIT License** — see
`LICENSE`. The port uses third-party components with their own licenses
(vitaGL: LGPL-3.0-or-later; vitaShaRK: LGPL-3.0-or-later; so_util: MIT, and
others). The complete **third-party notices, corresponding source and relinking
materials** will be provided as release attachments that accompany published
binary releases; they are not distributed from this repository tree.

*Minigore 2: Zombies* and its assets remain the property of their owners; this
unofficial, noncommercial fan project does not redistribute the original game.