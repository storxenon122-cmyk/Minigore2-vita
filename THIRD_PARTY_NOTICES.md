# Third-party notices

This file lists the third-party components that apply to this port and to
projects built from this source tree. Read it together with `LICENSE`.

## 1. Port source

Minigore 2: Zombies — PS Vita Port
Copyright (c) 2026 storxenonn
Licensed under the MIT License (see `LICENSE`).

This license covers the port's own code only. It does not cover the original
game, its engine, its assets, Sony components, or third-party libraries, each
of which carries its own terms.

## 2. so_util

ELF loader for running Android shared libraries on the PlayStation Vita.
Originally written by TheFloW; extended by Rinnegatamante.
`https://github.com/Rinnegatamante/so_util`
(revision `c4732373e33d808cd885dec3c2c75302cc4c739b`) — MIT License.

## 3. vitaGL

`https://github.com/Rinnegatamante/vitaGL`
(revision `2bdbe895ddc6a7e410a9ea55a8f53d8173c61ad8`)
Licensed under the GNU Lesser General Public License, version 3 or later.
This product includes software developed by Rinnegatamante and contributors.
The complete corresponding source of the linked library is provided with this
package under `compliance/sources/vitaGL` (see `RELINKING_INSTRUCTIONS.md`).

## 4. vitaShaRK

`https://github.com/Rinnegatamante/vitaShaRK`
(release v.1.7, commit `df24065e65098b2d1ac533760109ad4367573f28`)
Licensed under the GNU Lesser General Public License, version 3.
The complete corresponding source is provided under
`compliance/sources/vitaShaRK`.

vitaShaRK is an open-source GLSL-to-program front-end. It is **not** Sony's
proprietary `libshacccg.suprx`, and this package does not redistribute that
module: users supply their own compatible compiler, as described in
`INSTALLATION.md`.

## 5. libmathneon

MIT notice, as shipped in the installed `math_neon.h`.

## 6. stb_vorbis

`third_party/stb/stb_vorbis.c` — public-domain / MIT option in the vendored
file header (Sean Barrett).

## 7. OpenSL ES headers

Khronos permission and copyright notice from `third_party/SLES/OpenSLES*.h`.

## 8. Android compatibility headers

Android open-source permissive headers used by the NDK shim.

## 9. GCC runtime libraries

`libstdc++` / `libsupc++` — the GCC Runtime Library Exception applies.

## 10. newlib (`libm`, `libpthread`)

newlib collection of permissive licenses; notices retained with the toolchain.

## 11. PlayStation Vita SDK

Stub libraries and headers provided with the VitaSDK, used under the VitaSDK's
own terms.

## 12. Original game

Minigore 2: Zombies is a game by Mountain Sheep
(`net.mountainsheep.minigore2zombies`). This is an unofficial, noncommercial
fan port for PlayStation Vita. The port does **not** include the original
game, its engine, or its assets: users must supply their own legitimately
obtained compatible game files (see `INSTALLATION.md`). All rights in the
original game remain with their owners.