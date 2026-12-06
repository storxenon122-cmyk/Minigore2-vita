/* Android base AAPCS -> Vita hard-float bridges. */
#include "boot01_policy.h"   /* BOOT-01 phase ids only (the table lives in main.c) */
#include <vitaGL.h>
#include <math.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <stdatomic.h>
#include <psp2/kernel/threadmgr.h>
#include <psp2/kernel/processmgr.h>
#ifndef MINIGORE2_VERBOSE_DIAGNOSTICS
#define MINIGORE2_VERBOSE_DIAGNOSTICS 0
#endif
extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));
/* BOOT-01 startup phase markers (main.c). */
extern void boot01_mark(int id, const char *name);
extern void boot01_mark_at(int id, const char *name, uint64_t now);
extern int boot01_tracking(void);
extern void boot02_work_note(unsigned kind,uint64_t start,uint64_t end,uint64_t bytes);
_Static_assert(sizeof(time_t)==4, "Android difftime arguments are 32-bit");
#define ANDROID_ABI __attribute__((pcs("aapcs")))
static double ANDROID_ABI android_acos(double a) { return acos(a); }
static double ANDROID_ABI android_asin(double a) { return asin(a); }
static double ANDROID_ABI android_atan(double a) { return atan(a); }
static double ANDROID_ABI android_ceil(double a) { return ceil(a); }
static double ANDROID_ABI android_cos(double a) { return cos(a); }
static double ANDROID_ABI android_exp(double a) { return exp(a); }
static double ANDROID_ABI android_floor(double a) { return floor(a); }
static double ANDROID_ABI android_log(double a) { return log(a); }
static double ANDROID_ABI android_rint(double a) { return rint(a); }
static double ANDROID_ABI android_sin(double a) { return sin(a); }
static double ANDROID_ABI android_sqrt(double a) { return sqrt(a); }
static double ANDROID_ABI android_tan(double a) { return tan(a); }
static float ANDROID_ABI android_asinf(float a) { return asinf(a); }
static float ANDROID_ABI android_cosf(float a) { return cosf(a); }
static float ANDROID_ABI android_floorf(float a) { return floorf(a); }
static float ANDROID_ABI android_logf(float a) { return logf(a); }
static float ANDROID_ABI android_rintf(float a) { return rintf(a); }
static float ANDROID_ABI android_sinf(float a) { return sinf(a); }
static float ANDROID_ABI android_sqrtf(float a) { return sqrtf(a); }
static float ANDROID_ABI android_tanf(float a) { return tanf(a); }
static double ANDROID_ABI android_atan2(double a, double b) { return atan2(a, b); }
static double ANDROID_ABI android_fmod(double a, double b) { return fmod(a, b); }
static double ANDROID_ABI android_pow(double a, double b) { return pow(a, b); }
static float ANDROID_ABI android_atan2f(float a, float b) { return atan2f(a, b); }
static float ANDROID_ABI android_fmodf(float a, float b) { return fmodf(a, b); }
static float ANDROID_ABI android_powf(float a, float b) { return powf(a, b); }
static double ANDROID_ABI android_ldexp(double a, int e) { return ldexp(a, e); }
static double ANDROID_ABI android_strtod(const char *s, char **end) { return strtod(s, end); }
static double ANDROID_ABI android_difftime(time_t a, time_t b) { return difftime(a, b); }
static void ANDROID_ABI android_glClearColor(GLfloat r, GLfloat g, GLfloat b, GLfloat a) { glClearColor(r,g,b,a); }
static void ANDROID_ABI android_glClearDepthf(GLfloat d) { glClearDepthf(d); }
static void ANDROID_ABI android_glLineWidth(GLfloat w) { glLineWidth(w); }
static void ANDROID_ABI android_glPolygonOffset(GLfloat f, GLfloat u) { glPolygonOffset(f,u); }
static void ANDROID_ABI android_glUniform1f(GLint l, GLfloat v) { glUniform1f(l,v); }

static void shader_failure(const char *stage, GLuint id) {
    vita_log("[FATAL] %s %u failed; stopping before an invalid GPU program is used", stage, id);
    sceKernelDelayThread(1000000);
    sceKernelExitProcess(1);
}
static void android_glCompileShader(GLuint id) {
    GLint status = GL_FALSE;
    GLchar info[2048] = {0};
    int tracking=boot01_tracking();uint64_t start=tracking?sceKernelGetProcessTimeWide():0;
    glCompileShader(id);
    if(tracking)boot02_work_note(3,start,sceKernelGetProcessTimeWide(),0);
    glGetShaderiv(id, GL_COMPILE_STATUS, &status);
    glGetShaderInfoLog(id, sizeof(info), NULL, info);
    vita_log("[SHADER] compile id=%u status=%d %s", id, status, info);
    if (!status) shader_failure("shader compile", id);
}
static void android_glLinkProgram(GLuint id) {
    GLint status = GL_FALSE;
    GLchar info[2048] = {0};
    int tracking=boot01_tracking();uint64_t start=tracking?sceKernelGetProcessTimeWide():0;
    glLinkProgram(id);
    if(tracking)boot02_work_note(4,start,sceKernelGetProcessTimeWide(),0);
    glGetProgramiv(id, GL_LINK_STATUS, &status);
    glGetProgramInfoLog(id, sizeof(info), NULL, info);
    vita_log("[SHADER] link id=%u status=%d %s", id, status, info);
    if (!status) shader_failure("shader link", id);
}
/* Read-only watchdog snapshots; no lock shared with rendering. */
static _Atomic unsigned progress_stage, progress_draws, progress_swaps, progress_frames;
static _Atomic unsigned progress_last_ms;
static void progress_mark(unsigned stage) {
    progress_stage=stage;
    /* Per-draw clock syscalls are diagnostic overhead, not rendering work.
     * Default watchdog age now measures last swap/finish/flush, not each draw. */
    if (stage >= 3) progress_last_ms=(unsigned)(sceKernelGetProcessTimeWide()/1000);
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
static void android_glTexImage2D(GLenum target,GLint level,GLint internal,GLsizei w,GLsizei h,GLint border,GLenum format,GLenum type,const void *data) {
    int tracking=boot01_tracking();uint64_t start=tracking?sceKernelGetProcessTimeWide():0;
    glTexImage2D(target,level,internal,w,h,border,format,type,data);
    if(tracking)boot02_work_note(2,start,sceKernelGetProcessTimeWide(),0);
}
static void android_glFinish(void) { progress_mark(4);glFinish();progress_mark(0); }
static void android_glFlush(void) { progress_mark(5);glFlush();progress_mark(0); }
/* Render-thread-owned bounded presentation telemetry. Swap completion is not
 * proof of a unique displayed image; outside-swap wall time is not CPU time. */
static unsigned perf_bins[256], perf_count;
static uint64_t perf_last, perf_total, perf_swap, perf_outside;
static unsigned perf_quantile(unsigned rank) {
    unsigned n=0;
    for (unsigned i=0;i<256;++i) { n+=perf_bins[i]; if(n>=rank)return i; }
    return 255;
}
static EGLBoolean android_eglSwapBuffers(EGLDisplay d, EGLSurface s) {
    uint64_t begin=sceKernelGetProcessTimeWide();
    ++progress_swaps;progress_mark(3);
    /* BOOT-01: the first presented frame is the strongest readiness signal this
     * loader layer can observe directly, and it is a different (earlier) instant
     * than the existing "input pumped" proxy. Mark it once, after the clock is
     * already required for the swap measurement, so it costs no extra syscall. */
    EGLBoolean result = eglSwapBuffers(d, s);
    unsigned frames=++progress_frames;progress_mark(0);
    uint64_t end=sceKernelGetProcessTimeWide();
    static int first_success;
    if(result && !first_success){first_success=1;boot01_mark_at(BOOT01_PHASE_FIRST_FRAME,"first_frame",end);}
    if (result && perf_last && end>=perf_last && begin>=perf_last) {
        uint64_t dt=end-perf_last;
        unsigned bucket=(unsigned)(dt/1000); if(bucket>255)bucket=255;
        ++perf_bins[bucket]; ++perf_count;
        perf_total+=dt; perf_swap+=end-begin; perf_outside+=begin-perf_last;
        if(perf_count==300) {
            vita_log("[PERF] completed_swaps=%u elapsed_us=%llu swap_us=%llu outside_swap_wall_us=%llu frame_ms_bucket_p50=%u p95=%u p99=%u (1ms bins;255=overflow; scene unknown)",
                perf_count,(unsigned long long)perf_total,(unsigned long long)perf_swap,
                (unsigned long long)perf_outside,perf_quantile(150),perf_quantile(285),perf_quantile(297));
            memset(perf_bins,0,sizeof(perf_bins)); perf_count=0;
            perf_total=perf_swap=perf_outside=0;
        }
    }
    perf_last=result?end:0;
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    if (frames == 1 || frames == 60 || frames % 600 == 0)
        vita_log("[FRAME] presented=%u result=%u", frames, result);
#else
    (void)frames;
    (void)result;
#endif
    return result;
}
void *android_bridge_lookup(const char *name) {
    if (!strcmp(name, "glDrawArrays")) return (void *)&android_glDrawArrays;
    if (!strcmp(name, "glDrawElements")) return (void *)&android_glDrawElements;
    if (!strcmp(name, "glFinish")) return (void *)&android_glFinish;
    if (!strcmp(name, "glFlush")) return (void *)&android_glFlush;
    if (!strcmp(name, "acos")) return (void *)&android_acos;
    if (!strcmp(name, "asin")) return (void *)&android_asin;
    if (!strcmp(name, "atan")) return (void *)&android_atan;
    if (!strcmp(name, "ceil")) return (void *)&android_ceil;
    if (!strcmp(name, "cos")) return (void *)&android_cos;
    if (!strcmp(name, "exp")) return (void *)&android_exp;
    if (!strcmp(name, "floor")) return (void *)&android_floor;
    if (!strcmp(name, "log")) return (void *)&android_log;
    if (!strcmp(name, "rint")) return (void *)&android_rint;
    if (!strcmp(name, "sin")) return (void *)&android_sin;
    if (!strcmp(name, "sqrt")) return (void *)&android_sqrt;
    if (!strcmp(name, "tan")) return (void *)&android_tan;
    if (!strcmp(name, "asinf")) return (void *)&android_asinf;
    if (!strcmp(name, "cosf")) return (void *)&android_cosf;
    if (!strcmp(name, "floorf")) return (void *)&android_floorf;
    if (!strcmp(name, "logf")) return (void *)&android_logf;
    if (!strcmp(name, "rintf")) return (void *)&android_rintf;
    if (!strcmp(name, "sinf")) return (void *)&android_sinf;
    if (!strcmp(name, "sqrtf")) return (void *)&android_sqrtf;
    if (!strcmp(name, "tanf")) return (void *)&android_tanf;
    if (!strcmp(name, "atan2")) return (void *)&android_atan2;
    if (!strcmp(name, "fmod")) return (void *)&android_fmod;
    if (!strcmp(name, "pow")) return (void *)&android_pow;
    if (!strcmp(name, "atan2f")) return (void *)&android_atan2f;
    if (!strcmp(name, "fmodf")) return (void *)&android_fmodf;
    if (!strcmp(name, "powf")) return (void *)&android_powf;
    if (!strcmp(name, "ldexp")) return (void *)&android_ldexp;
    if (!strcmp(name, "strtod")) return (void *)&android_strtod;
    if (!strcmp(name, "difftime")) return (void *)&android_difftime;
    if (!strcmp(name, "glClearColor")) return (void *)&android_glClearColor;
    if (!strcmp(name, "glClearDepthf")) return (void *)&android_glClearDepthf;
    if (!strcmp(name, "glLineWidth")) return (void *)&android_glLineWidth;
    if (!strcmp(name, "glPolygonOffset")) return (void *)&android_glPolygonOffset;
    if (!strcmp(name, "glUniform1f")) return (void *)&android_glUniform1f;
    if (!strcmp(name, "glTexImage2D")) return (void *)&android_glTexImage2D;
    if (!strcmp(name, "glCompileShader")) return (void *)&android_glCompileShader;
    if (!strcmp(name, "glLinkProgram")) return (void *)&android_glLinkProgram;
    if (!strcmp(name, "eglSwapBuffers")) return (void *)&android_eglSwapBuffers;
    return NULL;
}
