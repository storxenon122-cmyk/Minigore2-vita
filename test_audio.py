#!/usr/bin/env python3
"""Test the actual PCM backend with a deterministic fake Vita audio sink."""
from pathlib import Path
import subprocess,tempfile
root=Path(__file__).resolve().parent
src=(root/'opensl_audio.c').read_text()
src=src.replace('#include <psp2/audioout.h>','').replace('#include <psp2/kernel/threadmgr.h>','')
prefix=r'''
#include <assert.h>
#include <stdint.h>
#include <setjmp.h>
#include <string.h>
typedef int SceUID; typedef unsigned SceSize;
#define SCE_AUDIO_OUT_PORT_TYPE_BGM 1
#define SCE_AUDIO_OUT_MODE_STEREO 1
static jmp_buf end_mix;
static int outputs, completed, delays, fail_output;
static void (*output_hook)(void);
static int16_t captured[3][512];
static int sceKernelLockMutex(int a,int b,void*c){return 0;}
static int sceKernelUnlockMutex(int a,int b){return 0;}
static int sceKernelCreateMutex(const char*a,int b,int c,void*d){return 1;}
static int sceKernelDeleteMutex(int a){return 0;}
static int sceKernelDelayThread(int a){++delays;return 0;}
static int sceKernelGetThreadId(void){return 1;}
static int sceKernelCreateThread(const char*a,int(*b)(SceSize,void*),int c,int d,int e,int f,void*g){return 2;}
static int sceKernelStartThread(int a,int b,void*c){return 0;}
static int sceKernelDeleteThread(int a){return 0;}
static int sceAudioOutOpenPort(int a,int b,int c,int d){return 1;}
static int sceAudioOutReleasePort(int a){return 0;}
static int sceAudioOutOutput(int port,const void *samples){
 memcpy(captured[outputs++],samples,1024);
 if(output_hook)output_hook();
 if(outputs==3)longjmp(end_mix,1);
 return fail_output ? -1 : 0;
}
void vita_log(const char *fmt,...){}
'''
tests=r'''
static void complete(SLBufferQueueItf q,void *ctx){assert(ctx==(void*)123);++completed;}
static SLBufferQueueItf active_queue;
static void clear_during_output(void){assert((*active_queue)->Clear(active_queue)==0);output_hook=NULL;}
static void unregister_during_output(void){assert((*active_queue)->RegisterCallback(active_queue,NULL,NULL)==0);output_hook=NULL;}
int main(void){
 SLObjectItf engine=NULL,player=NULL,mix=NULL;
 assert(slCreateEngine(&engine,0,NULL,0,NULL,NULL)==0);
 assert((*engine)->Realize(engine,0)==0);
 SLEngineItf e=NULL;
 assert((*engine)->GetInterface(engine,SL_IID_ENGINE,&e)==0);
 assert((*e)->CreateOutputMix(e,&mix,0,NULL,NULL)==0);
 assert((*mix)->Realize(mix,0)==0);
 SLDataLocator_OutputMix dest={SL_DATALOCATOR_OUTPUTMIX,mix};
 SLDataSink sink={&dest,NULL};
 SLDataLocator_BufferQueue loc={SL_DATALOCATOR_BUFFERQUEUE,2};
 SLDataFormat_PCM fmt={SL_DATAFORMAT_PCM,1,48000000,16,16,SL_SPEAKER_FRONT_CENTER,SL_BYTEORDER_LITTLEENDIAN};
 SLDataSource src={&loc,&fmt};
 assert((*e)->CreateAudioPlayer(e,&player,&src,&sink,0,NULL,NULL)==0);
 SLuint32 object_status;
 assert((*player)->GetState(player,&object_status)==0 && object_status==SL_OBJECT_STATE_UNREALIZED);
 assert((*player)->Realize(player,1)==SL_RESULT_FEATURE_UNSUPPORTED);
 assert((*player)->Realize(player,0)==0);
 SLPlayItf play;SLVolumeItf volume;SLBufferQueueItf queue;
 assert((*player)->GetInterface(player,SL_IID_PLAY,&play)==0);
 assert((*player)->GetInterface(player,SL_IID_VOLUME,&volume)==0);
 assert((*player)->GetInterface(player,SL_IID_BUFFERQUEUE,&queue)==0);
 assert((*queue)->RegisterCallback(queue,complete,(void*)123)==0);
 int16_t pcm[512];for(int i=0;i<512;++i)pcm[i]=10000;
 assert((*queue)->Enqueue(queue,pcm,sizeof(pcm))==0);
 assert((*play)->SetPlayState(play,SL_PLAYSTATE_PLAYING)==0);
 if(!setjmp(end_mix))audio_thread(0,NULL);
 assert(completed==1);
 for(int i=0;i<512;++i){assert(captured[0][i]==10000);assert(captured[1][i]==10000);assert(captured[2][i]==0);}
 SLBufferQueueState state={99,99};assert((*queue)->GetState(queue,&state)==0);assert(state.count==0 && state.playIndex==1);
 assert((*volume)->SetVolumeLevel(volume,-600)==0);
 assert(OWNER(volume,volume)->gain>0.49f && OWNER(volume,volume)->gain<0.51f);
 for(unsigned i=0;i<loc.numBuffers;++i)assert((*queue)->Enqueue(queue,pcm,sizeof(pcm))==0);
 assert((*queue)->Enqueue(queue,pcm,sizeof(pcm))==SL_RESULT_BUFFER_INSUFFICIENT);
 assert((*queue)->Clear(queue)==0);
 active_queue=queue;
 outputs=0;completed=0;output_hook=clear_during_output;
 assert((*queue)->Enqueue(queue,pcm,512)==0);
 if(!setjmp(end_mix))audio_thread(0,NULL);
 assert(completed==0 && OWNER(queue,queue)->callbacks==0);
 outputs=0;output_hook=unregister_during_output;
 assert((*queue)->Enqueue(queue,pcm,512)==0);
 if(!setjmp(end_mix))audio_thread(0,NULL);
 assert(completed==0 && OWNER(queue,queue)->callbacks==0);
 outputs=0;fail_output=1;delays=0;
 if(!setjmp(end_mix))audio_thread(0,NULL);
 assert(delays==2);
 assert((*volume)->SetStereoPosition(volume,1001)==SL_RESULT_PARAMETER_INVALID);
 assert((*volume)->EnableStereoPosition(volume,1)==0);
 assert((*volume)->SetStereoPosition(volume,-1000)==0);
 assert((*play)->SetMarkerPosition(play,100)==SL_RESULT_FEATURE_UNSUPPORTED);
 SLObjectItf invalid=(SLObjectItf)(uintptr_t)123;
 assert((*e)->CreateAudioPlayer(e,&invalid,&src,&sink,1,NULL,NULL)==SL_RESULT_PARAMETER_INVALID && invalid==NULL);
 (*player)->Destroy(player);
 loc.locatorType=0;
 player=(SLObjectItf)(uintptr_t)123;
 assert((*e)->CreateAudioPlayer(e,&player,&src,&sink,0,NULL,NULL)==SL_RESULT_CONTENT_UNSUPPORTED && player==NULL);
 return 0;
}
'''
# Every slot in every advertised table must have an explicit, typed handler.
import re
header=(root/'third_party/SLES/OpenSLES.h').read_text()
for typ,var in [('SLObjectItf_','object_vt'),('SLEngineItf_','engine_vt'),('SLPlayItf_','play_vt'),('SLVolumeItf_','volume_vt'),('SLBufferQueueItf_','queue_vt'),('SLPlaybackRateItf_','rate_vt')]:
 body=re.search(r'struct '+typ+r' \{(.*?)\n\};',header,re.S)[1]
 for name in re.findall(r'\(\*(\w+)\)',body):
  tests=tests.replace('int main(void){','int main(void){\n assert('+var+'.'+name+'!=NULL);',1)
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'audio_test.c').write_text(prefix+src+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-g','-fsanitize=address,undefined','-I'+str(root),str(p/'audio_test.c'),'-lm','-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
 print('PASS: OpenSL indirection, typed slots, PCM samples, completion callback, volume, queue capacity, clear/callback invalidation, error backoff, lifecycle, all vtable slots, unsupported source')
