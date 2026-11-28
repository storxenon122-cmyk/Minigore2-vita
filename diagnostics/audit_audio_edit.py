from pathlib import Path
import re
p=Path('opensl_audio.c');s=p.read_text().replace('#include <math.h>','#include <math.h>\n#include <stdatomic.h>')
s=s.replace('int used, callbacks, executing;', 'int used, callbacks, executing;\n    SLuint32 generation, realized, capacity;')
s=s.replace('SLboolean mute;', 'SLboolean mute, stereo_enabled;\n    SLpermille stereo_position;')
s=s.replace('double cursor;', 'double cursor, position;')
s=s.replace('static SceUID audio_tid = -1;', 'static SceUID audio_tid = -1;\nstatic atomic_flag init_gate = ATOMIC_FLAG_INIT;\nstatic SLuint32 engine_realized, mix_realized;')
s=s.replace('void *ctx; } done', 'void *ctx; SLuint32 generation; } done')
s=s.replace('if (!p->mute) { left+=l*p->gain; right+=r*p->gain; }','''if (!p->mute) {
                    float pan = p->stereo_enabled ? p->stereo_position/1000.0f : 0;
                    left += l*p->gain*(pan>0 ? 1-pan : 1);
                    right += r*p->gain*(pan<0 ? 1+pan : 1);
                }
                p->position += (double)p->hz*p->speed/48000000.0;''')
s=s.replace('done[ndone++].ctx=p->context; ++p->callbacks;', 'done[ndone].ctx=p->context; done[ndone++].generation=p->generation; ++p->callbacks;')
s=s.replace('        sceAudioOutOutput(audio_port,output);','''        int result = sceAudioOutOutput(audio_port,output);
        if (result < 0) {
            static unsigned failures;
            if (++failures == 1 || failures % 256 == 0)
                vita_log("[AUDIO] output failed: 0x%X", result);
            sceKernelDelayThread(10000);
        }''')
s=s.replace('int active=done[i].p->used;', 'int active=done[i].p->used && done[i].generation==done[i].p->generation;')
s=s.replace('static SLresult realize(SLObjectItf self, SLboolean async) { return SL_RESULT_SUCCESS; }','''static SLresult realize(SLObjectItf self, SLboolean async) {
    if (async) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK();
    if (self==&engine_object) engine_realized=1;
    else if (self==&mix_object) mix_realized=1;
    else OWNER(self,object)->realized=1;
    UNLOCK(); return SL_RESULT_SUCCESS;
}''')
s=s.replace('    *out=SL_OBJECT_STATE_REALIZED; return SL_RESULT_SUCCESS;', '''    LOCK();
    unsigned realized = self==&engine_object ? engine_realized : self==&mix_object ? mix_realized : OWNER(self,object)->realized;
    *out=realized ? SL_OBJECT_STATE_REALIZED : SL_OBJECT_STATE_UNREALIZED;
    UNLOCK(); return SL_RESULT_SUCCESS;''')
s=s.replace('p->used=0; p->count=0; p->callback=NULL;', 'p->used=0; p->count=0; p->callback=NULL; ++p->generation;')
s=s.replace('    *(void **)out=NULL;\n    if (self==', '''    *(void **)out=NULL;
    SLuint32 state;
    object_state(self,&state);
    if (state!=SL_OBJECT_STATE_REALIZED) return SL_RESULT_PRECONDITIONS_VIOLATED;
    if (self==''')
s=s.replace('if (p->count==NQUEUE)', 'if (p->count==p->capacity)')
s=s.replace('p->count=0;p->head=0;p->cursor=0;p->played=0;', '++p->generation;p->count=0;p->head=0;p->cursor=0;p->played=0;\n    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}')
s=s.replace('Player *p=OWNER(self,queue);p->callback=cb;p->context=ctx;', 'Player *p=OWNER(self,queue);++p->generation;p->callback=cb;p->context=ctx;\n    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}')
s=s.replace('static SLresult rate_constraints(SLPlaybackRateItf self, SLuint32 v) { return 0; }','static SLresult rate_constraints(SLPlaybackRateItf self, SLuint32 v) { return v & ~SL_RATEPROP_NOPITCHCORAUDIO ? SL_RESULT_FEATURE_UNSUPPORTED : SL_RESULT_SUCCESS; }')
s=s.replace('return rate_properties(self,v); }','return rate<250 || rate>4000 ? SL_RESULT_PARAMETER_INVALID : rate_properties(self,v); }')
a=s.index('static SLresult create_mix(');b=s.index('static SLresult create_player(',a)
s=s[:a]+'''static SLresult create_mix(SLEngineItf self, SLObjectItf *out, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if (n && (!ids || !req)) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<n;++i) if (req[i]) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK(); mix_realized=0; *out=&mix_object; UNLOCK(); return 0;
}
'''+s[b:]
s=s.replace('if (!src || !src->pFormat || !src->pLocator)', 'if ((n && (!ids || !req)) || !sink || !sink->pLocator || !src || !src->pFormat || !src->pLocator)')
s=s.replace('    SLDataFormat_PCM *fmt=src->pFormat;', '''    SLDataLocator_OutputMix *dest=sink->pLocator;
    if (dest->locatorType!=SL_DATALOCATOR_OUTPUTMIX || dest->outputMix!=&mix_object || !mix_realized)
        return SL_RESULT_PARAMETER_INVALID;
    SLDataFormat_PCM *fmt=src->pFormat;''')
s=s.replace('    for (SLuint32 i=0;i<n;++i) if (req && req[i]', '''    SLuint32 capacity=((SLDataLocator_BufferQueue *)src->pLocator)->numBuffers;
    if (!capacity || capacity>NQUEUE) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<n;++i) if (req[i]''')
s=s.replace('p->state=SL_PLAYSTATE_STOPPED;', 'p->capacity=capacity;p->state=SL_PLAYSTATE_STOPPED;')
# Fully typed implementations for useful remaining volume/play slots.
a=s.index('static const struct SLObjectItf_ object_vt={')
s=s[:a]+'''static SLresult position(SLPlayItf self, SLmillisecond *out) {
    if(!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); Player *p=OWNER(self,play); *out=(SLmillisecond)(p->position*1000/p->hz); UNLOCK(); return 0;
}
static SLresult stereo_enable(SLVolumeItf self, SLboolean v) { LOCK();OWNER(self,volume)->stereo_enabled=!!v;UNLOCK();return 0; }
static SLresult stereo_enabled(SLVolumeItf self, SLboolean *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_enabled;UNLOCK();return 0; }
static SLresult stereo_set(SLVolumeItf self, SLpermille v) { if(v< -1000 || v>1000)return SL_RESULT_PARAMETER_INVALID;LOCK();OWNER(self,volume)->stereo_position=v;UNLOCK();return 0; }
static SLresult stereo_get(SLVolumeItf self, SLpermille *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_position;UNLOCK();return 0; }
'''+s[a:]
s=s.replace('.GetDuration=duration}', '.GetDuration=duration,.GetPosition=position}')
s=s.replace('.GetMute=get_mute}', '.GetMute=get_mute,.EnableStereoPosition=stereo_enable,.IsEnabledStereoPosition=stereo_enabled,.SetStereoPosition=stereo_set,.GetStereoPosition=stereo_get}')
# Generate concrete typed unsupported handlers from the checked-in official header.
h=Path('third_party/SLES/OpenSLES.h').read_text();defs=[]
for typ,var in [('SLObjectItf_','object_vt'),('SLEngineItf_','engine_vt'),('SLPlayItf_','play_vt'),('SLVolumeItf_','volume_vt')]:
 body=re.search(r'struct '+typ+r' \{(.*?)\n\};',h,re.S)[1]
 pat=r'(static const struct '+typ+' '+var+r'=\{)([^}]*)(\};)'
 init=re.search(pat,s);fields=init[2]
 for ret,name,args in re.findall(r'(SLresult|void)\s+\(\*(\w+)\)\s*\((.*?)\);',body,re.S):
  if re.search(r'\.'+name+r'\s*=',fields):continue
  fname='unsupported_'+var+'_'+name
  args=' '.join(args.split())
  defs.append('static '+ret+' '+fname+'('+args+') { '+('return SL_RESULT_FEATURE_UNSUPPORTED;' if ret=='SLresult' else '(void)self;')+' }')
  fields+=',.'+name+'='+fname
 s=s[:init.start()]+init[1]+fields+init[3]+s[init.end():]
a=s.index('static const struct SLObjectItf_ object_vt={');s=s[:a]+'/* Optional operations fail explicitly; no callable interface slot is NULL. */\n'+'\n'.join(defs)+'\n'+s[a:]
s=s.replace('SLresult slCreateEngine(', 'static SLresult create_engine(')
s=s.replace('    *out=NULL;\n    if (lock_id<0)', '''    *out=NULL;
    if ((nopts && !opts) || (nids && (!ids || !req))) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<nids;++i) if (req[i] && ids[i]!=SL_IID_ENGINE) return SL_RESULT_FEATURE_UNSUPPORTED;
    if (lock_id<0)''')
s+='''
SLresult slCreateEngine(SLObjectItf *out, SLuint32 nopts, const SLEngineOption *opts, SLuint32 nids, const SLInterfaceID *ids, const SLboolean *req) {
    while(atomic_flag_test_and_set_explicit(&init_gate,memory_order_acquire)) sceKernelDelayThread(1000);
    SLresult result=create_engine(out,nopts,opts,nids,ids,req);
    atomic_flag_clear_explicit(&init_gate,memory_order_release);
    return result;
}
'''
p.write_text(s)
