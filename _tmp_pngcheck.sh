#!/usr/bin/env bash
set -u
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1
echo '=== current PNG headers (bit depth + color type) ==='
python3 - <<'PY'
import struct
for p in ('sce_sys/icon0.png','sce_sys/livearea/contents/bg0.png','sce_sys/livearea/contents/startup.png'):
    d = open(p,'rb').read(26)
    w,h = struct.unpack('>II', d[16:24])
    depth = d[24]; ctype = d[25]
    names = {0:'grayscale',2:'truecolor RGB',3:'indexed (palette)',4:'grayscale+A',6:'truecolor+A'}
    print('  %-42s %dx%d depth=%d colortype=%d (%s)' % (p, w, h, depth, ctype, names.get(ctype,'?')))
PY
echo
echo '=== pngquant available? ==='
which pngquant 2>/dev/null || echo '  not in WSL PATH'
pngquant --version 2>/dev/null || true
echo
echo '=== try apt install (non-interactive) ==='
sudo -n apt-get install -y pngquant 2>&1 | tail -3 || echo '  sudo/apt unavailable'