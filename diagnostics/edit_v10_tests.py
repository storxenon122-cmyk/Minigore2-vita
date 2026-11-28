from pathlib import Path
p=Path('test_input.py');s=p.read_text();s=s.replace("b=s[s.index('static int ev_push('):s.index('void ndk_input_update(void)')]", "b=s[s.index('static int ev_push('):s.index('void ndk_input_update(void)')]\nc=s[s.index('int AInputQueue_getEvent('):s.index('/* ------------------------------------------------ InputEvent accessors */')]\nh=s[s.index('#define STICK_PRESS_DEAD'):s.index('static int ev_push(')]\nu=s[s.index('void ndk_input_update(void)'):s.index('/* ----------------------------------------------------------- init hook */')]")
s=s.replace('#include <assert.h>', '''#include <assert.h>
#include <stddef.h>
typedef void AInputQueue;
typedef void AInputEvent;
#define vita_log(...) ((void)0)
static unsigned diag_input_get,diag_input_finish;
#define SCE_TOUCH_MAX_REPORT 6
#define SCE_TOUCH_PORT_FRONT 0
typedef struct {unsigned char lx,ly,rx,ry;} SceCtrlData;
typedef struct {unsigned reportNum;struct {int id,x,y;} report[6];} SceTouchData;
static SceCtrlData pad_sample={128,128,128,128};
static SceTouchData touch_sample;
static int pad_result=1,touch_result=1;
static int sceCtrlPeekBufferPositive(int port,SceCtrlData *out,int n) {(void)port;(void)n;*out=pad_sample;return pad_result;}
static int sceTouchPeek(int port,SceTouchData *out,int n) {(void)port;(void)n;*out=touch_sample;return touch_result;}
''')
s=s.replace('return 0;}','''/* Reset after the overflow case. Test actual queue consumer and frame gate. */
g_ev_head=g_ev_tail=0;memset(g_ptr,0,sizeof(g_ptr));ndk_input_frame_complete();
ptr_emit(0,0,1,240,400);ptr_emit(0,0,1,300,400);
AInputEvent *event=NULL;
assert(AInputQueue_getEvent(NULL,&event)==0 && ((VitaInputEvent*)event)->action==0);
AInputQueue_finishEvent(NULL,event,1);
assert(!AInputQueue_hasEvents(NULL) && AInputQueue_getEvent(NULL,&event)==-1);
ndk_input_frame_complete();
assert(AInputQueue_getEvent(NULL,&event)==0 && ((VitaInputEvent*)event)->action==2);
AInputQueue_finishEvent(NULL,event,1);ndk_input_frame_complete();
for(int x=304;x<=400;x+=4)ptr_emit(0,0,1,x,400);
ptr_emit(0,0,0,0,0);
assert(AInputQueue_getEvent(NULL,&event)==0 && ((VitaInputEvent*)event)->x[0]==400);
assert(((VitaInputEvent*)event)->action==2);
AInputQueue_finishEvent(NULL,event,1);ndk_input_frame_complete();
assert(AInputQueue_getEvent(NULL,&event)==0 && ((VitaInputEvent*)event)->action==1);
AInputQueue_finishEvent(NULL,event,1);ndk_input_frame_complete();
assert(!AInputQueue_hasEvents(NULL));
/* Queue wrap, UP followed by a new DOWN must survive coalescing. */
g_ev_head=g_ev_tail=EVQ-2;
ptr_emit(2,2,1,100,100);ptr_emit(2,2,1,110,100);
ptr_emit(2,2,1,120,100);ptr_emit(2,2,0,0,0);ptr_emit(2,2,1,200,200);
int expected[]={0,2,1,0};
for(unsigned i=0;i<4;++i) {
 assert(AInputQueue_getEvent(NULL,&event)==0 && ((VitaInputEvent*)event)->action==expected[i]);
 AInputQueue_finishEvent(NULL,event,1);ndk_input_frame_complete();
}
assert(!AInputQueue_hasEvents(NULL));
/* Real producer: idle drift, hysteresis, invalid samples and physical IDs. */
g_ev_head=g_ev_tail=0;memset(g_ptr,0,sizeof(g_ptr));
for(int i=0;i<SCE_TOUCH_MAX_REPORT;++i)touch_ids[i]=-1;
pad_sample.rx=108;ndk_input_update();assert(g_ev_head==0);
pad_sample.rx=190;ndk_input_update();assert(g_ptr[1].active && g_ev_head==2);
pad_sample.rx=155;ndk_input_update();assert(g_ptr[1].active);
pad_sample.rx=149;ndk_input_update();assert(!g_ptr[1].active);
pad_result=0;pad_sample.lx=0;ndk_input_update();assert(!g_ptr[0].active);
touch_sample.reportNum=1;touch_sample.report[0].id=7;
touch_sample.report[0].x=1000;touch_sample.report[0].y=600;
ndk_input_update();assert(g_ptr[2].active && g_ptr[2].x==500 && g_ptr[2].y==300);
touch_result=0;touch_sample.reportNum=0;ndk_input_update();assert(g_ptr[2].active);
touch_result=1;ndk_input_update();assert(!g_ptr[2].active && touch_ids[0]==-1);
return 0;}''')
s=s.replace('prefix+a+b+test','prefix+a+h+b+c+u+test').replace("print('PASS: two-pointer DOWN/MOVE/UP sequences, stable IDs, full-queue rollback')", "print('PASS: frame-preserved DOWN/MOVE/UP, movement coalescing, wrap, stable IDs, overflow rollback, hardware sampling and stick hysteresis')")
p.write_text(s)
p=Path('test_looper.py');s=p.read_text().replace('static unsigned delayed;', 'static int g_input_delivered;\nstatic int input_ready(void){return !g_input_delivered && g_ev_head!=g_ev_tail;}\nstatic unsigned delayed;')
s=s.replace(' exit_requested=1;', ''' g_input_delivered=1;wake_on_delay=0;
 assert(ALooper_pollAll(-1,&fd,&events,&data)==-3 && !delayed);
 assert(ALooper_pollAll(100,&fd,&events,&data)==-3 && !delayed);
 ready=1;assert(ALooper_pollAll(0,&fd,&events,&data)==1);ready=0;
 g_input_delivered=0;assert(ALooper_pollAll(0,&fd,&events,&data)==2);
 exit_requested=1;''')
p.write_text(s)
p=Path('package_sources.py');s=p.read_text().replace('v9-build.log','v10-build.log').replace('minigore2-v9-rng-sources.zip','minigore2-v10-input-sources.zip');p.write_text(s)
p=Path('diagnostics/verify_v10_ftp.py');p.write_text(Path('diagnostics/verify_v9_ftp.py').read_text().replace('v9-deployment','v10-deployment'))
