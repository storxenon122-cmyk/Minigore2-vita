import ftplib,re
from pathlib import Path
f=ftplib.FTP();f.connect('192.168.1.189',1337,timeout=15);f.login();f.cwd('ux0:');f.cwd('data')
rows=[];f.retrlines('LIST',rows.append)
Path('diagnostics/v4-remote-dumps-list.txt').write_text('\n'.join(rows))
found=[]
for row in rows:
 m=re.search(r'(psp2core-(\d+).*\.psp2dmp)',row)
 if m: found.append((int(m[2]),m[1],row))
for x in sorted(found)[-5:]:print(x[2])
if found:
 _,name,_=max(found)
 p=Path('diagnostics')/name
 with p.open('wb') as out:f.retrbinary('RETR '+name,out.write)
 print('Downloaded',p,p.stat().st_size)
f.quit()
