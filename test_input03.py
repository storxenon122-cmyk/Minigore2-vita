from pathlib import Path
import subprocess,tempfile,re
root=Path(__file__).resolve().parent
engine=(root/'input03_engine.h').read_text()
ui=engine[engine.index('static int nav_ui_touch(void) {'):engine.index('static void nav_install')]
button=engine[engine.index('static int nav_button('):engine.index('static unsigned nav_commands')]
test=r'''
#include <assert.h>
#include <stdint.h>
#include <string.h>
#include "input03_policy.h"
#define vita_log(...) ((void)0)
static MenuNav menu_nav;
static int nav_mode=2,nav_settling,nav_action_used,nav_owner=-1;
static int touches[8][7],n_touches,active_count,release_count,active_xy[2],clears;
static void *nav_touches(void){return touches;}
static uintptr_t nav_word(const void *p,unsigned offset){(void)p;return offset==0?(uintptr_t)touches:(uintptr_t)n_touches;}
static void nav_set_active(unsigned id){assert(id==0);++clears;}
static void engine_ui_touch(const int *a,unsigned n,const int *u,unsigned r){
 (void)u;active_count=n;release_count=r;if(n){active_xy[0]=a[0];active_xy[1]=a[1];}
}
static int nav_original_button(unsigned id,int x,int y,int w,int h){(void)id;(void)x;(void)y;(void)w;(void)h;return 0;}
'''+ui+button+r'''
int main(void){
 MenuNav n={0};
 nav_record(&n,10,100,400,50,50);nav_record(&n,20,200,400,50,50);
 nav_record(&n,30,100,300,50,50);nav_finish(&n);
 assert(!nav_sample(&n,0,0,0,1,1,2)); /* arm */
 nav_sample(&n,80,0,0,1,1,2);assert(n.selected==10 && !n.confirm);
 for(int i=0;i<100;++i)nav_sample(&n,80,0,0,1,1,2);
 assert(n.selected==10 && !n.confirm);
 nav_sample(&n,0,0,0,1,1,2);nav_sample(&n,80,0,0,1,1,2);assert(n.selected==20);
 nav_sample(&n,0,0,0,1,1,2);nav_sample(&n,-80,0,0,1,1,2);assert(n.selected==10);
 nav_sample(&n,0,0,0,1,1,2);nav_sample(&n,0,80,0,1,1,2);assert(n.selected==30);
 nav_sample(&n,0,0,1,1,1,2);assert(n.confirm==30);
 nav_sample(&n,0,0,1,1,1,2);assert(!n.confirm);
 assert(nav_sample(&n,0,0,2,1,1,2)==2);
 assert(!nav_sample(&n,0,0,2,1,1,2));
 nav_sample(&n,0,0,0,1,1,2);assert(nav_sample(&n,0,0,2,1,1,2)==2);
 /* Suspend/transition: held START/CROSS cannot trigger on re-entry. */
 nav_sample(&n,0,0,3,0,1,2);assert(!nav_sample(&n,0,0,3,1,1,2));
 nav_sample(&n,0,0,0,1,1,2);assert(nav_sample(&n,0,0,2,1,1,2)==2);
 /* Persistent old physical contact plus new contact: newest DOWN owns menu. */
 n_touches=1;touches[0][0]=94;touches[0][1]=959;touches[0][2]=535;touches[0][6]=0;
 assert(nav_ui_touch());assert(active_count==1 && nav_owner==94);
 touches[0][6]=2;
 for(int i=0;i<6000;i++){nav_ui_touch();assert(nav_owner==94 && active_count==1);}
 n_touches=2;touches[1][0]=95;touches[1][1]=200;touches[1][2]=300;touches[1][6]=0;
 nav_ui_touch();assert(nav_owner==95 && active_xy[0]==200 && clears>=2);
 touches[1][6]=3;nav_ui_touch();assert(nav_owner==-1 && release_count==1);
 n_touches=1;nav_ui_touch();assert(active_count==0); /* old finger cannot steal focus back */
 touches[0][6]=0;nav_ui_touch();assert(nav_owner==94); /* fresh DOWN / ID reuse */
 n_touches=0;nav_ui_touch();assert(nav_owner==-1 && active_count==0);
 nav_settling=1;nav_ui_touch();assert(active_count==0);nav_settling=0;
 nav_mode=1;assert(!nav_ui_touch()); /* gameplay keeps original multitouch */
 nav_mode=2;menu_nav.confirm=7;assert(nav_button(7,100,100,50,50)==1);
 assert(nav_button(7,100,100,50,50)==0); /* only one activation */
 nav_action_used=0;nav_mode=0;menu_nav.confirm=7;assert(!nav_button(7,100,100,50,50));
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(test)
 subprocess.run(['cc','-std=c11','-Wall','-Werror','-fsanitize=address,undefined','-I'+str(root),str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('PASS: geometry navigation, direction/CROSS/START edges, transition rearming, persistent contact/new touch focus, release/ID reuse, gameplay bypass, one confirmation per frame. Native pause integration still requires hardware.')

begin=engine[engine.index('static void __attribute__((pcs("aapcs"))) nav_begin'):engine.index('static void nav_end')].replace('__attribute__((pcs("aapcs"))) ','')
pause=r'''
#include <assert.h>
#include <stdint.h>
#include "input03_policy.h"
#define vita_log(...) ((void)0)
#define SCE_CTRL_CROSS 1
#define SCE_CTRL_START 2
typedef struct {int lx,ly;unsigned buttons;} SceCtrlData;
static SceCtrlData pad={128,128,0};
static MenuNav menu_nav;
static void *nav_context,*nav_root;
static int nav_mode,nav_action_used,nav_settling,nav_owner,live=1,kind=1,subkind,toggles,allowed;
static uintptr_t nav_game_vt=10,nav_pause_vt=20;
static unsigned char game[32],sub[640];
static uint64_t time_us;
static uint64_t sceKernelGetProcessTimeWide(void){return time_us+=16667;}
static int sceCtrlPeekBufferPositive(int port,SceCtrlData *p,int count){(void)port;(void)count;*p=pad;return 1;}
static int nav_context_mode(void **c,void **r){*r=kind?game:NULL;*c=kind==2?sub:*r;return kind;}
static uintptr_t nav_word(const void *p,unsigned offset){
 if(p==game && offset==0)return nav_game_vt;
 if(p==game && offset==4)return subkind?(uintptr_t)sub:0;
 if(p==sub && offset==0)return subkind==1?nav_pause_vt:99;
 return 0;
}
static int nav_alive(void *p){(void)p;return live;}
static void nav_toggle(void *p){assert(p==game);toggles++;}
static void nav_original_begin(float dt){(void)dt;}
static void nav_set_active(unsigned id){assert(!id);}
static void ndk_set_gameplay_input(int v){allowed=v;}
static int ndk_input_menu_ready(void){return 1;}
'''+begin+r'''
static void release(void){pad.buttons=0;nav_begin(0.016f);}
static void press(void){pad.buttons=2;nav_begin(0.016f);}
int main(void){
 release();press();assert(toggles==1 && !allowed);
 for(int i=0;i<20;i++){press();}
 assert(toggles==1);
 kind=2;subkind=1;release();press();assert(toggles==2); /* native pause -> resume */
 release();press();assert(toggles==3); /* new edge */
 subkind=2;release();press();assert(toggles==3); /* options/store */
 subkind=1;live=0;release();press();assert(toggles==3); /* dead/main menu */
 live=1;sub[0x238]=1;release();press();assert(toggles==3); /* restart overlay */
 sub[0x238]=0;kind=0;release();press();assert(toggles==3); /* no focus/loading */
 kind=1;subkind=0;press();assert(toggles==3); /* held across transition */
 release();press();assert(toggles==4);
 time_us+=1000000;press();assert(toggles==4); /* suspend gap */
 release();press();assert(toggles==5);
 /* Touch independently changes pause state: START reads current state. */
 kind=2;subkind=1;release();press();assert(toggles==6);
 kind=1;subkind=0;release();press();assert(toggles==7);
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'pause.c').write_text(pause)
 subprocess.run(['cc','-std=c11','-Wall','-Werror','-Wno-unused-function','-fsanitize=address,undefined','-I'+str(root),str(p/'pause.c'),'-o',str(p/'pause')],check=True)
 subprocess.run([str(p/'pause')],check=True)
print('PASS: actual START adapter with mocked engine states: press edges, hold, live pause, settings/store exclusion, death/restart exclusion, transition and suspend rearm, touch-driven state changes.')
