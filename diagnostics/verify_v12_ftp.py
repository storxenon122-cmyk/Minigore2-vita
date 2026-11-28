import ftplib,hashlib,json
from pathlib import Path
local=Path('build/minigore2.vpk')
expected=hashlib.sha256(local.read_bytes()).hexdigest()
with ftplib.FTP() as ftp:
 ftp.connect('192.168.1.189',1337,timeout=30)
 ftp.login()
 ftp.cwd('ux0:')
 listing=[]
 ftp.retrlines('LIST ajans',listing.append)
 digest=hashlib.sha256();size=[0]
 def receive(block):
  digest.update(block);size[0]+=len(block)
 ftp.retrbinary('RETR ajans/minigore2.vpk',receive,32768)
 actual=digest.hexdigest()
 if actual!=expected or size[0]!=local.stat().st_size:raise RuntimeError('Remote VPK differs from checked local build')
 report={'remote':'ux0:ajans/minigore2.vpk','bytes':size[0],'sha256':actual,'verified':True,'listing':listing}
 Path('diagnostics/v12-deployment-verification.json').write_text(json.dumps(report,indent=2)+'\n')
 print('Verified remote VPK:',size[0],'bytes; SHA256',actual)


