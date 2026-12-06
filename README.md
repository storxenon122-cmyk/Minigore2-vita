# Minigore 2: Zombies for PS Vita

An unofficial fan port of *Minigore 2: Zombies* to PlayStation Vita — play the
game natively on your Vita with improved performance, restored audio, native
resolution and enhanced controls.

This is a free, noncommercial fan project. *Minigore 2: Zombies* is a game by
Mountain Sheep; all rights in the original game remain with their owners.

**Version: v2.0** · **Title ID: `MINZ00001`** · Tested on PS Vita 1000.

## About

*Minigore 2: Zombies* is a game by Mountain Sheep. This project lets you run it
on a homebrew-enabled PlayStation Vita using the port's executable together
with the compatible game data.

## What's new in v2.0

- Native **960×544** resolution with **2× MSAA**.
- Up to **60 FPS** with improved frame pacing (heavy combat may still dip).
- Improved game feel and timing during action.
- Restored and improved music and sound effects (playback, looping, stutter).
- Improved dual-analog and touchscreen controls.
- Faster startup and loading.
- Safer, more stable shop transitions.
- More reliable saves and purchases.

## Downloads

Download the release files from the [Releases page](https://github.com/storxenon122-cmyk/Minigore2-vita/releases):

- **v2.0 (latest):** `Minigore2-Vita-v2.0.vpk` + `Minigore2-Data-v2.0.zip`
  — [v2.0 release](https://github.com/storxenon122-cmyk/Minigore2-vita/releases/tag/v2.0)
- **v1.7 (previous):** `Minigore2-Vita-v1.7.vpk` + `Minigore2-Data-v1.7.zip`
  — [v1.7 release](https://github.com/storxenon122-cmyk/Minigore2-vita/releases/tag/v1.7)

Each release provides exactly two player downloads: the Vita installer package
(VPK) and the compatible game-data archive (ZIP).

## Requirements

- A homebrew-enabled PlayStation Vita (Vita 1000 tested).
- **kubridge** installed.
- A compatible **libshacccg.suprx** shader compiler at
  `ur0:data/libshacccg.suprx`. Most homebrew setups already have this — if it is
  already installed in a supported location, you do not need to reinstall it.

You do **not** need to compile anything to play the game.

## Installation

You can install using whichever method you prefer: **VitaShell**, **WinSCP**
(FTP), or **USB**.

1. **Download** the VPK and the data ZIP for the release you want from the
   [Releases page](https://github.com/storxenon122-cmyk/Minigore2-vita/releases).
2. **Copy the VPK to your Vita** using one of:
   - **VitaShell** — enable FTP (`SELECT` in VitaShell) or use USB mode, then
     copy the `.vpk` to any folder (e.g. `ux0:`) with VitaShell's file browser.
   - **WinSCP** — connect to your Vita over the network (FTP) and transfer the
     `.vpk` to the memory card. WinSCP transfers files over FTP only.
   - **USB cable** — use the Vita's USB storage mode (or a content manager),
     then drag the file across.
3. **Install** with VitaShell: open the `.vpk` and choose Install. The bubble
   appears as **Minigore 2: Zombies** (`MINZ00001`). Upgrading from an earlier
   version installs over the existing bubble — keep your saves.
4. **Add the game data:** extract the data ZIP and copy the `minigore2` folder
   inside it into `ux0:data/`. Afterwards you must see:

```
ux0:data/minigore2/
├── libminigore2.so
└── assets/
```

5. **Launch** *Minigore 2: Zombies* from the LiveArea bubble. Existing saves in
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
materials** are provided as release attachments that accompany the published
binary releases.

*Minigore 2: Zombies* and its assets remain the property of their owners; this
unofficial, noncommercial fan project is a fan port.