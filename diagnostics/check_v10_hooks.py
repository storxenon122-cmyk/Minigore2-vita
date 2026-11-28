from pathlib import Path
import re
from io import BytesIO
from elftools.elf.elffile import ELFFile
s=Path('main.c').read_text()
with BytesIO(Path('data/libminigore2.so').read_bytes()) as f:
 e=ELFFile(f);syms=e.get_section_by_name('.dynsym');rel=e.get_section_by_name('.rel.plt')
 names=re.findall(r'bind_engine_plt\(m,\s*"([^"]+)"',s)
 assert len(names)==4
 for name in names:
  symbols=syms.get_symbol_by_name(name);assert symbols and symbols[0]['st_shndx']!='SHN_UNDEF'
  slots=[r['r_offset'] for r in rel.iter_relocations() if r['r_info_type']==22 and syms.get_symbol(r['r_info_sym']).name==name]
  assert len(slots)==1,(name,slots)
  print('PASS: defined engine function and unique PLT relocation:',name)
 assert syms.get_symbol_by_name('_ZN2xt6Screen21g_nativeToBufferRatioE')[0]['st_size']==8
print('PASS: input scale symbol is an 8-byte pair')
