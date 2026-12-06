# Minigore 2: Zombies for PS Vita

An unofficial fan port of *Minigore 2: Zombies* to PlayStation Vita — play the
game natively on your Vita with improved performance, restored audio, native
resolution and enhanced controls.

This is a free, noncommercial fan project. It does **not** include the original
game: you supply your own legally obtained copy of the game data.

**Version: v2.0** · **Title ID: `MINZ00001`** · Tested on PS Vita 1000.

## About

*Minigore 2: Zombies* is a game by Mountain Sheep. This project lets you run it
on a hacked PlayStation Vita using the port's executable together with your own
copy of the original Android game files. No game data is bundled or
redistributed here.

## What's new in v2.0

- Native **960×544** resolution with **2× MSAA**.
- Up to **60 FPS** with improved frame pacing (heavy combat may still dip).
- Improved game feel and timing during action.
- Faster startup and loading.
- Restored and improved music and sound effects (playback, looping, stutter).
- Improved dual-analog and touchscreen controls.
- Safer, more stable shop transitions.
- More reliable saves and purchases.

See **Known issues** below.

## Requirements

- A homebrew-enabled PlayStation Vita (Vita 1000 tested).
- **kubridge** installed.
- A compatible **libshacccg.suprx** shader compiler at
  `ur0:data/libshacccg.suprx`. Most homebrew setups already have this — you only
  need to install it if it is missing. The port uses your existing copy and does
  not download or bundle its own.
- Your own legally obtained copy of *Minigore 2: Zombies* (Android, ARM),
  version **1.28** — the build this port was tested against — providing the game
  data.

You do **not** need WSL, Linux, Python, CMake or VitaSDK just to play.

## Download

Get the files from the **Releases** page (right side of this page).

The **v2.0** release is being prepared and is **not published yet**; when it is
published it will provide the port package (`.vpk`). No v1.7 or v2.0 download is
available from this repository at this time. The original game data is **not**
distributed — you provide it yourself from your own copy of the game.

## Installation

You can install using whichever method you prefer: **VitaShell**, **WinSCP**
(FTP), or **USB**.

**1. Copy the VPK to your Vita** using one of:

- **VitaShell** — enable FTP (`SELECT` in VitaShell) or use USB mode, then copy
  the `.vpk` to any folder (e.g. `ux0:`) with VitaShell's file browser.
- **WinSCP** — connect to your Vita over the network (FTP) and transfer the
  `.vpk` to the memory card. WinSCP transfers files over FTP only; it is a
  separate method from VitaShell.
- **USB cable** — use the Vita's USB storage mode (or a content manager) and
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

Create `ux0:data/minigore2/` and place your own copy of the original Android
`libminigore2.so` engine and the `assets/` folder there, exactly as laid out
above. The port reads its data from this location only — a random APK or
unorganized file set will not work.

**4. Launch** *Minigore 2: Zombies* from the LiveArea bubble.

If you installed an older version before, the title ID is unchanged, so existing
saves in `ux0:data/minigore2/saves/` are picked up automatically.

### Recommended settings (optional, for performance)

Tested configuration: CPU 500 MHz, GPU 111 MHz, XBAR 166 MHz, native 960×544,
2× MSAA, 60 FPS target. These are performance recommendations only — they are
not required to play.

## Known issues

- Startup and loading take some time and vary with your memory card and system
  conditions; expect a noticeable wait before the game becomes interactive.
- Returning from the shop to gameplay has a noticeable re-entry delay.
- Movement is paused while an achievement is on screen.
- Frame rate can dip during heavy combat (the port targets up to 60 FPS).

These are accepted for this release.

## Credits

- **Mountain Sheep** — original *Minigore 2: Zombies*.
- **storxenonn** — the PS Vita port.
- **Rinnegatamante** — vitaGL, vitaShaRK and applicable so_util contributions.
- **TheFloW** — so_util.
- **Sean Barrett** — stb_vorbis.
- **Khronos Group** — OpenSL ES.
- **VitaSDK contributors** — PlayStation Vita development tools.

This project was developed with AI assistance and tested on real PS Vita
hardware.

## Licensing

The port's own source code is licensed under the **MIT License** — see
`LICENSE`. The port uses third-party components with their own licenses
(vitaGL: LGPL-3.0-or-later; vitaShaRK: LGPL-3.0-or-later; so_util: MIT, and
others). The complete **third-party notices, corresponding source and relinking
materials** will be provided as release attachments that accompany published
binary releases; they are not distributed from this repository tree.

*Minigore 2: Zombies* and its assets remain the property of their owners; this
unofficial, noncommercial fan project distributes no original game files.