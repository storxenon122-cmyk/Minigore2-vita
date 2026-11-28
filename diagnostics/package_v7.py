from pathlib import Path
import shutil,hashlib,json
p=Path('package_sources.py');s=p.read_text().replace("'test_pipes.py', 'test_sync.py', 'package_sources.py',","'test_pipes.py', 'test_sync.py', 'test_looper.py', 'package_sources.py',");p.write_text(s)
out=Path('diagnostics/v7-test');out.mkdir(exist_ok=True)
for name in ('minigore2','minigore2.velf','minigore2.self','minigore2.vpk','preflight.json'):shutil.copy2(Path('build')/name,out/name)
(out/'SHA256.json').write_text(json.dumps({p.name:hashlib.sha256(p.read_bytes()).hexdigest() for p in out.iterdir() if p.name!='SHA256.json'},indent=2))
log=Path('diagnostics/v7-build.log').read_text();assert 'warning:' not in log.lower() and 'error:' not in log.lower()
p=Path('diagnostics/verify_v7_ftp.py');p.write_text(Path('diagnostics/verify_v6_ftp.py').read_text().replace('v6-deployment-verification.json','v7-deployment-verification.json'))
