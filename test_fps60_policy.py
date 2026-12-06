from pathlib import Path
import subprocess,tempfile,os,struct,hashlib
r=Path(__file__).resolve().parent
engine=(r/'data/libminigore2.so').read_bytes()
assert hashlib.sha256(engine).hexdigest()=='925ae1351a5b4da4fcf0271323a864b100f23c1542460f5c8ff37b073248bf91'
h=14695981039346656037
for v in engine:h=((h^v)*1099511628211)&((1<<64)-1)
assert h==0xc4ad02cb7305819b
code=r'''
#include <assert.h>
#include <math.h>
#include "fps60_policy.h"
int main(void) {
 unsigned char b[]={0x48,0xf6,0x89,0x00,0xc3,0xf6,0x08,0x50,0x70,0x47};
 assert(fps60_expected(b));assert(!fps60_expected(NULL));
 for(unsigned i=0;i<10;i++){b[i]^=1;assert(!fps60_expected(b));b[i]^=1;}
 float elapsed=0;for(int i=0;i<60;i++)elapsed+=fps60_step();
 assert(fabsf(elapsed-1.0f)<0.000001f);
 uint64_t initial=UINT64_C(14695981039346656037);
 assert(fps60_hash(initial,(const unsigned char *)"hello",5)==UINT64_C(0xa430d84680aabd0b));
 assert(fps60_hash(initial,b,5)!=fps60_hash(initial,b,10));
 return 0;
}
'''
with tempfile.TemporaryDirectory(dir=r/'artifacts/codex-perf02-timing-evidence') as d:
 p=Path(d);(p/'test.c').write_text(code)
 subprocess.run(['cc','-Wall','-Wextra','-Werror','-fsanitize=address,undefined','-I'+str(r),str(p/'test.c'),'-lm','-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('PASS: expected engine identity, opcode rejection, incremental FNV and one-second timestep conservation (not full physics proof)')
