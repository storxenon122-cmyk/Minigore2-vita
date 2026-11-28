from pathlib import Path
import shutil,hashlib,json,zipfile
r=Path('.')
out=r/'diagnostics/v6-test';out.mkdir(exist_ok=True)
for name in ('minigore2','minigore2.velf','minigore2.self','minigore2.vpk','preflight.json'):
 shutil.copy2(r/'build'/name,out/name)
report={name:hashlib.sha256((out/name).read_bytes()).hexdigest() for name in ('minigore2','minigore2.velf','minigore2.self','minigore2.vpk')}
(out/'SHA256.json').write_text(json.dumps(report,indent=2)+'\n')
log=(r/'diagnostics/v6-build.log').read_text()
assert 'warning:' not in log.lower() and 'error:' not in log.lower()
vpk=r/'build/minigore2.vpk'
with zipfile.ZipFile(vpk) as z:
 assert z.testzip() is None
 assert z.read('eboot.bin')==(r/'build/minigore2.self').read_bytes()
 assert z.read('libshacccg.suprx')==(r/'libshacccg.suprx').read_bytes()
print('Saved exact v6 binaries and hashes. Verified VPK eboot/module payloads, ZIP CRCs, and zero build warnings/errors.')
print('VPK SHA256:',report['minigore2.vpk'])
