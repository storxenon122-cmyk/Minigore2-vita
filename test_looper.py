from pathlib import Path
import subprocess,tempfile
root=Path(__file__).resolve().parent;s=(root/'ndk_shim.c').read_text();src=s[s.index('int ALooper_pollAll(int timeout_ms,'):s.index('int ALooper_pollOnce(')]
prefix=r'''
#include <assert.h>
#include <stddef.h>
#include <limits.h>
#define IQ_MAX 1
#define LOOPER_ID_MAIN 1
#define ALOOPER_EVENT_INPUT 1
#define ALOOPER_POLL_WAKE -1
#define ALOOPER_POLL_TIMEOUT -3
typedef struct {int fd,ident;void*data;} LooperReg;
static LooperReg reg={99,1,(void*)123};
static struct {int used,ident;void *data;} g_iq[1]={{1,2,(void*)456}};
static int g_ev_head,g_ev_tail,diag_polls,ready,exit_requested,wake_on_delay;
static int g_input_delivered;
static int input_ready(void){return !g_input_delivered && g_ev_head!=g_ev_tail;}
static unsigned delayed;
static int ndk_exit_requested(void){return exit_requested;}
static int pipe_has_data(void){return ready;}
static LooperReg *find_ident(int ident){return &reg;}
static void sceKernelDelayThread(unsigned us){delayed+=us;if(wake_on_delay)ready=1;}
'''
tests=r'''
int main(void){int fd,events;void *data;
 assert(ALooper_pollAll(0,&fd,&events,&data)==-3 && delayed==0 && fd==-1 && !events && !data);
 assert(ALooper_pollAll(7,&fd,&events,&data)==-3 && delayed==7000);
 delayed=0;wake_on_delay=1;
 assert(ALooper_pollAll(INT_MAX,&fd,&events,&data)==1 && delayed==2000 && fd==99 && data==(void*)123);
 ready=0;g_ev_head=1;delayed=0;
 assert(ALooper_pollAll(100,&fd,&events,&data)==2 && !delayed && data==(void*)456);
 g_input_delivered=1;wake_on_delay=0;
 assert(ALooper_pollAll(-1,&fd,&events,&data)==-3 && !delayed);
 assert(ALooper_pollAll(100,&fd,&events,&data)==-3 && !delayed);
 ready=1;assert(ALooper_pollAll(0,&fd,&events,&data)==1);ready=0;
 g_input_delivered=0;assert(ALooper_pollAll(0,&fd,&events,&data)==2);
 exit_requested=1;assert(ALooper_pollAll(-1,NULL,NULL,NULL)==-1);
 return 0;}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'t.c').write_text(prefix+src+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-fsanitize=address,undefined',str(p/'t.c'),'-o',str(p/'t')],check=True)
 subprocess.run([str(p/'t')],check=True)
print('PASS: nonblocking poll, bounded timeout, early wake, INT_MAX timeout, input readiness and exit')
