import ftplib
from pathlib import Path
try:
 f=ftplib.FTP(); f.connect('192.168.1.189',1337,timeout=8); f.login(); f.cwd('ux0:data/minigore2')
 p=Path('diagnostics/device-current-log.txt')
 with p.open('wb') as out: f.retrbinary('RETR log.txt',out.write)
 print(p.read_text(errors='replace')[-8000:])
 f.cwd('ux0:data'); entries=[]; f.retrlines('LIST',entries.append)
 print('\n'.join(x for x in entries if 'psp2core' in x)); f.quit()
except Exception as e: print(type(e).__name__,str(e))
