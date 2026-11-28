from pathlib import Path
import subprocess,tempfile
s=Path('ndk_shim.c').read_text();s=s[s.index('static uint64_t g_rng'):s.index('static void *shim_memmem')]
c='#include <stdint.h>\n#include <stdlib.h>\n#include <stdatomic.h>\n#include <assert.h>\n'+s+r'''
int main(void){
 int32_t seeds[]={0,1,-1,12345,INT32_MIN,INT32_MAX};
 for(unsigned j=0;j<sizeof(seeds)/sizeof(seeds[0]);++j){
  srand48(seeds[j]);shim_srand48(seeds[j]);
  long maximum=0;
  for(int i=0;i<10000;++i){long value=shim_lrand48();assert(value==lrand48());assert(value>=0 && value<=INT32_MAX);if(value>maximum)maximum=value;}
  assert(maximum>0x70000000);
 }
 /* Engine PASource rejection loop: x=2*r/2^31-1, accept 0<x*x+y*y<=1. */
 double old_max=2.0*0xffffff/2147483648.0-1.0;
 assert(2.0*old_max*old_max>1.0);
 shim_srand48(123);
 for(int sample=0;sample<10000;++sample){
  int tries=0;double radius;
  do {double x=2.0*shim_lrand48()/2147483648.0-1.0;double y=2.0*shim_lrand48()/2147483648.0-1.0;
   radius=x*x+y*y;assert(++tries<1000);
  } while(radius>1.0 || radius==0.0);
 }
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(c)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-fsanitize=address,undefined',str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('PASS: 60000 exact libc lrand48 comparisons, negative seeds, full 31-bit range')
