from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text().replace('        int policy;\n', '        pthread_attr_t borrowed = *attr;\n        int policy;\n').replace('pthread_attr_getschedpolicy(attr,','pthread_attr_getschedpolicy(&borrowed,').replace('pthread_attr_getinheritsched(attr,','pthread_attr_getinheritsched(&borrowed,');s=s.replace(' * The 0xC4C0FFEE magic is what PTE\'s pte_is_attr() checks, so we only touch\n * an attr we know PTE allocated.',' * Inspect attributes using the public PTE API; never depend on private offsets.');p.write_text(s)
p=Path('test_audio.py');s=p.read_text();s=s.replace('static int outputs, completed;','static int outputs, completed, delays, fail_output;\nstatic void (*output_hook)(void);').replace('static int sceKernelDelayThread(int a){return 0;}','static int sceKernelDelayThread(int a){++delays;return 0;}').replace(' memcpy(captured[outputs++],samples,1024);',' memcpy(captured[outputs++],samples,1024);\n if(output_hook)output_hook();').replace(' if(outputs==3)longjmp(end_mix,1);\n return 0;',' if(outputs==3)longjmp(end_mix,1);\n return fail_output ? -1 : 0;')
s=s.replace('int main(void){', '''static SLBufferQueueItf active_queue;
static void clear_during_output(void){assert((*active_queue)->Clear(active_queue)==0);output_hook=NULL;}
static void unregister_during_output(void){assert((*active_queue)->RegisterCallback(active_queue,NULL,NULL)==0);output_hook=NULL;}
int main(void){''')
s=s.replace(' SLDataLocator_BufferQueue loc=', ''' assert((*mix)->Realize(mix,0)==0);
 SLDataLocator_OutputMix dest={SL_DATALOCATOR_OUTPUTMIX,mix};
 SLDataSink sink={&dest,NULL};
 SLDataLocator_BufferQueue loc=''')
s=s.replace('&src,NULL,0,NULL,NULL','&src,&sink,0,NULL,NULL')
s=s.replace(' SLPlayItf play;', ''' SLuint32 object_status;
 assert((*player)->GetState(player,&object_status)==0 && object_status==SL_OBJECT_STATE_UNREALIZED);
 assert((*player)->Realize(player,1)==SL_RESULT_FEATURE_UNSUPPORTED);
 assert((*player)->Realize(player,0)==0);
 SLPlayItf play;''')
s=s.replace('for(int i=0;i<NQUEUE;++i)', 'for(unsigned i=0;i<loc.numBuffers;++i)')
s=s.replace(' (*player)->Destroy(player);', ''' active_queue=queue;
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
 (*player)->Destroy(player);''')
s=s.replace("with tempfile.TemporaryDirectory() as d:",'''# Every slot in every advertised table must have an explicit, typed handler.
import re
header=(root/'third_party/SLES/OpenSLES.h').read_text()
for typ,var in [('SLObjectItf_','object_vt'),('SLEngineItf_','engine_vt'),('SLPlayItf_','play_vt'),('SLVolumeItf_','volume_vt'),('SLBufferQueueItf_','queue_vt'),('SLPlaybackRateItf_','rate_vt')]:
 body=re.search(r'struct '+typ+r' \\{(.*?)\\n\\};',header,re.S)[1]
 for name in re.findall(r'\\(\\*(\\w+)\\)',body):
  tests=tests.replace('int main(void){','int main(void){\\n assert('+var+'.'+name+'!=NULL);',1)
with tempfile.TemporaryDirectory() as d:''')
s=s.replace('clear, unsupported source','clear/callback invalidation, error backoff, lifecycle, all vtable slots, unsupported source');p.write_text(s)
