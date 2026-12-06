from pathlib import Path
import tempfile,subprocess
root=Path(__file__).resolve().parent
s=(root/'ndk_shim.c').read_text();fn=s[s.index('void *shim_memalign('):s.index('/* malloc/calloc/realloc:')]
prefix=r'''
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <errno.h>
#include <pthread.h>
#include <assert.h>
#define vita_log(...) ((void)0)
#define MEMALIGN_MAX 0x02000000
static unsigned g_memalign_logs;
#include "mem01_sample.h"
#include "mem02_policy.h"
static size_t actual;static int fail;
static void *test_alloc(size_t a,size_t n){actual=n;if(fail){errno=ENOMEM;return NULL;}void *p=NULL;assert(!posix_memalign(&p,a,n));memset(p,0xCC,n);return p;}
#define memalign test_alloc
'''
suffix=r'''
int main(void){
 const size_t sizes[]={0,8,56,256,257,4096};
 for(unsigned j=0;j<6;j++)for(unsigned a=16;a<=32;a*=2){
  size_t n=sizes[j]?sizes[j]:1,pad=mem02_slack(a,n);
  void *p=shim_memalign(a,sizes[j]);assert(p && !((uintptr_t)p%(a)) && actual==n+pad);
  for(size_t i=0;i<actual;i++)assert(!((unsigned char*)p)[i]);
  for(unsigned k=0;k<64;k++)mem01_add(p,n,pad);
  ((unsigned char*)p)[n+pad-1]=1;unsigned dirty=mem01_dirty;
  mem01_free(p);assert(mem01_dirty==dirty+1);
 }
 assert(mem02_slack(16,256)==256 && mem02_slack(16,257)==4096);
 assert(!shim_memalign(3,8) && errno==EINVAL);
 assert(!shim_memalign(16,MEMALIGN_MAX+1) && errno==ENOMEM);
 fail=1;assert(!shim_memalign(16,56) && errno==ENOMEM && actual==312);
 mem01_report();assert(!mem01_live && !mem01_slack_bytes);return 0;
}
'''
with tempfile.TemporaryDirectory(dir=root/'artifacts/codex-mem02-evidence') as d:
 p=Path(d);(p/'t.c').write_text(prefix+fn+suffix)
 subprocess.run(['cc','-Wall','-Werror','-Wno-unused-but-set-variable','-pthread','-fsanitize=address,undefined','-I',str(root),str(p/'t.c'),'-o',str(p/'t')],check=True)
 subprocess.run([str(p/'t')],check=True)
print('MEM02 actual allocator alignment/zero/failure/size-boundary/slack checks passed')
