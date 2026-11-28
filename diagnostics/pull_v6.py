import ftplib,re,datetime
from pathlib import Path
out=Path('diagnostics')/('v6-live-'+datetime.datetime.now().strftime('%Y%m%d-%H%M%S'));out.mkdir()
with ftplib.FTP() as f:
 f.connect('192.168.1.189',1337,timeout=20);f.login();f.cwd('ux0:');f.cwd('data/minigore2')
 with (out/'log.txt').open('wb') as dest:f.retrbinary('RETR log.txt',dest.write)
 f.cwd('/ux0:/data');rows=[];f.retrlines('LIST',rows.append)
 (out/'dump-list.txt').write_text('\n'.join(rows))
 dumps=[]
 for row in rows:
  m=re.search(r'(psp2core-(\d+).*\.psp2dmp)',row)
  if m:dumps.append((int(m[2]),m[1]))
 if dumps:
  _,name=max(dumps)
  with (out/name).open('wb') as dest:f.retrbinary('RETR '+name,dest.write)
  print('Newest dump downloaded:',name)
 else:print('No psp2core dumps listed in ux0:data')
print('Saved:',out)
print((out/'log.txt').read_text(errors='replace')[-15000:])
