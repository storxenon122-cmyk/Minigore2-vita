from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text().replace('#include <pthread.h>','#include <pthread.h>\n#include <stdatomic.h>\n#include <sys/stat.h>\n#include "third_party/SLES/OpenSLES.h"')
a=s.index('/* ==================================================== OpenSL ES emulation */');b=s.index('/* ================================ native_app_glue msgpipe emulation */',a)
s=s[:a]+s[b:]
a=s.index('/* --------------------------------------------------- SL_IID_* blobs */');b=s.index('/* vitaGL provides egl* and gl* */',a)
s=s[:a]+s[b:]
import re
for short,full in [('engine','ENGINE'),('play','PLAY'),('bufq','BUFFERQUEUE'),('vol','VOLUME'),('seek','SEEK'),('rate','PLAYBACKRATE'),('eff','EFFECTSEND'),('dim','DYNAMICINTERFACEMANAGEMENT'),('mix','OUTPUTMIX')]:
 s=s.replace('s_iid_'+short, '&SL_IID_'+full)
s=s.replace('    sl_init_vt();\n','')
s=s.replace('static int      g_errno;','')
s=s.replace('g_errno = errno; return &g_errno;', 'return &errno;')
s=s.replace('static wint_t shim_putwc(wint_t c, FILE *s) { (void)s; return c; }','static wint_t shim_putwc(wint_t c, FILE *s) { return fputwc(c, s); }')
a=s.index('int    shim_fstat(');b=s.index('ssize_t shim_writev',a)
s=s[:a]+'''/* Android ARM stat64 layout (104 bytes); never clear an arbitrary 256 bytes. */
typedef struct {
    uint64_t dev; uint8_t pad0[4]; uint32_t ino32, mode, nlink, uid, gid;
    uint64_t rdev; uint8_t pad3[4]; int64_t size;
    uint32_t blksize; uint64_t blocks;
    uint32_t atime_sec, atime_nsec, mtime_sec, mtime_nsec, ctime_sec, ctime_nsec;
    uint64_t ino;
} AndroidStat;
_Static_assert(sizeof(AndroidStat)==104, "Android ARM stat layout");
_Static_assert(offsetof(AndroidStat,size)==48, "Android ARM st_size offset");
int shim_fstat(int fd, void *out) {
    struct stat native;
    if (!out) { errno=EFAULT; return -1; }
    if (fstat(fd,&native)<0) return -1;
    AndroidStat st={0};
    st.dev=native.st_dev;st.ino32=native.st_ino;st.ino=native.st_ino;
    st.mode=native.st_mode;st.nlink=native.st_nlink;st.uid=native.st_uid;st.gid=native.st_gid;
    st.rdev=native.st_rdev;st.size=native.st_size;st.blksize=native.st_blksize;st.blocks=native.st_blocks;
    st.atime_sec=native.st_atime;st.mtime_sec=native.st_mtime;st.ctime_sec=native.st_ctime;
    memcpy(out,&st,sizeof(st));return 0;
}

'''+s[b:]
s=s.replace('static int            g_ev_head = 0, g_ev_tail = 0;', 'static _Atomic int    g_ev_head = 0, g_ev_tail = 0;')
s=s.replace('static int          g_touch_down[SCE_TOUCH_MAX_REPORT];','static int touch_ids[SCE_TOUCH_MAX_REPORT];')
s=s.replace('static void ev_push(const VitaInputEvent *e)', 'static int ev_push(const VitaInputEvent *e)').replace('        g_ev_tail = (g_ev_tail + 1) % EVQ;', '        return 0;') # only producer occurrence? consumer has different indentation? CHECK BELOW
s=s.replace('    g_ev_head = next;\n}', '    g_ev_head = next;\n    return 1;\n}')
a=s.index('static void ptr_emit(');b=s.index('void ndk_input_update(void)',a)
s=s[:a]+'''static void ptr_emit(int slot, int id, int down, float x, float y)
{
    (void)id; /* Stable slot number is the Android pointer ID. */
    TouchPtr old=g_ptr[slot];
    if (!down && !old.active) return;
    if (down && old.active && (x-old.x)*(x-old.x)+(y-old.y)*(y-old.y)<4.0f) return;
    g_ptr[slot].active=1;
    if (down) { g_ptr[slot].x=x;g_ptr[slot].y=y; }
    VitaInputEvent e;
    synth_motion(&e,AMOTION_EVENT_ACTION_MOVE,0);
    int changed=0;
    for(int i=0;i<MAX_PTR;++i) if(g_ptr[i].active) {
        int n=e.nptr++;
        e.id[n]=i;e.x[n]=g_ptr[i].x;e.y[n]=g_ptr[i].y;
        if(i==slot)changed=n;
    }
    if(!old.active) e.action=e.nptr==1 ? AMOTION_EVENT_ACTION_DOWN : 5|(changed<<8);
    if(!down) e.action=e.nptr==1 ? AMOTION_EVENT_ACTION_UP : 6|(changed<<8);
    if(!ev_push(&e)) { g_ptr[slot]=old;return; }
    if(!down)g_ptr[slot].active=0;
}

'''+s[b:]
s=s.replace('    int i, any_touch;', '    int i;')
a=s.index('    /* front touch panel, 1920x1088 -> 960x544 */');b=s.index('\n}\n',a)
s=s[:a]+'''    /* Reports above reportNum are unspecified; preserve IDs across reorder. */
    for(i=0;i<SCE_TOUCH_MAX_REPORT && i+2<MAX_PTR;++i) {
        int found=-1;
        for(unsigned j=0;j<g_touch.reportNum;++j)
            if(touch_ids[i]==g_touch.report[j].id)found=(int)j;
        if(found<0) {
            ptr_emit(i+2,i+2,0,0,0);
            if(!g_ptr[i+2].active)touch_ids[i]=-1;
        }
    }
    for(unsigned j=0;j<g_touch.reportNum && j<SCE_TOUCH_MAX_REPORT;++j) {
        int slot=-1;
        for(i=0;i<SCE_TOUCH_MAX_REPORT && i+2<MAX_PTR;++i)
            if(touch_ids[i]==g_touch.report[j].id)slot=i;
        if(slot<0) for(i=0;i<SCE_TOUCH_MAX_REPORT && i+2<MAX_PTR;++i)
            if(touch_ids[i]<0) { slot=i;touch_ids[i]=g_touch.report[j].id;break; }
        if(slot>=0)ptr_emit(slot+2,slot+2,1,g_touch.report[j].x*0.5f,g_touch.report[j].y*0.5f);
    }'''+s[b:]
s=s.replace('    ndk_init_fake_jni();', '    ndk_init_fake_jni();\n    sceCtrlSetSamplingMode(SCE_CTRL_MODE_ANALOG);\n    sceTouchSetSamplingState(SCE_TOUCH_PORT_FRONT,SCE_TOUCH_SAMPLING_STATE_START);\n    for(i=0;i<SCE_TOUCH_MAX_REPORT;++i)touch_ids[i]=-1;')
p.write_text(s)
p=Path('main.c');s=p.read_text().replace('v4-boot-abi-shaders','v5-boot-audio-input');p.write_text(s)
p=Path('CMakeLists.txt');s=p.read_text().replace('bridge.c)','bridge.c opensl_audio.c)').replace('    SceCtrl_stub','    SceAudio_stub\n    SceCtrl_stub');p.write_text(s)
p=Path('preflight.py');s=p.read_text().replace("'bridge.c', 'ftp_upload.py'", "'bridge.c', 'opensl_audio.c', 'ftp_upload.py'").replace("'libshacccg.suprx')", "'libshacccg.suprx', 'third_party/SLES/OpenSLES.h', 'third_party/SLES/OpenSLES_Platform.h')").replace("'ndk_shim.c', 'bridge.c')", "'ndk_shim.c', 'bridge.c', 'opensl_audio.c')").replace("'ndk_shim.c', 'bridge.c'],", "'ndk_shim.c', 'bridge.c', 'opensl_audio.c'],");p.write_text(s)
p=Path('build_all.sh');s=p.read_text();needle='# ------------------------------------------------------------- 5. deploy.sh';s=s.replace(needle,"cat << 'AUDIO_EOF' > opensl_audio.c\n"+Path('opensl_audio.c').read_text()+"AUDIO_EOF\n\n"+needle);p.write_text(s)
