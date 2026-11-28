from pathlib import Path
p=Path('main.c');s=p.read_text().replace('static SceUID g_log_lock = -1;','static SceUID g_log_lock = -1;\nstatic SceUID g_log_fd = -1;\nextern void bridge_report_progress(void);\nextern void ndk_report_progress(void);\nextern void audio_report_progress(void);')
s=s.replace('    fd = sceIoOpen(LOG_PATH, SCE_O_WRONLY | SCE_O_CREAT | SCE_O_APPEND, 0777);','    if (g_log_fd < 0) g_log_fd = sceIoOpen(LOG_PATH, SCE_O_WRONLY | SCE_O_CREAT | SCE_O_APPEND, 0777);\n    fd = g_log_fd;')
s=s.replace('        if (sceIoWrite(fd, line, (unsigned)n) < 0) {}\n        sceIoClose(fd);','''        int written=0;
        while(written<n) {
            int result=sceIoWrite(fd,line+written,n-written);
            if(result<=0){sceIoClose(fd);g_log_fd=-1;break;}
            written+=result;
        }''')
s=s.replace('v6-audit-assets-audio-clock','v7-tutorial-progress')
s=s.replace('                ticks = 0;', '                bridge_report_progress();\n                ndk_report_progress();\n                audio_report_progress();\n                ticks = 0;')
p.write_text(s)
p=Path('bridge.c');s=p.read_text().replace('#include <time.h>','#include <time.h>\n#include <stdatomic.h>');a=s.index('static EGLBoolean android_eglSwapBuffers');b=s.index('void *android_bridge_lookup',a)
s=s[:a]+'''/* Read-only watchdog snapshots; no lock shared with rendering. */
static _Atomic unsigned progress_stage, progress_draws, progress_swaps, progress_frames;
static _Atomic unsigned progress_last_ms;
static void progress_mark(unsigned stage) {
    progress_stage=stage;
    progress_last_ms=(unsigned)(sceKernelGetProcessTimeWide()/1000);
}
void bridge_report_progress(void) {
    unsigned now=(unsigned)(sceKernelGetProcessTimeWide()/1000);
    vita_log("[PROGRESS] render stage=%u draws=%u swap_enter=%u swap_exit=%u age_ms=%u (0=returned 1=drawArrays 2=drawElements 3=swap 4=finish 5=flush)",
        (unsigned)progress_stage,(unsigned)progress_draws,(unsigned)progress_swaps,(unsigned)progress_frames,now-(unsigned)progress_last_ms);
}
static void android_glDrawArrays(GLenum mode,GLint first,GLsizei count) {
    progress_mark(1);glDrawArrays(mode,first,count);++progress_draws;progress_mark(0);
}
static void android_glDrawElements(GLenum mode,GLsizei count,GLenum type,const void *indices) {
    progress_mark(2);glDrawElements(mode,count,type,indices);++progress_draws;progress_mark(0);
}
static void android_glFinish(void) { progress_mark(4);glFinish();progress_mark(0); }
static void android_glFlush(void) { progress_mark(5);glFlush();progress_mark(0); }
static EGLBoolean android_eglSwapBuffers(EGLDisplay d, EGLSurface s) {
    ++progress_swaps;progress_mark(3);
    EGLBoolean result = eglSwapBuffers(d, s);
    unsigned frames=++progress_frames;progress_mark(0);
    if (frames == 1 || frames == 60 || frames % 600 == 0)
        vita_log("[FRAME] presented=%u result=%u", frames, result);
    return result;
}
'''+s[b:]
s=s.replace('    if (!strcmp(name, "acos"))', '''    if (!strcmp(name, "glDrawArrays")) return (void *)&android_glDrawArrays;
    if (!strcmp(name, "glDrawElements")) return (void *)&android_glDrawElements;
    if (!strcmp(name, "glFinish")) return (void *)&android_glFinish;
    if (!strcmp(name, "glFlush")) return (void *)&android_glFlush;
    if (!strcmp(name, "acos"))''',1);p.write_text(s)
p=Path('ndk_shim.c');s=p.read_text();i=s.index('int ALooper_pollAll(');s=s[:i]+'''_Atomic unsigned diag_polls,diag_input_get,diag_input_finish;
'''+s[i:];s=s.replace('    LooperReg *reg;\n','    LooperReg *reg;\n    ++diag_polls;\n',1)
s=s.replace('    g_cur = &g_ev[g_ev_tail];','    ++diag_input_get;\n    g_cur = &g_ev[g_ev_tail];')
s=s.replace('        g_ev_tail = (g_ev_tail + 1) % EVQ;', '        ++diag_input_finish;\n        g_ev_tail = (g_ev_tail + 1) % EVQ;')
s=s.replace('        sceKernelDelayThread(timeout_ms * 1000);\n        return ALooper_pollAll(0, out_fd, out_events, out_data);', '''        /* Wake promptly on arriving work and avoid signed millisecond overflow. */
        int remaining=timeout_ms;
        while(remaining>0 && !pipe_has_data() && g_ev_head==g_ev_tail && !ndk_exit_requested()) {
            int slice=remaining>2 ? 2 : remaining;
            sceKernelDelayThread((unsigned)slice*1000);remaining-=slice;
        }
        return ALooper_pollAll(0, out_fd, out_events, out_data);''')
s+='''
void ndk_report_progress(void) {
    vita_log("[PROGRESS] looper polls=%u input_get=%u input_finish=%u input_pending=%d allocations=%u",
        (unsigned)diag_polls,(unsigned)diag_input_get,(unsigned)diag_input_finish,
        (g_ev_head-g_ev_tail+EVQ)%EVQ,__atomic_load_n(&g_memalign_logs,__ATOMIC_RELAXED));
}
''';p.write_text(s)
p=Path('opensl_audio.c');s=p.read_text().replace('static int audio_thread(', 'static _Atomic unsigned audio_blocks,audio_completions,audio_phase;\nstatic int audio_thread(',1)
s=s.replace('        LOCK();\n        for (int frame=', '        audio_phase=1;\n        LOCK();\n        audio_phase=2;\n        for (int frame=',1)
s=s.replace('        int result = sceAudioOutOutput','        audio_phase=3;\n        int result = sceAudioOutOutput')
s=s.replace('        for (int i=0;i<ndone;++i) {','        ++audio_blocks;audio_phase=4;\n        for (int i=0;i<ndone;++i) {',1)
s=s.replace('            if (active) done[i].cb((SLBufferQueueItf)&done[i].p->queue,done[i].ctx);','            if (active) { audio_phase=5;done[i].cb((SLBufferQueueItf)&done[i].p->queue,done[i].ctx);++audio_completions;audio_phase=4; }')
s+='''
void audio_report_progress(void) {
    vita_log("[PROGRESS] audio blocks=%u callbacks=%u phase=%u (1=lock 2=mix 3=output 4=dispatch 5=callback)",
        (unsigned)audio_blocks,(unsigned)audio_completions,(unsigned)audio_phase);
}
''';p.write_text(s)
