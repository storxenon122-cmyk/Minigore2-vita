#!/usr/bin/env bash
set -eu
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1
echo '=== converting to 8-bit indexed ==='
python3 _tmp_indexed.py
echo
echo '=== specs after indexing (want depth=8 colortype=3) ==='
python3 - <<'PY'
import struct
for p in ('sce_sys/icon0.png',
          'sce_sys/livearea/contents/bg0.png',
          'sce_sys/livearea/contents/bg1.png',
          'sce_sys/livearea/contents/startup.png'):
    d = open(p, 'rb').read(26)
    w, h = struct.unpack('>II', d[16:24])
    names = {3: 'INDEXED', 2: 'RGB', 6: 'RGBA'}
    ok = 'OK' if (d[24] == 8 and d[25] == 3) else 'BAD'
    print('  %-14s %dx%d depth=%d colortype=%d(%s) [%s]' %
          (p.split('/')[-1], w, h, d[24], d[25], names.get(d[25], '?'), ok))
PY
echo
echo '=== sce_sys tree ==='
find sce_sys -type f | sort
echo
echo '=== template.xml ==='
cat sce_sys/livearea/contents/template.xml