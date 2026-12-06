"""Exercise trace bounds and destruction-safe pre-callback labels under sanitizers."""
from pathlib import Path
import os, subprocess, tempfile
root=Path(__file__).resolve().parent
source=r'''
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <assert.h>
typedef int so_module;
static void **nav_env;
static uintptr_t nav_game_vt;
static unsigned lines;
#define vita_log(...) (++lines)
static uintptr_t so_symbol(so_module *m,const char *s){(void)m;(void)s;return 0;}
static uintptr_t nav_word(const void *p,unsigned o){uintptr_t v;memcpy(&v,(const char*)p+o,sizeof v);return v;}
#include "trans01_trace.h"
int main(void){
 trans_install(NULL);
 uintptr_t *object=malloc(sizeof *object);*object=42;
 uintptr_t before[3]={(uintptr_t)object,0,0};
 const char *names[3]={trans_name(before[0]),"none","none"};
 free(object);
 for(unsigned i=1;i<1000;i++)trans_observe(i*100000,i*100000+20000,before,names);
 assert(lines==258); /* install + 256 events + limit message */
 return 0;
}
'''
with tempfile.TemporaryDirectory(dir=os.environ.get('TMPDIR',root)) as d:
 p=Path(d);(p/'test.c').write_text(source)
 subprocess.run(['cc','-Wall','-Werror','-Wno-unused-parameter','-fsanitize=address,undefined','-I',str(root),str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('TRANS01 bounds and destroyed-state label regression passed')
