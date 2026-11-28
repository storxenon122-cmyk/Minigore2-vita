#!/usr/bin/env bash
set -u
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1

echo '=== 1. verify the VPK contains INDEXED sce_sys pngs ==='
python3 - <<'PY'
import struct, zipfile
z = zipfile.ZipFile('build/minigore2.vpk')
names = [n for n in z.namelist() if 'sce_sys' in n]
print('  sce_sys entries in VPK:')
ok = True
for n in sorted(names):
    if n.endswith('.png'):
        d = z.read(n)[:26]
        w, h = struct.unpack('>II', d[16:24])
        depth, ctype = d[24], d[25]
        kind = {3: 'INDEXED(3)', 2: 'RGB(2)', 6: 'RGBA(6)'}.get(ctype, str(ctype))
        flag = 'OK' if ctype == 3 else 'BAD'
        if ctype != 3: ok = False
        print('    %-46s %dx%d depth=%d colortype=%s [%s]' % (n.split('/')[-1], w, h, depth, kind, flag))
    else:
        print('    ' + n)
print('  ALL INDEXED:', ok)
PY

echo
echo '=== 2. upload the fresh VPK to ux0:ajans/ (custom folder) ==='
python3 - <<'PY'
import ftplib, io
data = open('build/minigore2.vpk','rb').read()
ftp = ftplib.FTP(); ftp.connect('192.168.1.189', 1337, timeout=120)
ftp.login('anonymous',''); ftp.sendcmd('TYPE I'); ftp.cwd('ux0:')
ftp.storbinary('STOR ajans/minigore2.vpk', io.BytesIO(data))
print('  ux0:ajans/minigore2.vpk ->', ftp.size('ajans/minigore2.vpk'), 'bytes')
ftp.quit()
PY

echo
echo '=== 3. regenerate the release vpk copy ==='
cp -f build/minigore2.vpk build/minigore2-v1.2.vpk
echo "  build/minigore2-v1.2.vpk ($(stat -c%s build/minigore2-v1.2.vpk) bytes)"