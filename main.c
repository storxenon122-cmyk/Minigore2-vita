#include <math.h>
/* main.c - Minigore 2: Zombies (PS Vita) loader / logger */
#include <stdio.h>
#include <stdarg.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <errno.h>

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

#define LOG_PATH   "ux0:data/minigore2/log.txt"
#define SO_PATH    "ux0:data/minigore2/libminigore2.so"
#define DATA_DIR   "ux0:data/minigore2"
#define ASSET_ROOT DATA_DIR "/assets"
#define SCR_W      960
#define SCR_H      544
#define SO_LOAD_ADDR 0x91800000   /* change if so_file_load() returns < 0 */

static so_module g_mod;
extern void *android_bridge_lookup(const char *name);

/* ------------------------------------------------------------ vita_log */
/* The engine now runs several threads (android_main, vitaGL GC) and they all
 * log.  Without a lock their lines interleave mid-line ("16:22:4016:22:40") and
 * one thread's sceIoOpen/Write/Close can truncate another's line.  One mutex,
 * created in main() before any shim runs, keeps the log readable. */
static SceUID g_log_lock = -1;
static SceUID g_log_fd = -1;
extern void bridge_report_progress(void);
extern void ndk_report_progress(void);
extern void audio_report_progress(void);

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
    GLboolean fb = vglInitExtended(0x100000, SCR_W, SCR_H, 0x1000000,
                                   SCE_GXM_MULTISAMPLE_2X);
    vita_log("[GL ] vglInitExtended(960x544, 1M pool, 16M thresh, MSAA 2x) -> 0x%X (%s)",
             (unsigned)fb, fb ? "resolution clamped" : "no fallback - normal");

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
        vita_log("[INIT] .init_array[%u/%u] @ 0x%08X",
                 i, m->num_init_array, (unsigned)(uintptr_t)fn);
        fn();
        ++ran;
        /* log AFTER the call too: if the next line is missing, the entry that
         * printed last is the one that never returned. */
        vita_log("[INIT] .init_array[%u/%u] done", i, m->num_init_array);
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
            if (strstr(name, "memset") || strstr(name, "memclr"))
                vita_log("[LINK] RESOLVED %s -> 0x%08X (slot engine+0x%X)",
                         name, (unsigned)fn, (unsigned)rel->r_offset);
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
    engine_ui_touch(active,count,up,releases);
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

    ensure_dir_tree(DATA_DIR "/");
    ensure_dir_tree(LOG_PATH);
    vita_log_lock_init();          /* must exist before any thread logs */

    vita_log("======================================================");
    vita_log("[BOOT] Minigore 2: Zombies - PS Vita port");
    vita_log("[BOOT] Build Tag: v12-stick-centers");
    vita_log("[BOOT] engine .so : %s", SO_PATH);
    vita_log("[BOOT] asset root : %s", ASSET_ROOT);

    load_shader_compiler();
    init_vita_gl();

    ndk_shim_init();
    vita_log("[SHIM] ndk_shim initialised");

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

    /* our own resolver (see link_resolve) instead of so_resolve() */
    link_resolve(&g_mod, shim_tbl, (size_t)shim_n);
    install_input_hooks(&g_mod);
    so_flush_caches(&g_mod);
    vita_log("[LINK] so_flush_caches() done, %d shim entries", shim_n);

    run_init_array(&g_mod);
    vita_log("[LINK] engine .init_array finished");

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
    on_create(&activity, NULL, 0);
    vita_log("[NDK ] ANativeActivity_onCreate() returned - engine thread is live");

    sceKernelDelayThread(200 * 1000);      /* let the glue build its android_app */

    activity.callbacks->onWindowFocusChanged(&activity, 1);
    activity.callbacks->onNativeWindowCreated(&activity, ndk_get_window());
    activity.callbacks->onInputQueueCreated(&activity, ndk_get_input_queue());
    activity.callbacks->onConfigurationChanged(&activity);
    activity.callbacks->onStart(&activity);
    activity.callbacks->onResume(&activity);
    vita_log("[NDK ] lifecycle dispatched: window + input queue + START/RESUME");

    {
        SceCtrlData pad;
        int ticks = 0;

        vita_log("[LOOP] entering main loop (Vita ctrl/touch -> Android events)");
        while (!ndk_exit_requested()) {
            sceCtrlPeekBufferPositive(0, &pad, 1);
            ndk_input_update();

            if (++ticks >= 600) {
                vita_log("[LOOP] alive - engine text 0x%08X", g_mod.text_base);
                bridge_report_progress();
                ndk_report_progress();
                audio_report_progress();
                ticks = 0;
            }
            sceKernelDelayThread(8000);
        }
        vita_log("[LOOP] exit requested");
    }

    so_finalize(&g_mod);
    sceKernelExitProcess(0);
    return 0;
}
