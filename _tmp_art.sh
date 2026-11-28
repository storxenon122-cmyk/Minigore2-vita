#!/usr/bin/env bash
set -u
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1
echo '=== _la_backup (previous art) ==='
ls -la _la_backup/ 2>/dev/null
echo
echo '=== game background JPGs (Texture2048) ==='
ls -la data/assets/Texture2048/*.jpg 2>/dev/null | awk '{print $5, $9}'
echo
echo '=== atlas JPGs (could hold logo/characters) ==='
ls -la data/assets/Texture2048/*Atlas* 2>/dev/null | awk '{print $5, $9}' | head -8
echo
echo '=== any promo/feature graphics in the APK tree? ==='
find . -maxdepth 2 -iname '*feature*' -o -maxdepth 2 -iname '*promo*' -o -maxdepth 2 -iname '*banner*' 2>/dev/null | grep -v '.git' | head -10
echo
echo '=== PNG dims of the backups ==='
python3 - <<'PY'
import struct, glob, os
for p in sorted(glob.glob('_la_backup/*')):
    if p.endswith('.png'):
        d = open(p,'rb').read(26)
        w,h = struct.unpack('>II', d[16:24])
        print('  %-28s %dx%d (%d KB)' % (os.path.basename(p), w, h, os.path.getsize(p)//1024))
PY