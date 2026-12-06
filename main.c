#include <math.h>
/* main.c - Minigore 2: Zombies (PS Vita) loader / logger */
#include <stdio.h>
#include <stdarg.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <errno.h>
#include <malloc.h>

#include <psp2/kernel/clib.h>
#include <psp2/kernel/sysmem.h>
#include <psp2/kernel/threadmgr.h>
#include <psp2/kernel/processmgr.h>
#include <psp2/kernel/modulemgr.h>
#include <psp2/io/fcntl.h>
#include <psp2/io/stat.h>
#include <psp2/ctrl.h>
#include <psp2/touch.h>
#include <psp2/sysmodule.h>

#include <elf.h>
#include <so_util.h>
#include <vitaGL.h>

#include "timing_tool.h"   /* Stage 5: pure, host-testable timing helpers */
#include "boot01_policy.h" /* BOOT-01: pure, host-testable startup phases */
#include "gl01_compat.h"   /* GL-01: pure, host-testable capability filter */

/* ------------------------------------------------------------- timing ---- */
/* Monotonic microsecond clock (process time), used ONLY for [TIMING] lines.
 * sceKernelGetProcessTimeWide() returns elapsed process time in microseconds
 * and is monotonic; wall-clock time() is never used for these measurements. */
static uint64_t timing_now_us(void)
{
    return (uint64_t)sceKernelGetProcessTimeWide();
}
static uint64_t g_launch_start_us;   /* process-entry baseline */
static int      g_session_id;        /* bumped once per cold launch in this proc */

/* -------------------------------------------------- BOOT-01 instrumentation
 * One bounded table of startup phases plus a bounded table of asset opens.
 * Both are clock-injected (sceKernelGetProcessTimeWide()) and allocation-free;
 * the pure logic and its host tests live in boot01_policy.h / test_boot01.py.
 * Nothing here is emitted per file operation: the address of every phase is
 * written as it completes, and the asset table is summarised exactly once, on
 * the first frame of the main loop. */
static Boot01Phases g_boot01_phases;
#include "boot02_assets.h"
#include <pthread.h>
static Boot02Assets g_boot02_assets;
static pthread_mutex_t g_boot02_lock = PTHREAD_MUTEX_INITIALIZER;
static int g_boot02_enabled;
static Boot02Cost g_boot02_work[5];
int boot01_tracking(void);
void boot02_work_note(unsigned kind,uint64_t start,uint64_t end,uint64_t bytes) {
    if(kind>=5 || !boot01_tracking())return;
    pthread_mutex_lock(&g_boot02_lock);
    if(boot01_tracking())boot02_cost(&g_boot02_work[kind],bytes,end>=start?end-start:0,1);
    pthread_mutex_unlock(&g_boot02_lock);
}
static uint64_t      g_boot01_prev_us;   /* previous phase's elapsed, for deltas */

/* defined further down, but the phase logger above needs it */
void vita_log(const char *fmt, ...) __attribute__((format(printf, 1, 2)));

/* BOOT-01 §10/§13: the only startup wait the loader imposes between
 * ANativeActivity_onCreate() returning and the lifecycle dispatch. The glue
 * has already registered its pipe fd and queued commands survive in the pipe,
 * so this is a pure scheduling courtesy, not a synchronisation point. It is
 * small and named so its cost is measurable rather than assumed. */
#define BOOT01_HANDOFF_DELAY_US 0 /* onCreate waits for android_app.running under its mutex */

/* monotonic process clock, exported so ndk_shim.c can time asset opens */
uint64_t boot01_clock_us(void) { return timing_now_us(); }

/* tracking on/off: the clock is only read while this is true, so the steady
 * state costs nothing but a compare. */
int boot01_tracking(void) { return __atomic_load_n(&g_boot02_enabled,__ATOMIC_ACQUIRE); }

void boot01_init(void)
{
    boot01_phases_init(&g_boot01_phases, g_launch_start_us);
    memset(&g_boot02_assets,0,sizeof(g_boot02_assets));
    g_boot01_prev_us = 0;
}

/* Record a phase and emit its elapsed + delta. Idempotent: the first call for
 * each id wins, so a duplicate marker can never distort the breakdown. */
void boot01_mark_at(int id, const char *name, uint64_t now)
{
    pthread_mutex_lock(&g_boot02_lock);
    if (!boot01_phase_mark(&g_boot01_phases, id, now)) {
        pthread_mutex_unlock(&g_boot02_lock); return;
    }
    char tot[32], del[32];
    uint64_t e = boot01_phase_elapsed(&g_boot01_phases, id);
    timing_fmt(e, tot, sizeof(tot));
    timing_fmt(e > g_boot01_prev_us ? e - g_boot01_prev_us : 0, del, sizeof(del));
    g_boot01_prev_us = e;
    pthread_mutex_unlock(&g_boot02_lock);
    vita_log("[BOOT01] phase=%-18s elapsed=%s (+%s)", name, tot, del);
}
void boot01_mark(int id, const char *name) { boot01_mark_at(id,name,timing_now_us()); }

/* Record one asset open seen by the shim. Cost (not just size) is what
 * matters: elapsed_us covers open + read on the real Vita filesystem. */
void boot01_asset_note(const char *path, uint64_t bytes, uint64_t elapsed_us, int ok)
{
    if (!boot01_tracking() || !path) return;
    uint64_t now=timing_now_us();
    boot01_mark_at(BOOT01_PHASE_FIRST_ASSET,"first_asset_open",now);
    pthread_mutex_lock(&g_boot02_lock);
    if(boot01_tracking())boot02_record(&g_boot02_assets,path,bytes,elapsed_us,ok,now);
    pthread_mutex_unlock(&g_boot02_lock);
}

/* One-shot report at the end of the startup window. */
void boot01_report(void)
{
    pthread_mutex_lock(&g_boot02_lock);
    __atomic_store_n(&g_boot02_enabled,0,__ATOMIC_RELEASE);
    boot01_phases_freeze(&g_boot01_phases);
    pthread_mutex_unlock(&g_boot02_lock);
    static const char *cats[]={"audio","image","config","save_probe","other"};
    static const char *work[]={"engine_ov_read","engine_stbi_memory","gl_texture_upload","shader_compile","shader_link"};
    for(unsigned i=0;i<5;++i){const Boot02Cost *c=&g_boot02_work[i];
        vita_log("[BOOT02] work=%s calls=%llu inclusive_us=%llu max_us=%llu bytes=%llu",
            work[i],(unsigned long long)c->calls,(unsigned long long)c->us,
            (unsigned long long)c->max_us,(unsigned long long)c->bytes);
    }
    for(unsigned i=0;i<BOOT02_CATEGORIES;++i){
        const Boot02Cost *c=&g_boot02_assets.categories[i];
        vita_log("[BOOT02] asset_category=%s calls=%llu failures=%llu declared_bytes=%llu open_us=%llu max_us=%llu",
            cats[i],(unsigned long long)c->calls,(unsigned long long)c->failures,
            (unsigned long long)c->bytes,(unsigned long long)c->us,(unsigned long long)c->max_us);
    }
    vita_log("[BOOT02] retained_paths=%u dropped_detail_calls=%llu overlong=%llu max_completion_spacing_us=%llu",
        g_boot02_assets.retained,(unsigned long long)g_boot02_assets.dropped,
        (unsigned long long)g_boot02_assets.overlong,(unsigned long long)g_boot02_assets.end_gap);
    for(unsigned i=0;i<5;++i){const Boot02Path *p=&g_boot02_assets.top[i];
        if(p->cost.calls)vita_log("[BOOT02] slow_open rank=%u path=%s us=%llu failed=%llu",i,p->path,
            (unsigned long long)p->cost.us,(unsigned long long)p->cost.failures);
    }
    /* total to the strongest readiness marker available in this build */
    {
        char tot[32];
        timing_fmt(boot01_phase_elapsed(&g_boot01_phases, BOOT01_PHASE_ENGINE_READY),
                   tot, sizeof(tot));
        vita_log("[BOOT01] startup total=%s (see [TIMING] startup_proxy for the "
                 "interactive-loop proxy)", tot);
    }
}
static int      g_music_gen_last = 0; static int g_music_gen_have = 0;
extern int audio_stream_music_generation(void);

#define LOG_PATH   "ux0:data/minigore2/log.txt"
#define SO_PATH    "ux0:data/minigore2/libminigore2.so"
#define DATA_DIR   "ux0:data/minigore2"
#define ASSET_ROOT DATA_DIR "/assets"
#define SCR_W      960
#define SCR_H      544
#define SO_LOAD_ADDR 0x91800000   /* change if so_file_load() returns < 0 */
#ifndef MINIGORE2_BUILD_TAG
#define MINIGORE2_BUILD_TAG "fd32-luna-maint01"
#endif
#ifndef MINIGORE2_VERBOSE_DIAGNOSTICS
#define MINIGORE2_VERBOSE_DIAGNOSTICS 0
#endif
#ifndef MINIGORE2_MSAA_2X
#define MINIGORE2_MSAA_2X 1
#endif

static so_module g_mod;
extern void *android_bridge_lookup(const char *name);

/* ------------------------------------------------------------ vita_log */
/* The engine now runs several threads (android_main, vitaGL GC) and they all
 * log.  Without a lock their lines interleave mid-line ("16:22:4016:22:40") and
 * one thread's sceIoOpen/Write/Close can truncate another's line.  One mutex,
 * created in main() before any shim runs, keeps the log readable. */
static SceUID g_log_lock = -1;
static SceUID g_log_fd = -1;
/* Fixed-buffer heap snapshot: safe to request after allocator failure without
 * invoking the timestamp/stdio logger. Reports newlib heap, not GPU memory. */
void minz_heap_snapshot(uintptr_t caller, size_t requested, int saved_errno) {
    struct mallinfo info=mallinfo();
    char line[384];
    int n=sceClibSnprintf(line,sizeof(line),
        "[HEAP] caller=0x%08X requested=%u errno=%d arena=%u used=%u free=%u free_chunks=%u top_free=%u\n",
        (unsigned)caller,(unsigned)requested,saved_errno,(unsigned)info.arena,
        (unsigned)info.uordblks,(unsigned)info.fordblks,(unsigned)info.ordblks,
        (unsigned)info.keepcost);
    if(n>0) {
        if(n>=(int)sizeof(line))n=(int)sizeof(line)-1;
        if(g_log_lock>=0)sceKernelLockMutex(g_log_lock,1,NULL);
        if(g_log_fd>=0)sceIoWrite(g_log_fd,line,n);
        if(g_log_lock>=0)sceKernelUnlockMutex(g_log_lock,1);
    }
    errno=saved_errno;
}
extern void bridge_report_progress(void);
extern void ndk_report_progress(void);
extern void audio_report_progress(void);
extern void audio_stream_report_progress(void);   /* bounded Vorbis music decoding */

void vita_log_lock_init(void)
{
    g_log_lock = sceKernelCreateMutex("minz_log", 0, 0, NULL);
}

void vita_log(const char *fmt, ...) __attribute__((format(printf, 1, 2)));
void vita_log(const char *fmt, ...)
{
    char     line[2176];
    char     out[2048];
    char     ts[32];
    va_list  ap;
    time_t   t;
    struct tm tm_buf;
    struct tm *tm;
    SceUID   fd;
    int      n;

    t = time(NULL);
    tm = localtime_r(&t, &tm_buf);
    snprintf(ts, sizeof(ts), "%02d:%02d:%02d",
             tm ? tm->tm_hour : 0, tm ? tm->tm_min : 0, tm ? tm->tm_sec : 0);

    va_start(ap, fmt);
    vsnprintf(out, sizeof(out), fmt, ap);
    va_end(ap);

    if (g_log_lock >= 0)
        sceKernelLockMutex(g_log_lock, 1, NULL);

    n = snprintf(line, sizeof(line), "%s %s\n", ts, out);
    if (n < 0)
        n = 0;
    if (n > (int)sizeof(line) - 1)
        n = (int)sizeof(line) - 1;

    if (g_log_fd < 0) g_log_fd = sceIoOpen(LOG_PATH, SCE_O_WRONLY | SCE_O_CREAT | SCE_O_APPEND, 0777);
    fd = g_log_fd;
    if (fd < 0) {
        sceClibPrintf("[vita_log] cannot open %s: 0x%08X\n", LOG_PATH, fd);
        sceClibPrintf("%s", line);
    } else {
        /* one write per line, so a line never interleaves with another */
        int written=0;
        while(written<n) {
            int result=sceIoWrite(fd,line+written,n-written);
            if(result<=0){sceIoClose(fd);g_log_fd=-1;break;}
            written+=result;
        }
        sceClibPrintf("%s", line);
    }

    if (g_log_lock >= 0)
        sceKernelUnlockMutex(g_log_lock, 1);
}

static void ensure_dir_tree(const char *path)
{
    char   tmp[128];
    size_t i, len, last_slash;

    if (!path || !*path)
        return;
    len = strlen(path);
    if (len + 1 > sizeof(tmp))
        return;
    memcpy(tmp, path, len + 1);

    /* Only ever create the *directory* part: the final component is skipped,
     * otherwise ensure_dir_tree("ux0:data/minigore2/log.txt") would create a
     * directory literally called log.txt and every log write would then fail. */
    last_slash = 0;
    for (i = 0; i < len; ++i)
        if (tmp[i] == '/')
            last_slash = i;

    for (i = 1; i <= last_slash; ++i) {
        if (tmp[i] == '/') {
            tmp[i] = '\0';
            sceIoMkdir(tmp, 0777);
            tmp[i] = '/';
        }
    }
}

/* ------------------------------------------------- NDK activity structs */
typedef struct AAssetDirImpl        AAssetDir;
typedef struct AAssetManagerImpl    AAssetManager;
typedef struct AInputQueueImpl      AInputQueue;
typedef struct AConfigurationImpl   AConfiguration;
typedef struct ANativeWindowImpl    ANativeWindow;
typedef struct ANativeActivity      ANativeActivity;

typedef struct ARect { int32_t left, top, right, bottom; } ARect;

typedef struct ANativeActivityCallbacks {
    void (*onStart)(ANativeActivity *a);
    void (*onResume)(ANativeActivity *a);
    void *(*onSaveInstanceState)(ANativeActivity *a, size_t *size);
    void (*onPause)(ANativeActivity *a);
    void (*onStop)(ANativeActivity *a);
    void (*onDestroy)(ANativeActivity *a);
    void (*onWindowFocusChanged)(ANativeActivity *a, int has_focus);
    void (*onNativeWindowCreated)(ANativeActivity *a, ANativeWindow *win);
    void (*onNativeWindowResized)(ANativeActivity *a, ANativeWindow *win);
    void (*onNativeWindowRedrawNeeded)(ANativeActivity *a, ANativeWindow *win);
    void (*onNativeWindowDestroyed)(ANativeActivity *a, ANativeWindow *win);
    void (*onInputQueueCreated)(ANativeActivity *a, AInputQueue *queue);
    void (*onInputQueueDestroyed)(ANativeActivity *a, AInputQueue *queue);
    void (*onContentRectChanged)(ANativeActivity *a, const ARect *rect);
    void (*onConfigurationChanged)(ANativeActivity *a);
    void (*onLowMemory)(ANativeActivity *a);
} ANativeActivityCallbacks;

typedef struct ANativeActivity {
    ANativeActivityCallbacks *callbacks;   /* [0] - the glue rewrites these */
    void            *vm;                    /* JavaVM* - no Java on Vita */
    void            *env;                   /* JNIEnv* - no Java on Vita */
    void            *clazz;                 /* jobject - no Java on Vita */
    const char      *internalDataPath;
    const char      *externalDataPath;
    int32_t          sdkVersion;
    void            *instance;
    AAssetManager   *assetManager;
    const char      *obbPath;
} ANativeActivity;

/* --------------------------------------------------- shim entry points */
extern void ndk_shim_init(void);
extern so_default_dynlib *ndk_get_dynlib(void);
extern int                ndk_get_dynlib_count(void);
extern void              *ndk_shim_asset_manager_ptr(void);
extern void              *ndk_get_fake_vm(void);
extern void              *ndk_get_window(void);
extern void *ndk_get_input_queue(void);
extern void ndk_input_update(void);
extern int  ndk_exit_requested(void);

/* ----------------------------------------------------------- platform */
static void load_shader_compiler(void)
{
    /* the Cg compiler (GLSL -> Cg) lives in these places on a Vita */
    static const char *paths[] = {
        "app0:/libshacccg.suprx",               /* shipped inside this VPK */
        "ur0:data/libshacccg.suprx",            /* where ShaRKF00D puts it */
        "ur0:data/external/libshacccg.suprx",
        "pd0:data/libshacccg.suprx",
        NULL
    };
    int r, i;

    r = sceSysmoduleLoadModule(SCE_SYSMODULE_SHACCCG);
    if (r < 0)
        vita_log("[SHADER] SCE_SYSMODULE_SHACCCG: 0x%08X (not a system module on retail)", r);
    else
        vita_log("[SHADER] SCE_SYSMODULE_SHACCCG loaded: 0x%08X", r);

    for (i = 0; paths[i]; ++i) {
        r = shark_init(paths[i]);
        if (r >= 0) {
            vita_log("[SHADER] vitaShaRK initialized using %s: 0x%08X", paths[i], r);
            return;
        }
        vita_log("[SHADER] %s: 0x%08X", paths[i], r);
    }
    vita_log("[SHADER] no Cg compiler module available - GLSL shaders will not compile");
}

static void shader_compiler_log(const char *msg, shark_log_level level, int line)
{
    vita_log("[SHADER] compiler level=%d line=%d: %s", (int)level, line, msg ? msg : "");
}

static void init_vita_gl(void)
{
    /* IMPORTANT: vglInitExtended() returns res_fallback, i.e. GL_FALSE is the
     * NORMAL result ("no resolution fallback was needed") - it is NOT an error.
     * The only genuine abort path is the "already inited" guard, which cannot
     * fire on a first call, so retrying is pointless (it gets suppressed).
     * GL_FALSE therefore means success. */
#if MINIGORE2_MSAA_2X
    const SceGxmMultisampleMode multisample = SCE_GXM_MULTISAMPLE_2X;
    const char *msaa_label = "2x (default)";
#else
    const SceGxmMultisampleMode multisample = SCE_GXM_MULTISAMPLE_NONE;
    const char *msaa_label = "none (experimental)";
#endif
    GLboolean fb = vglInitExtended(0x100000, SCR_W, SCR_H, 0x1000000, multisample);
    vita_log("[GL ] vglInitExtended(960x544, 1M pool, 16M thresh, MSAA %s) -> 0x%X (%s)",
             msaa_label, (unsigned)fb, fb ? "resolution clamped" : "no fallback - normal");

    shark_install_log_cb(shader_compiler_log);
    vglSetSemanticBindingMode(VGL_MODE_GLOBAL);
    vita_log("[SHADER] using eager compilation with global varying bindings");
    vglWaitVblankStart(GL_TRUE);

    /* proof the GL context is really usable */
    {
        const char *ver = (const char *)glGetString(GL_VERSION);
        const char *ren = (const char *)glGetString(GL_RENDERER);
        vita_log("[GL ] GL_VERSION  : %s", ver ? ver : "(null)");
        vita_log("[GL ] GL_RENDERER : %s", ren ? ren : "(null)");
        glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        glClear(GL_COLOR_BUFFER_BIT);
        vglSwapBuffers(GL_FALSE);
        vita_log("[GL ] first clear+swap done, glGetError=0x%X",
                 (unsigned)glGetError());
    }
}

/* --------------------------------------------- engine .init_array runner
 * so_initialize() silently runs every .init_array entry; if the engine dies
 * inside one of its C++ static constructors we would only see the log stop.
 * Log each entry *before* calling it and again after it returns, so the last
 * line in log.txt unambiguously names the constructor that never finished. */
static void run_init_array(so_module *m)
{
    uint32_t i, ran = 0;

    for (i = 0; i < m->num_init_array; ++i) {
        void (*fn)(void) = (void (*)(void))m->init_array[i];
        if (!fn || fn == (void (*)(void))-1)
            continue;
#if MINIGORE2_VERBOSE_DIAGNOSTICS
        vita_log("[INIT] .init_array[%u/%u] @ 0x%08X",
                 i, m->num_init_array, (unsigned)(uintptr_t)fn);
#endif
        fn();
        ++ran;
#if MINIGORE2_VERBOSE_DIAGNOSTICS
        /* log AFTER the call too: if the next line is missing, the entry that
         * printed last is the one that never returned. */
        vita_log("[INIT] .init_array[%u/%u] done", i, m->num_init_array);
#endif
    }
    vita_log("[INIT] ran %u .init_array entries", ran);
}

/* --------------------------------------------- [MISSING SYMBOL] audit */
static int table_has(const char *name, const so_default_dynlib *tbl, size_t n)
{
    size_t i;
    for (i = 0; i < n; ++i)
        if (tbl[i].symbol && strcmp(tbl[i].symbol, name) == 0)
            return 1;
    return 0;
}

static void audit_missing_imports(const so_module *m,
                                  const so_default_dynlib *a, size_t na,
                                  const so_default_dynlib *b, size_t nb)
{
    uint32_t i;
    int      found = 0;

    for (i = 0; i < m->num_dynsym; ++i) {
        const Elf32_Sym *sym = &m->dynsym[i];
        const char      *name;

        if (sym->st_shndx != SHN_UNDEF)
            continue;                                  /* defined in-module */

        name = m->dynstr + sym->st_name;
        if (!name || !*name)
            continue;

        if (table_has(name, a, na) || table_has(name, b, nb))
            continue;

        /* GL / EGL entry points are resolved by so_util through vglGetProcAddress() */
        if (vglGetProcAddress(name))
            continue;

        vita_log("[MISSING SYMBOL] %s", name);
        ++found;
    }
    vita_log("[SCAN] import audit finished: %d unresolvable symbol(s)", found);
}

/* ------------------------------------------------------- import resolution
 * so_util's so_resolve() left 126 imports that ARE present in our shim
 * table pointing at plt0_stub (an abort stub: calling one kills the app with
 * a coredump). We therefore walk the relocations ourselves: same logic, but
 * every decision is logged, so the next failure is visible in log.txt. */
static void link_resolve(so_module *m, const so_default_dynlib *tbl, size_t n)
{
    uint32_t i;
    int      ok = 0, bad = 0;

    for (i = 0; i < m->num_reldyn + m->num_relplt; ++i) {
        Elf32_Rel  *rel = (i < m->num_reldyn) ? &m->reldyn[i]
                                              : &m->relplt[i - m->num_reldyn];
        Elf32_Sym  *sym = &m->dynsym[ELF32_R_SYM(rel->r_info)];
        uintptr_t  *ptr = (uintptr_t *)(m->load_addr + rel->r_offset);
        int         type = ELF32_R_TYPE(rel->r_info);
        const char *name;
        uintptr_t   fn = 0;
        size_t      j;

        if (type != R_ARM_ABS32 && type != R_ARM_GLOB_DAT && type != R_ARM_JUMP_SLOT)
            continue;
        if (sym->st_shndx != SHN_UNDEF)
            continue;                      /* defined inside the .so */

        name = m->dynstr + sym->st_name;
        if (!name || !*name)
            continue;

        for (j = 0; j < n; ++j) {
            if (tbl[j].symbol && strcmp(name, tbl[j].symbol) == 0) {
                fn = tbl[j].func;
                break;
            }
        }
        {
            void *bridge = android_bridge_lookup(name);
            if (bridge) fn = (uintptr_t)bridge;
        }
        if (!fn)
            fn = (uintptr_t)vglGetProcAddress(name);   /* GL / EGL */

        if (fn) {
            *ptr = fn;
            ++ok;
            /* Probe runtime resolution; addresses change with every build. */
#if MINIGORE2_VERBOSE_DIAGNOSTICS
            if (strstr(name, "memset") || strstr(name, "memclr"))
                vita_log("[LINK] RESOLVED %s -> 0x%08X (slot engine+0x%X)",
                         name, (unsigned)fn, (unsigned)rel->r_offset);
#endif
        } else {
            ++bad;
            if (bad <= 40)
                vita_log("[LINK] UNRESOLVED %s (type %d, slot 0x%08X)",
                         name, type, (unsigned)(m->load_addr + rel->r_offset));
        }
    }
    vita_log("[LINK] link_resolve: %d resolved, %d unresolved", ok, bad);
    if (bad)
        vita_log("[LINK] WARNING: %d import(s) will abort the engine if called", bad);
}


/* These hooks replace symbol-resolved PLT slots, never instruction addresses.
 * All callbacks execute on the engine thread, including the frame boundary. */
extern void ndk_input_frame_complete(void);
static void (*engine_end_input)(void);
static void (*engine_touch_event)(int,int,const int *);
static void (*engine_process_input)(void *);
static void (*engine_ui_touch)(const int *,unsigned,const int *,unsigned);
static float *engine_touch_ratio;
typedef float __attribute__((pcs("aapcs"))) EngineStickSize(void);
static EngineStickSize *engine_stick_size;
static unsigned touch_trace,process_trace,ui_trace;
static int nav_ui_touch(void);
/* Vita touch coordinates are already converted to the actual 960x544
 * framebuffer in ndk_shim.c. setBuffersGeometry cannot resize that buffer.
 * Android's native/buffer ratio is therefore exactly one on this platform.
 * Apply BEFORE Android reads X/Y and multiplies, not after integer saturation. */
void ndk_prepare_input_coordinates(void) {
    if(engine_touch_ratio &&
       (engine_touch_ratio[0]!=1.0f || engine_touch_ratio[1]!=1.0f)) {
        static unsigned repairs;
        if(++repairs<=8 || repairs%256==0)
            vita_log("[INPUT SCALE] platform mapping %.3f,%.3f -> 1,1 (960x544)",
                     engine_touch_ratio[0],engine_touch_ratio[1]);
        engine_touch_ratio[0]=1.0f;
        engine_touch_ratio[1]=1.0f;
    }
}
static void traced_end_input(void) {
    engine_end_input();
    ndk_input_frame_complete();
}
/* The engine's fixed pads use radius=size/2 and bottom-origin centers.
 * Convert only synthetic stick pointers; physical touchscreen pixels stay intact. */
void ndk_map_stick_coordinates(int slot,float *x,float *y) {
    if(slot<0 || slot>1 || !engine_stick_size)return;
    float radius=engine_stick_size()*0.5f;
    if(!isfinite(radius) || radius<1.0f || radius>240.0f)return;
    float dx=*x-(slot ? 720.0f : 240.0f),dy=*y-400.0f;
    dx/=dx<0 ? 128.0f : 127.0f;
    dy/=dy<0 ? 128.0f : 127.0f;
    float length=sqrtf(dx*dx+dy*dy);
    const float dead=24.0f/128.0f;
    float gain=0.0f;
    if(length>dead) {
        float amount=((length>1.0f ? 1.0f : length)-dead)/(1.0f-dead);
        gain=radius*amount/length;
    }
    *x=(float)(int)(slot ? 960.0f-radius : radius)+dx*gain;
    *y=(float)(543-(int)radius)+dy*gain;
}
static void traced_touch_event(int id,int phase,const int *xy) {
    unsigned n=++touch_trace;
    if(n<=32 || n%256==0)
        vita_log("[INPUT ENGINE] seq=%u id=%d phase=%d xy=%d,%d scale=%.3f,%.3f",
            n,id,phase,xy[0],xy[1],engine_touch_ratio[0],engine_touch_ratio[1]);
    engine_touch_event(id,phase,xy);
}
static void traced_process_input(void *event) {
    engine_process_input(event);
    /* Verified InputEvent layout in this engine: type at 4; touch at 16. */
    const int *e=(const int *)event;
    if(e[1]==0) {
        unsigned n=++process_trace;
        if(n<=32 || n%256==0)
            vita_log("[INPUT STATE] seq=%u id=%d phase=%d xy=%d,%d",n,e[4],e[5],e[6],e[7]);
    }
}
static void traced_ui_touch(const int *active,unsigned count,const int *up,unsigned releases) {
    if(count || releases) {
        unsigned n=++ui_trace;
        if(n<=32 || n%256==0)
            vita_log("[INPUT UI] seq=%u active=%u released=%u first=%d,%d",n,count,releases,
                count ? active[0] : up[0],count ? active[1] : up[1]);
    }
    if(!nav_ui_touch())engine_ui_touch(active,count,up,releases);
}
static uintptr_t bind_engine_plt(so_module *m,const char *name,uintptr_t replacement) {
    uintptr_t original=so_symbol(m,name);
    unsigned patched=0;
    if(original) for(uint32_t i=0;i<m->num_relplt;++i) {
        Elf32_Rel *r=&m->relplt[i];
        const Elf32_Sym *sym=&m->dynsym[ELF32_R_SYM(r->r_info)];
        if(ELF32_R_TYPE(r->r_info)==R_ARM_JUMP_SLOT &&
           strcmp(m->dynstr+sym->st_name,name)==0) {
            *(uintptr_t *)(m->load_addr+r->r_offset)=replacement;++patched;
        }
    }
    vita_log("[LINK] input hook %s slots=%u original=0x%08X",name,patched,(unsigned)original);
    if(!original || !patched) {
        vita_log("[FATAL] Required input hook is missing: %s",name);
        sceKernelExitProcess(1);
    }
    return original;
}

/* ------------------------------------------ GL-01 compatibility filter ---- *
 * The engine calls glDisable(GL_DITHER / GL_SAMPLE_ALPHA_TO_COVERAGE /
 * GL_SAMPLE_COVERAGE) in its startup state block. The linked vitaGL has no
 * case for those enums, so each call stores GL_INVALID_ENUM (0x500) in its
 * error slot and the engine's CheckGLErrors(692) reports it. vitaGL cannot
 * enable those capabilities either and the engine never queries them, so
 * dropping exactly these three values keeps the intended state (disabled)
 * without touching any other call, error or piece of GL state.
 *
 * Like the input hooks this replaces one symbol-resolved PLT slot; no engine
 * instruction is ever modified. The engine file identity was already proven by
 * the startup identity check before any hook installation runs. */
static void (*gl01_real_disable)(unsigned cap);
static unsigned gl01_filtered;
static void gl01_compat_disable(unsigned cap) {
    if (gl01_cap_unsupported(cap)) {
        /* Bounded confirmation: one line per distinct value, nothing per frame. */
        static const char *logged[3];
        unsigned i;
        for (i = 0; i < 3; ++i)
            if (!logged[i] || !strcmp(logged[i], gl01_cap_name(cap)))
                break;
        if (i < 3 && !logged[i]) {
            logged[i] = gl01_cap_name(cap);
            ++gl01_filtered;
            vita_log("[GL01] ignored unsupported glDisable(0x%04X %s): the "
                     "capability does not exist in vitaGL and stays off",
                     cap, logged[i]);
        }
        return;
    }
    gl01_real_disable(cap);
}
static void install_gl01_compat(so_module *m) {
    /* Same relocation classes our resolver fills: an unfilled slot would mean
     * the import never resolved, i.e. the engine would abort on its first
     * glDisable call anyway. */
    unsigned patched = 0;
    uintptr_t original = 0;
    for (uint32_t i = 0; i < m->num_reldyn + m->num_relplt; ++i) {
        Elf32_Rel *rel = (i < m->num_reldyn) ? &m->reldyn[i]
                                             : &m->relplt[i - m->num_reldyn];
        const Elf32_Sym *sym = &m->dynsym[ELF32_R_SYM(rel->r_info)];
        uint32_t type = ELF32_R_TYPE(rel->r_info);
        if (type != R_ARM_JUMP_SLOT && type != R_ARM_GLOB_DAT &&
            type != R_ARM_ABS32)
            continue;
        if (sym->st_shndx != SHN_UNDEF) continue;
        if (strcmp(m->dynstr + sym->st_name, "glDisable") != 0) continue;
        uintptr_t *slot = (uintptr_t *)(m->load_addr + rel->r_offset);
        if (!patched) original = *slot;          /* resolved vitaGL address */
        *slot = (uintptr_t)&gl01_compat_disable;
        ++patched;
    }
    gl01_real_disable = (void (*)(unsigned))original;
    vita_log("[GL01] glDisable hook slots=%u original=0x%08X filter=0x%04X/0x%04X/0x%04X",
             patched, (unsigned)original,
             GL01_CAP_DITHER, GL01_CAP_SAMPLE_ALPHA_TO_COVERAGE,
             GL01_CAP_SAMPLE_COVERAGE);
    if (!patched || !original || !(original & 1)) {
        vita_log("[FATAL] GL-01 glDisable hook is missing or unresolved");
        sceKernelExitProcess(1);
    }
}
#ifndef MINIGORE2_EXPERIMENTAL_60FPS
#define MINIGORE2_EXPERIMENTAL_60FPS 0
#endif
#include "fps60_policy.h"
/* All startup hooks target the same loaded module. Verify its immutable
 * backing file once on this startup path, before any input or timing hooks. */
static int startup_engine_matches(const char *path)
{
    FILE *file = fopen(path, "rb");
    if (!file) return 0;
    unsigned char buffer[4096];
    uint64_t hash = UINT64_C(14695981039346656037);
    size_t total = 0, n;
    while ((n = fread(buffer, 1, sizeof(buffer), file)) != 0) {
        if (n > FPS60_ENGINE_BYTES - total) break;
        total += n;
        hash = fps60_hash(hash, buffer, n);
    }
    int matches = n == 0 && !ferror(file) && total == FPS60_ENGINE_BYTES
                  && hash == FPS60_ENGINE_FNV;
    return fclose(file) == 0 && matches;
}
#if MINIGORE2_EXPERIMENTAL_60FPS
static float __attribute__((pcs("aapcs"))) fps60_state_delta(const void *state) {
    (void)state;
    return fps60_step();
}
static void install_fps60(so_module *m) {
    const char *names[]={"_ZNK9StateGame12getDeltaTimeEv","_ZNK9StateMenu12getDeltaTimeEv"};
    uintptr_t addr[2];
    for(unsigned i=0;i<2;i++) {
        addr[i]=so_symbol(m,names[i]);
        if(!(addr[i]&1) || !fps60_expected((const void *)(addr[i]&~(uintptr_t)1))) {
            vita_log("[FATAL] FPS60 instruction guard failed: %s",names[i]);
            sceKernelExitProcess(1);return;
        }
    }
    /* Validate BOTH functions before modifying either. No disk patch; rollback
     * is the preserved original VPK or this option OFF on the next launch. */
    for(unsigned i=0;i<2;i++) {
        hook_addr(addr[i],(uintptr_t)fps60_state_delta);
        vita_log("[FPS60] %s resolved=0x%08X timestep=1/60 (experimental)",names[i],(unsigned)addr[i]);
    }
}
#endif
#include "input03_engine.h"
static void install_input_hooks(so_module *m) {
    engine_stick_size=(EngineStickSize *)so_symbol(m,"_Z19getVirtualStickSizev");
    if(!engine_stick_size) {
        vita_log("[FATAL] Engine joystick geometry symbol missing");sceKernelExitProcess(1);
    }
    engine_touch_ratio=(float *)so_symbol(m,"_ZN2xt6Screen21g_nativeToBufferRatioE");
    if(!engine_touch_ratio) {
        vita_log("[FATAL] Engine input scale symbol missing");sceKernelExitProcess(1);
    }
    engine_end_input=(void (*)(void))bind_engine_plt(m,"_ZN2xt5Input9endUpdateEv",(uintptr_t)&traced_end_input);
    engine_touch_event=(void (*)(int,int,const int *))bind_engine_plt(m,
        "_ZN2xt5Input17enqueueTouchEventEiNS_10TouchPhase4EnumERKNS_7Vector2IiEE",(uintptr_t)&traced_touch_event);
    engine_process_input=(void (*)(void *))bind_engine_plt(m,
        "_ZN2xt5Input12processEventERNS_10InputEventE",(uintptr_t)&traced_process_input);
    engine_ui_touch=(void (*)(const int *,unsigned,const int *,unsigned))bind_engine_plt(m,
        "_ZN2xt5Imgui18setInputMultiTouchEPKijS2_j",(uintptr_t)&traced_ui_touch);
    nav_install(m);
}
#include "boot02_engine.h"
#include "compat02a_engine.h"
/* ============================ COMPAT-02A ================================== *
 * Bounded fixed-step catch-up for the engine's static scheduler.
 *
 * The engine performs ONE fixed-step application update per rendered frame and
 * discards elapsed time beyond half a step, so simulation speed falls in
 * proportion to the frame rate (40 frames/sec at step 1/60 advances about two
 * thirds of a real second per real second - verified from the engine's own
 * disassembly at 0x1916c2). That is frame-dependent slowdown, distinct from the
 * intentional game-controlled time scaling (StateChallengeCompleted), which
 * this integration never touches.
 *
 * Integration: a GAME-LOOP VTABLE SPLICE on the heap-allocated loop object.
 * android_main reaches update through [loop_vptr + 8] (0x92d44-0x92d4a). The
 * loop object's vptr word is heap memory, so redirecting it at a loader-owned
 * copy of the engine's 20-byte vtable diverts only the update slot. The
 * engine's real vtable sits in GNU_RELRO (0x25b550-0x267000) and is NEVER
 * written; both destructor slots are copied verbatim, so engine teardown is
 * unchanged.
 *
 * The diverted update calls the ORIGINAL engine update exactly once - keeping
 * the engine's own beginUpdate/endUpdate pair, event drain, fixed step,
 * scheduled-timestamp handling and render-remainder-zero contract - and then
 * performs at most COMPAT02A_MAX_EXTRA extra AppMinigore::update(step) calls.
 * Those extra calls never touch the input path, so no event is re-delivered, no
 * producer run is repeated and no button can fire twice within one frame.
 *
 * Overload is explicit: with COMPAT02A_MAX_EXTRA = 2 a frame performs at most
 * three simulation updates, so catch-up holds real time down to roughly 20 FPS
 * and degrades deliberately below that rather than growing without bound.
 * ========================================================================== */
#include "compat02a_policy.h"

/* ndk_shim.c: the port's own active-gameplay routing classification. Used as
 * the catch-up gate so a simulation update can never run across a menu, pause,
 * overlay or shop transition. */
extern int ndk_gameplay_input_active(void);

/* ABI offsets verified against the engine's own relocations (see
 * compat02a_engine.h): _ZTVN2xt17GameLoopStaticFPSE +16 is update, and the
 * constructor stores vptr = base+8 so android_main uses [vptr+8].
 * _ZTV11AppMinigore +24 is update(float) and +16 is getTargetFPS(). */
#define C02_STATIC_VTABLE_SIZE 20u
#define C02_STATIC_UPDATE_OFF  16u
#define C02_APP_UPDATE_OFF     24u
#define C02_APP_TARGETFPS_OFF  16u

/* The engine is soft-float AAPCS: it passes the step in a core register as raw
 * float bits, and returns an int for getTargetFPS. The pcs("aapcs") attribute is
 * an ARM attribute; keep it exactly where the CPU is ARM and let host tests for
 * the same source compile without it. */
#if defined(__arm__) || defined(__thumb__) || defined(__TARGET_ARCH_ARM)
#define COMPAT02A_AAPCS __attribute__((pcs("aapcs")))
#else
#define COMPAT02A_AAPCS
#endif

typedef int      (*Compat02aTargetFps)(void *);
typedef void     (*Compat02aAppUpdate)(void *, uint32_t);
typedef uint32_t (*Compat02aLoopUpdate)(void *, void *, float *);

static void    *c02_static_update;    /* the engine's own update (as an address) */
static Compat02aAppUpdate c02_app_update;  /* AppMinigore::update(float) */
static Compat02aTargetFps c02_app_target_fps;
static void   **c02_loop_slot;        /* &xt::Global::gameLoop                */
static void   **c02_app_slot;         /* &xt::Global::application            */
/* Kept as uintptr_t (not uint32_t): the same source compiles for the 32-bit
 * Vita target and for the 64-bit host tests, and a truncated base would
 * silently desynchronise the identity guard. */
static uintptr_t c02_loop_vt;         /* static scheduler vtable base        */
static uintptr_t c02_app_vt;          /* AppMinigore vtable base              */

/* Loader-owned copy of the static scheduler vtable; only the update slot
 * differs from the engine's. The object's vptr will point at +8 of it.
 *
 * The engine is a 32-bit ELF, so its table is 20 bytes of 4-byte slots and the
 * update slot is at byte offset 16. The storage is therefore sized in BYTES
 * (the engine's 20, plus one pointer width so the slot write can never run
 * past the end on a wider-pointer host) and the slot is written with a
 * pointer-width memcpy at the engine's byte offset. On the Vita target this is
 * a 4-byte store at offset 16, exactly the engine's slot; on the host tests it
 * is an 8-byte store into the headroom. Both are byte-exact and neither can
 * overflow - the host tests proved the earlier element-counted array did. */
static _Alignas(uintptr_t) unsigned char
    c02_vtable_bytes[C02_STATIC_VTABLE_SIZE + sizeof(uintptr_t)];
#define c02_vtable ((uintptr_t *)(void *)c02_vtable_bytes)
static int      c02_vtable_ready;

/* Threading contract (asserted by the TSan host test): android_main's game
 * loop is a single thread, so compat02a_static_update and the accumulator below
 * are engine-thread-local. Nothing here takes a lock or is called from any
 * other thread; if a future change ever dispatches the loop from more than one
 * thread, c02_debt must move under a mutex first. */
static Compat02aDebt c02_debt;
static int      c02_installed;
static unsigned c02_poll_reapplied;
static uint64_t c02_prev_frame_us;
static int     c02_have_prev;
static double c02_last_step;

/* The engine's step, read from the engine itself rather than assumed. 60 is
 * only a fallback for the (unreached) case where the engine cannot be asked. */
static double c02_engine_step(void *app)
{
    if (c02_app_target_fps && app) {
        int fps = c02_app_target_fps(app);
        if (fps > 0 && fps < 4096) {
            c02_last_step = 1.0 / (double)fps;
            return c02_last_step;
        }
    }
    if (c02_last_step <= 0.0) c02_last_step = 1.0 / 60.0;
    return c02_last_step;
}

/* The diverted update: plan, then the engine body once, then bounded catch-up. */
static COMPAT02A_AAPCS uint32_t
compat02a_static_update(void *self, void *app, float *remainder)
{
    /* Phase 1 - measure the rendered-frame interval and plan catch-up. The
     * process clock is the same monotonic source the loader already uses for
     * [TIMING], and scheduler calls are one per rendered frame. */
    unsigned extra = 0;
    double step = c02_engine_step(app);
    {
        uint64_t now_us = timing_now_us();
        if (c02_have_prev && now_us > c02_prev_frame_us) {
            double elapsed = (double)(now_us - c02_prev_frame_us) / 1000000.0;
            extra = compat02a_plan(elapsed, step,
                                   ndk_gameplay_input_active(), &c02_debt);
        }
        c02_prev_frame_us = now_us;
        c02_have_prev = 1;
    }

    /* Phase 2 - the ORIGINAL engine update, exactly once and unmodified, so the
     * engine's own input fencing, fixed step, timestamp handling and zero
     * render-remainder contract are all preserved. */
    uint32_t ok = ((Compat02aLoopUpdate)c02_static_update)(self, app, remainder);

    /* Phase 3 - bounded catch-up: pure simulation, no input path involvement.
     * The gate is re-checked after the engine update, so an event drained by
     * this frame's own update that paused the game or opened an overlay stops
     * catch-up immediately rather than traversing a transition inside one
     * draw interval. */
    for (unsigned i = 0; i < extra; ++i) {
        if (!ndk_gameplay_input_active()) { c02_debt.gated_out++; break; }
        if (c02_app_update && app && step > 0.0) {
            /* the engine passes the step as raw float bits in r1 (soft-float
             * AAPCS), exactly as its own update call site does */
            uint32_t bits;
            float f = (float)step;
            __builtin_memcpy(&bits, &f, sizeof(bits));
            c02_app_update(app, bits);
        }
    }
    return ok;
}

/* True when the loop object is the engine's static scheduler, its update slot
 * is still the engine's own function, and the app exposes the expected slots.
 * Used as a write guard: nothing is redirected until every check passes. */
/* The object is the engine's static scheduler and the app is the expected one.
 * This is independent of whether the update slot has been diverted. */
static int c02_is_engine_loop(void *loop, void *app)
{
    if (!loop || !app || !c02_vtable_ready) return 0;
    if ((uintptr_t)(*(void **)loop) != c02_loop_vt + 8u) return 0;
    if ((uintptr_t)(*(void **)app) != c02_app_vt + 8u) return 0;
    /* the app's update slot: Thumb-bit masked on both sides, as above */
    {
        uintptr_t slot = (uintptr_t)
            (*(void **)((char *)(*(void **)app) + C02_APP_UPDATE_OFF - 8u));
        if ((slot & ~(uintptr_t)1u) != ((uintptr_t)c02_app_update & ~(uintptr_t)1u))
            return 0;
    }
    return 1;
}

/* The engine's table still carries its own update, i.e. not yet diverted.
 * Both sides are compared with the Thumb bit masked: every function pointer in
 * an ARM vtable has bit 0 set, and so does the address so_symbol reports, so a
 * raw comparison would never match and the splice would never be applied.
 * (The host tests caught exactly this: the fake engine's slot held a Thumb-bit
 * address and the recorded symbol address is bit-cleared.) */
static int c02_engine_slot_intact(void *loop)
{
    if (!loop) return 0;
    void *vptr = *(void **)loop;
    return (((uintptr_t)(*(void **)((char *)vptr + 8u))) & ~(uintptr_t)1u)
           == (((uintptr_t)c02_static_update) & ~(uintptr_t)1u);
}

static int c02_already_spliced(void *loop)
{
    if (!loop) return 0;
    return *(void **)loop == (void *)((char *)c02_vtable + 8u);
}

static int c02_build_vtable(void)
{
    if (c02_vtable_ready) return 1;
    if (!c02_loop_vt) return 0;
    const uint8_t *eng = (const uint8_t *)(uintptr_t)c02_loop_vt;
    for (unsigned i = 0; i < C02_STATIC_VTABLE_SIZE; ++i)
        ((uint8_t *)c02_vtable)[i] = eng[i];
    {
        /* write the diverted update at the engine's slot byte offset, using a
         * pointer-width store so it is exact on every target */
        uintptr_t fn = (uintptr_t)&compat02a_static_update;
        __builtin_memcpy(c02_vtable_bytes + C02_STATIC_UPDATE_OFF,
                         &fn, sizeof(fn));
    }
    c02_vtable_ready = 1;
    return 1;
}

int compat02a_install(so_module *m)
{
    if (c02_installed) return 1;
    if (!m) return 0;

    uintptr_t loop_global = so_symbol(m, "_ZN2xt6Global8gameLoopE");
    uintptr_t app_global = so_symbol(m, "_ZN2xt6Global11applicationE");
    uintptr_t static_vt = so_symbol(m, "_ZTVN2xt17GameLoopStaticFPSE");
    uintptr_t static_upd = so_symbol(m,
        "_ZN2xt17GameLoopStaticFPS6updateERNS_11ApplicationERf");
    uintptr_t app_vt = so_symbol(m, "_ZTV11AppMinigore");
    uintptr_t app_upd = so_symbol(m, "_ZN11AppMinigore6updateEf");
    uintptr_t app_fps = so_symbol(m, "_ZNK11AppMinigore12getTargetFPSEv");

    if (!loop_global || !app_global || !static_vt || !static_upd || !app_vt
        || !app_upd || !app_fps) {
        vita_log("[COMPAT02A] deferred: scheduler symbols unavailable "
                 "(loop=0x%08X app=0x%08X svt=0x%08X supd=0x%08X avt=0x%08X "
                 "aupd=0x%08X fps=0x%08X)",
                 (unsigned)loop_global, (unsigned)app_global,
                 (unsigned)static_vt, (unsigned)static_upd,
                 (unsigned)app_vt, (unsigned)app_upd, (unsigned)app_fps);
        return 0;
    }
    /* Function symbols are Thumb entries (bit 0 set) and that address is the
     * callable one, exactly as the engine's own vtable stores it; data symbols
     * (the vtables and the two globals) are plain addresses. Keep both forms
     * verbatim - masking the bit off a callable address would call one byte
     * before the function, which the host tests caught. */
    if (!(static_upd & 1u) || !(app_upd & 1u) || !(app_fps & 1u)) {
        vita_log("[COMPAT02A] refused: update/targetFPS are not Thumb entries");
        return 0;
    }
    c02_loop_slot = (void **)(uintptr_t)loop_global;
    c02_app_slot = (void **)(uintptr_t)app_global;
    c02_loop_vt = (uintptr_t)static_vt;
    c02_app_vt = (uintptr_t)app_vt;
    c02_static_update = (void *)(uintptr_t)static_upd;
    c02_app_update = (Compat02aAppUpdate)(uintptr_t)app_upd;
    c02_app_target_fps = (Compat02aTargetFps)(uintptr_t)app_fps;
    compat02a_debt_init(&c02_debt);

    if (!c02_build_vtable()) {
        vita_log("[COMPAT02A] refused: static vtable unreadable");
        return 0;
    }
    vita_log("[COMPAT02A] armed svt=0x%08X avt=0x%08X supd=0x%08X aupd=0x%08X "
             "max_extra=%u (engine text is never modified)",
             c02_loop_vt, c02_app_vt, (unsigned)(uintptr_t)c02_static_update,
             (unsigned)(uintptr_t)c02_app_update,
             (unsigned)COMPAT02A_MAX_EXTRA);
    c02_installed = 1;
    return 1;
}

void compat02a_poll(void)
{
    if (!c02_installed || !c02_loop_slot || !c02_app_slot) return;
    void *loop = *c02_loop_slot;
    if (!loop) return;                     /* engine has not built a loop yet */
    void *app = *c02_app_slot;
    if (!app) return;
    if (c02_already_spliced(loop)) return;  /* already diverted: nothing to do */
    /* Divert only when the object is the engine's static scheduler, the app
     * exposes the expected update slot, and the engine's own update is still
     * in place. Every check passes before a single word is written. */
    if (!c02_is_engine_loop(loop, app)) return;
    if (!c02_engine_slot_intact(loop)) return;
    *(void **)loop = (void *)((char *)c02_vtable + 8u);
    c02_poll_reapplied++;
    vita_log("[COMPAT02A] splice applied to the live loop object (reapplies=%u)",
             c02_poll_reapplied);
}

int compat02a_active(void) { return c02_installed; }

void compat02a_report(void)
{
    if (!c02_installed) {
        vita_log("[COMPAT02A] not installed (deferred or refused)");
        return;
    }
    int live = 0;
    if (c02_loop_slot && *c02_loop_slot) {
        void *v = *(void **)*c02_loop_slot;
        live = ((uintptr_t)v == (uintptr_t)((char *)c02_vtable + 8u));
    }
    vita_log("[COMPAT02A] frames=%u extra_updates=%u gated_out=%u "
             "overload_discards=%u splice_live=%d",
             c02_debt.frames, c02_debt.extra_total, c02_debt.gated_out,
             c02_debt.overload, live);
}


/* ------------------------------------------------- __android_log_print
 * Forced into the GOT *after* resolution so the engine's logcat calls
 * never land on the abort stub. */
int forced_android_log_print(int prio, const char *tag, const char *fmt, ...)
{
    char    msg[512];
    va_list ap;

    va_start(ap, fmt);
    int result = vsnprintf(msg, sizeof(msg), fmt ? fmt : "", ap);
    va_end(ap);

    /* Suppress only this exact repeated informational message, never errors. */
    if (prio < 5 && !strcmp(msg, "getDeviceId(): Unknown device! Assuming generic Android.")) {
        static unsigned device_messages;
        unsigned n=__sync_add_and_fetch(&device_messages,1);
        if (n != 1 && n % 1024 != 0) return result;
        vita_log("[DEVICE] generic-profile messages=%u suppressed=%u (identity unchanged)",
                 n,n-1-n/1024);
    }
    vita_log("[LOGCAT] prio=%d %s: %s", prio, tag ? tag : "?", msg);
    return result;
}

int forced_android_log_write(int prio, const char *tag, const char *text)
{
    return forced_android_log_print(prio, tag, "%s", text ? text : "");
}

static so_default_dynlib forced_dynlib[] = {
    { "__android_log_print", (uintptr_t)&forced_android_log_print },
    { "__android_log_write", (uintptr_t)&forced_android_log_write },
};

/* ---------------------------------------------------------------- main */
int main(void)
{
    ANativeActivityCallbacks callbacks;
    ANativeActivity          activity;
    so_default_dynlib       *shim_tbl;
    int                      shim_n;
    void                   (*on_create)(ANativeActivity *, void *, size_t);
    int                      res;

    /* Stage 5 (TIMING-1): capture the monotonic process-entry clock FIRST,
     * before dir/logger/GL/loader init. This is the only [TIMING] baseline;
     * it is process-entry relative, not the LiveArea tap-to-process time. */
    g_session_id = 1;
    g_launch_start_us = timing_now_us();
    boot01_init();                 /* phase + asset tables keyed to the baseline */

    ensure_dir_tree(DATA_DIR "/");
    ensure_dir_tree(LOG_PATH);
    vita_log_lock_init();          /* must exist before any thread logs */
    boot01_mark(BOOT01_PHASE_MAIN_ENTRY, "process_entry");
    boot01_mark(BOOT01_PHASE_LOGGER_READY, "logger_ready");

    vita_log("======================================================");
    vita_log("[BOOT] Minigore 2: Zombies - PS Vita port");
    vita_log("[BOOT] Build Tag: %s", MINIGORE2_BUILD_TAG);
    vita_log("[BOOT] engine .so : %s", SO_PATH);
    vita_log("[BOOT] asset root : %s", ASSET_ROOT);
    /* BOOT-01: engine-init activity is tracked separately by the asset table. */
    {
        char f[32];
        timing_fmt(0, f, sizeof(f));
        vita_log("[TIMING] launch_start origin=process_entry build=%s session=%d elapsed=%s (monotonic process time; excludes LiveArea tap)",
                 MINIGORE2_BUILD_TAG, g_session_id, f);
    }

    load_shader_compiler();
    boot01_mark(BOOT01_PHASE_SHADER_COMPILER, "shader_compiler");

    init_vita_gl();
    boot01_mark(BOOT01_PHASE_GL_INIT, "gl_init");

    ndk_shim_init();
    vita_log("[SHIM] ndk_shim initialised");
    boot01_mark(BOOT01_PHASE_NDK_SHIM, "ndk_shim");

    res = so_file_load(&g_mod, SO_PATH, (uintptr_t)SO_LOAD_ADDR);
    if (res < 0) {
        vita_log("[FATAL] so_file_load(%s) -> 0x%08X (adjust SO_LOAD_ADDR)", SO_PATH, res);
        for (;;) sceKernelDelayThread(1000000);
    }
    vita_log("[LOAD] %s ok: load=0x%08X text=0x%08X size=0x%X data=0x%08X",
             SO_PATH, g_mod.load_addr, g_mod.text_base,
             g_mod.text_size, g_mod.data_base[0]);
    vita_log("[LOAD] dynsym=%u rel.dyn=%u rel.plt=%u init_array=%u",
             g_mod.num_dynsym, g_mod.num_reldyn, g_mod.num_relplt,
             g_mod.num_init_array);
    boot01_mark(BOOT01_PHASE_SO_LOAD, "so_load");

    shim_tbl = ndk_get_dynlib();
    shim_n   = ndk_get_dynlib_count();

    /* sanity check: prove the table really is readable at this address */
    vita_log("[DBG ] table=0x%08X entries=%d entry_size=%d",
             (unsigned)(uintptr_t)shim_tbl, shim_n, (int)sizeof(so_default_dynlib));
    {
        int k;
        for (k = 0; k < 6 && k < shim_n; ++k)
            vita_log("[DBG ] tbl[%d] name=%s func=0x%08X", k,
                     shim_tbl[k].symbol ? shim_tbl[k].symbol : "(null)",
                     (unsigned)shim_tbl[k].func);
    }

    audit_missing_imports(&g_mod, shim_tbl, (size_t)shim_n,
                          forced_dynlib,
                          sizeof(forced_dynlib) / sizeof(forced_dynlib[0]));

    so_relocate(&g_mod);
    vita_log("[LINK] so_relocate() done");
    boot01_mark(BOOT01_PHASE_SO_RELOCATE, "so_relocate");

    /* our own resolver (see link_resolve) instead of so_resolve() */
    link_resolve(&g_mod, shim_tbl, (size_t)shim_n);
    if (!startup_engine_matches(SO_PATH)) {
        vita_log("[FATAL] Startup engine identity check failed before hook installation");
        sceKernelExitProcess(1);
        return 1;
    }
    install_input_hooks(&g_mod);
    install_gl01_compat(&g_mod);   /* GL-01: drop the three unsupported caps */
    boot02_install(&g_mod);
#if MINIGORE2_EXPERIMENTAL_60FPS
    install_fps60(&g_mod);
#endif
    compat02a_install(&g_mod);   /* arms the splice; applied once the loop exists */
    so_flush_caches(&g_mod);
    vita_log("[LINK] so_flush_caches() done, %d shim entries", shim_n);
    boot01_mark(BOOT01_PHASE_SO_LINK_RESOLVE, "so_link_resolve");

    run_init_array(&g_mod);
    vita_log("[LINK] engine .init_array finished");
    boot01_mark(BOOT01_PHASE_INIT_ARRAY, "init_array");

    on_create = (void (*)(ANativeActivity *, void *, size_t))
                so_symbol(&g_mod, "ANativeActivity_onCreate");
    if (!on_create) {
        vita_log("[FATAL] ANativeActivity_onCreate is not exported by libminigore2.so");
        for (;;) sceKernelDelayThread(1000000);
    }
    vita_log("[NDK ] android_main            @ 0x%08X", so_symbol(&g_mod, "android_main"));
    vita_log("[NDK ] ANativeActivity_onCreate @ 0x%08X", (uintptr_t)on_create);

    memset(&activity, 0, sizeof(activity));
    memset(&callbacks, 0, sizeof(callbacks));
    activity.callbacks         = &callbacks;
    activity.internalDataPath  = DATA_DIR "/";
    activity.externalDataPath  = DATA_DIR "/";
    activity.obbPath           = DATA_DIR "/obb";
    activity.sdkVersion        = 23;
    activity.instance          = NULL;
    activity.assetManager      = (AAssetManager *)ndk_shim_asset_manager_ptr();
    /* android_app_entry() calls (*vm)->AttachCurrentThread() before
     * android_main(); a NULL vm there is an immediate fault, so hand it the
     * inert JavaVM from ndk_shim.c. */
    activity.vm                = ndk_get_fake_vm();
    activity.clazz             = NULL;

    vita_log("[NDK ] calling ANativeActivity_onCreate()");
    __atomic_store_n(&g_boot02_enabled,1,__ATOMIC_RELEASE);
    on_create(&activity, NULL, 0);
    vita_log("[NDK ] ANativeActivity_onCreate() returned - engine thread is live");
    boot01_mark(BOOT01_PHASE_ACTIVITY_CREATE, "activity_create");
    /* From here the engine thread owns asset loading, so turn the bounded
     * accounting on just before it can start touching files. */

    /* The glue has already built android_app (pipe, thread, looper and the
     * registered pipe fd are all live by the time onCreate returns) and the
     * lifecycle commands are queued into that pipe, so the engine thread
     * cannot miss them no matter when it first polls. MEM-02 waited a fixed
     * 200 ms here for no measured benefit; BOOT-01 records the wait as its own
     * phase so the cost is visible instead of silent. Keep it short: it must
     * only guarantee the engine thread has been scheduled once. */
    /* Verified onCreate condition handshake already publishes the running glue.
     * No fixed sleep is needed; callbacks retain their own acknowledgement waits. */
    boot01_mark(BOOT01_PHASE_ACTIVITY_HANDOFF, "glue_handoff");

    uint64_t lifecycle_start=timing_now_us();
    activity.callbacks->onWindowFocusChanged(&activity, 1);
    vita_log("[BOOT02] lifecycle focus_us=%llu",(unsigned long long)(timing_now_us()-lifecycle_start));
    lifecycle_start=timing_now_us();
    activity.callbacks->onNativeWindowCreated(&activity, ndk_get_window());
    vita_log("[BOOT02] lifecycle window_us=%llu",(unsigned long long)(timing_now_us()-lifecycle_start));
    lifecycle_start=timing_now_us();
    activity.callbacks->onInputQueueCreated(&activity, ndk_get_input_queue());
    vita_log("[BOOT02] lifecycle input_us=%llu",(unsigned long long)(timing_now_us()-lifecycle_start));
    lifecycle_start=timing_now_us();
    activity.callbacks->onConfigurationChanged(&activity);
    activity.callbacks->onStart(&activity);
    activity.callbacks->onResume(&activity);
    vita_log("[BOOT02] lifecycle config_start_resume_us=%llu",(unsigned long long)(timing_now_us()-lifecycle_start));
    vita_log("[NDK ] lifecycle dispatched: window + input queue + START/RESUME");
    boot01_mark(BOOT01_PHASE_LIFECYCLE, "lifecycle_dispatch");
    {
        char f[32]; timing_fmt(timing_age(g_launch_start_us, timing_now_us()), f, sizeof(f));
        vita_log("[TIMING] phase=lifecycle_dispatched elapsed=%s", f);
    }

    {
        SceCtrlData pad;
        int ticks = 0;
        int startup_logged = 0;
        int trans_next_id = 0;

        vita_log("[LOOP] entering main loop (Vita ctrl/touch -> Android events)");
        boot01_mark(BOOT01_PHASE_MAIN_LOOP, "main_loop");
        while (!ndk_exit_requested()) {
            sceCtrlPeekBufferPositive(0, &pad, 1);
            ndk_input_update();
            compat02a_poll();   /* applies/repairs the splice; cheap */

            if (!startup_logged) {
                /* Stage 5 (TIMING-1): the strongest milestone verifiable from
                 * this loader layer - the engine is in its interactive frame
                 * loop with input pumped. Labeled a PROXY: it is NOT proof of
                 * "interactive main menu", which needs an engine menu-state hook
                 * we do not safely have; the user's stopwatch is that ground
                 * truth. Logged once per process. */
                char f[32]; uint64_t age = timing_age(g_launch_start_us, timing_now_us());
                timing_fmt(age, f, sizeof(f));
                vita_log("[TIMING] startup_proxy milestone=engine_interactive_loop elapsed=%s"
                         " definition=first main-loop frame with input pumped"
                         " (interactive menu readiness not separately verified)",
                         f);
                startup_logged = 1;
                boot01_mark(BOOT01_PHASE_ENGINE_READY, "engine_ready_proxy");
                /* Close the startup window exactly once: the phase table and the
                 * asset accounting both stop here, so the reported totals describe
                 * startup rather than the whole session. */
                boot01_report();
            }

            /* Stage 5 (TIMING-2): scene changes are observable as a new music
             * track (the engine re-issues AndroidFD per track/map/shop). This
             * is a PROXY for shop-exit / map-load: it marks that a new scene's
             * music started, not the exact input-accepted instant. */
            {
                int gen = audio_stream_music_generation();
                if (g_music_gen_have && gen != g_music_gen_last) {
                    uint64_t age = timing_age(g_launch_start_us, timing_now_us());
                    char f[32]; timing_fmt(age, f, sizeof(f));
                    vita_log("[TIMING] transition id=%d kind=music_track_change "
                             "at_launch=%s (proxy: new music track started)",
                             trans_next_id++, f);
                }
                g_music_gen_last = gen; g_music_gen_have = 1;
            }

            if (++ticks >= 600) {
                vita_log("[LOOP] alive - engine text 0x%08X", g_mod.text_base);
                bridge_report_progress();
                minz_heap_snapshot(0,0,errno);
                ndk_report_progress();
                audio_report_progress();
                audio_stream_report_progress();
                ticks = 0;
            }
            sceKernelDelayThread(8000);
        }
        vita_log("[LOOP] exit requested");
    }

    /* Engine, producer and mixer threads may still execute engine code or
     * callbacks. Do not run engine destructors beneath those live threads.
     * Process exit reclaims memory/FDs together; graceful unload needs joins. */
    vita_log("[LIFE] process exit: retaining engine mapping until threads terminate");
    sceKernelExitProcess(0);
    return 0;
}
