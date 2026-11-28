from pathlib import Path
import struct,collections
b=Path('data/libminigore2.so').read_bytes();e=struct.unpack_from('<16sHHIIIIIHHHHHH',b);sh=[struct.unpack_from('<10I',b,e[6]+i*e[11]) for i in range(e[12])];ph=[struct.unpack_from('<8I',b,e[5]+i*e[9]) for i in range(e[10])]
counts=collections.Counter();nonzero=[]
for sec in sh:
 if sec[1]!=9:continue
 syms=sh[sec[6]];strings=sh[syms[6]]
 for pos in range(sec[4],sec[4]+sec[5],sec[9]):
  addr,info=struct.unpack_from('<II',b,pos);sym=struct.unpack_from('<IIIBBH',b,syms[4]+(info>>8)*syms[9])
  if sym[5]!=0 or not sym[0]:continue
  name=b[strings[4]+sym[0]:].split(b'\0',1)[0].decode();counts[info&255]+=1
  if (info&255)==2:
   for seg in ph:
    if seg[0]==1 and seg[2]<=addr<seg[2]+seg[4]:
     addend=struct.unpack_from('<I',b,seg[1]+addr-seg[2])[0]
     if addend:nonzero.append((name,hex(addr),hex(addend)))
print('External relocation type counts:',dict(counts));print('Nonzero external ABS32 addends:',nonzero)
