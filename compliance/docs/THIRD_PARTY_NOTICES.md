# Third-party notices — Minigore 2: Zombies PS Vita Port v2.0

Final for the v2.0 release candidate. This file ships with the package and the
compliance bundle.

## 1. Port source

Minigore 2: Zombies — PS Vita Port
Copyright (c) 2026 storxenonn
Licensed under the MIT License; the full text is in `LICENSE` in this package.

This license covers the port's own code only. It does not cover the original
game, its engine or its assets, Sony components, or third-party libraries, each
of which carries its own terms.

## 2. so_util — MIT

ELF loader for running Android shared libraries (.so) on PlayStation Vita.
Originally written by TheFloW; extended by Rinnegatamante.
`https://github.com/Rinnegatamante/so_util`
(revision `c4732373e33d808cd885dec3c2c75302cc4c739b`)

```
The MIT License (MIT)

Copyright (C) 2022 Andy Nguyen

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## 3. vitaGL — LGPL-3.0-or-later

`https://github.com/Rinnegatamante/vitaGL`
(revision `2bdbe895ddc6a7e410a9ea55a8f53d8173c61ad8`)

Copyright (C) Rinnegatamante and contributors.

This program is free software: you can redistribute it and/or modify it under
the terms of the GNU Lesser General Public License as published by the Free
Software Foundation, either version 3 of the License, or (at your option) any
later version. The full text is in `licenses/vitagl-COPYING.LESSER.txt` (the
repository also carries `COPYING`, GPL-3, in `licenses/vitagl-COPYING.txt`).

vitaGL is statically linked into this application. The complete corresponding
source of the linked version is provided as the extracted upstream tree
`sources/vitaGL/`, together with the application object files, the build
configuration and `relink.sh` / `relink/RELINKING_INSTRUCTIONS.md`, so you can
modify the library and relink the application.

## 4. vitaShaRK — LGPL-3.0-or-later

`https://github.com/Rinnegatamante/vitaShaRK`
(release `v.1.7`, commit `df24065e65098b2d1ac533760109ad4367573f28`)

Copyright (C) Rinnegatamante and contributors.

This program is free software: you can redistribute it and/or modify it under
the terms of the GNU Lesser General Public License as published by the Free
Software Foundation, either version 3 of the License, or (at your option) any
later version — the installed header declares "version 3 of the License, or (at
your option) any later version", and that is the grant applied here. The full
text is in `licenses/vitashark-LICENSE.txt`.

The complete corresponding source of the linked version is provided as the
extracted upstream tree `sources/vitaShaRK/`.

vitaShaRK is an open-source front-end for shader compilation. It is **not**
Sony's `libshacccg.suprx`, which is proprietary and **not** redistributed with
this package: you supply your own compatible shader compiler, as described in
the installation guide.

## 5. libmathneon — MIT

MIT notice in the installed `math_neon.h`.

## 6. stb_vorbis — MIT

`third_party/stb/stb_vorbis.c` and `.h`
Copyright (c) Sean Barrett; MIT license option in the vendored file header.

## 7. OpenSL ES headers — Khronos

`third_party/SLES/OpenSLES.h`, `OpenSLES_Android.h`, `OpenSLES_Platform.h`
Copyright The Khronos Group Inc.; permission notice reproduced in those files.

## 8. Android compatibility headers

Android open-source permissive headers used by the NDK shim.

## 9. GCC runtime libraries

`libstdc++` and `libsupc++` are distributed under the GPL-3 **with the GCC
Runtime Library Exception**; the exception permits distributing programs that
link against them without the program itself becoming GPL-licensed. The
exception text is available with the GCC runtime documentation.

## 10. newlib

`libm` and `libpthread` come from newlib, a collection of permissively licensed
files; the notices ship with the toolchain.

## 11. PlayStation Vita SDK

Stub libraries and headers provided with the VitaSDK are used under the
VitaSDK's own terms.

## 12. Original game

Minigore 2: Zombies is a game by Mountain Sheep. This is an unofficial,
noncommercial fan port for PlayStation Vita. This package does not include the
original game, its engine, or its assets: users supply their own legitimately
obtained compatible game files, as described in the installation guide. All
rights in the original game remain with their owners.

## 13. LiveArea artwork

The LiveArea graphics in this package are derived from the original game's
imagery. They are included in the **private** release candidate only; public
distribution requires either written permission from the rights holder or
independently created replacements of identical dimensions and format. No
endorsement by Mountain Sheep or Sony is implied.