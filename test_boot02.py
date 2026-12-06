from pathlib import Path
import subprocess,tempfile
R=Path(__file__).resolve().parent
s=(R/'main.c').read_text();code=s[s.index('static Boot01Phases'):s.index('static int      g_music_gen_last')]
prefix=r'''
#include <stdint.h>
#include <stdio.h>
#include <assert.h>
#include <pthread.h>
#include <stdatomic.h>
#include <string.h>
#include "boot01_policy.h"
static uint64_t g_launch_start_us=100;
static _Atomic uint64_t clock_counter=100;
static uint64_t timing_now_us(void){return atomic_fetch_add(&clock_counter,1);}
static void timing_fmt(uint64_t t,char *s,size_t n){snprintf(s,n,"%llu",(unsigned long long)t);}
void vita_log(const char *fmt,...){(void)fmt;}
'''
tests=r'''
static void *writer(void *unused){(void)unused;
 for(int i=0;i<10000;++i){boot01_mark(3,"x");boot01_asset_note("a.ogg",7,3,1);boot02_work_note(0,1,3,7);}return NULL;}
int main(void){
 Boot02Assets a={0};char path[600];
 for(unsigned i=0;i<140;++i){snprintf(path,sizeof(path),"dir/%u.png",i);boot02_record(&a,path,5,i,1,i+1);}
 assert(a.retained==128 && a.dropped==12 && a.categories[1].calls==140);
 assert(!strcmp(a.top[0].path,"dir/139.png"));
 boot02_record(&a,"dir/0.png",0,1000,0,1);assert(a.retained==128 && a.paths[0].cost.calls==2);
 memset(path,'x',599);path[599]=0;boot02_record(&a,path,0,1,0,1);assert(a.overlong==1);
 assert(a.categories[4].failures==1);
 boot01_init();__atomic_store_n(&g_boot02_enabled,1,__ATOMIC_RELEASE);
 pthread_t threads[4];for(int i=0;i<4;++i)assert(!pthread_create(&threads[i],0,writer,0));
 for(int i=0;i<4;++i)pthread_join(threads[i],0);
 assert(g_boot02_assets.categories[0].calls==40000 && g_boot02_assets.retained==1);
 assert(!strcmp(g_boot02_assets.paths[0].path,"a.ogg"));
 for(int i=0;i<4;++i)assert(!pthread_create(&threads[i],0,writer,0));
 boot01_report();
 for(int i=0;i<4;++i)pthread_join(threads[i],0);
 uint64_t n=g_boot02_assets.categories[0].calls;
 boot01_asset_note("late.ogg",1,1,1);assert(g_boot02_assets.categories[0].calls==n);
 assert(!boot01_tracking() && g_boot01_phases.complete);
 puts("BOOT02 actual production record/freeze pthread tests passed");
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(prefix+code+tests)
 for sanitizer in ['address,undefined','thread']:
  subprocess.run(['cc','-std=gnu11','-Wall','-Wextra','-Werror','-g','-O1','-pthread','-fsanitize='+sanitizer,'-I',str(R),str(p/'test.c'),'-o',str(p/'test')],check=True)
  subprocess.run([str(p/'test')],check=True)
