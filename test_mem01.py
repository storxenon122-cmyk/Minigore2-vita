from pathlib import Path
import tempfile,subprocess
root=Path(__file__).resolve().parent
code=r'''
#include <stdint.h>
#include <stdlib.h>
#include <pthread.h>
#include <assert.h>
#define MEMALIGN_SLACK 4096
#define vita_log(...) ((void)0)
#include "mem01_sample.h"
int main(void){
 void *p=calloc(1,4104);
 for(int i=0;i<64;i++)mem01_add(p,8,4096);
 assert(mem01_live==1 && mem01_bytes==8);
 ((unsigned char*)p)[8]=1;
 mem01_remove(p,1);
 assert(mem01_dirty==1 && mem01_realloc==1 && !mem01_live);
 mem01_free(p); /* removal cannot read old size again */
 p=calloc(1,4352);
 for(int i=0;i<64;i++)mem01_add(p,256,4096);
 mem01_free(p);
 assert(mem01_freed==1 && mem01_dirty==1 && !mem01_live);
 mem01_free(NULL);mem01_report();return 0;
}
'''
with tempfile.TemporaryDirectory(dir=root/'artifacts/codex-mem01-investigation') as d:
 p=Path(d);(p/'t.c').write_text(code)
 subprocess.run(['cc','-Wall','-Werror','-Wno-unused-but-set-variable','-pthread','-fsanitize=address,undefined','-I',str(root),str(p/'t.c'),'-o',str(p/'t')],check=True)
 subprocess.run([str(p/'t')],check=True)
print('MEM01 sampled padding/free/realloc checks passed')
