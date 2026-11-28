from pathlib import Path
p=Path('diagnostics/v6-live-20261127-194508');s=(p/'log.txt').read_text();i=s.rfind('[BOOT] Build Tag: v6-');i=s.rfind('\n',0,i)+1;s=s[i:];(p/'v6-only.log').write_text(s)
print('Latest run only:')
print('Shader compiles:',s.count('[SHADER] compile'),'program links:',s.count('[SHADER] link'),'successful asset opens:',s.count('[ASSET] OK:'))
print('Fatal lines:',[l for l in s.splitlines() if '[FATAL]' in l])
print('Last lines:\n'+'\n'.join(s.splitlines()[-6:]))
