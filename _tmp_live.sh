#!/usr/bin/env bash
set -u
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1
echo '=== 1. what is in Downloads/live ==='
find /mnt/c/Users/fjisjigi/Downloads/live -type f 2>/dev/null | head -20
echo
echo '=== 2. specs of the live assets ==='
python3 - <<'PY'
import struct, os, glob
base = '/mnt/c/Users/fjisjigi/Downloads/live'
if os.path.isdir(base):
    for p in sorted(glob.glob(base + '/**/*', recursive=True)):
        if os.path.isdir(p):
            continue
        rel = os.path.relpath(p, base)
        if p.lower().endswith('.png'):
            d = open(p, 'rb').read(26)
            w, h = struct.unpack('>II', d[16:24])
            depth, ctype = d[24], d[25]
            # chunks
            data = open(p, 'rb').read()
            pos, kinds = 8, []
            while pos + 8 <= len(data):
                ln, = struct.unpack('>I', data[pos:pos+4])
                typ = data[pos+4:pos+8].decode('latin1')
                kinds.append(typ)
                if typ == 'IEND':
                    break
                pos += 12 + ln
            print('  %-46s %dx%d depth=%d colortype=%d chunks=%s (%d bytes)' %
                  (rel, w, h, depth, ctype, kinds, os.path.getsize(p)))
        else:
            print('  %-46s (%d bytes)' % (rel, os.path.getsize(p)))
else:
    print('  /mnt/c/Users/fjisjigi/Downloads/live NOT FOUND')
PY
echo
echo '=== 3. current project sce_sys ==='
find sce_sys -type f | sort
echo
echo '=== 4. current VPK internal layout (are eboot.bin/sce_sys at root?) ==='
python3 - <<'PY'
import zipfile
z = zipfile.ZipFile('build/minigore2.vpk')
names = z.namelist()
roots = sorted(set(n.split('/')[0] for n in names))
print('  root entries:', roots)
print('  total entries:', len(names))
for n in names:
    if 'eboot' in n or n.startswith('sce_sys'):
        print('   ', n)
PY