#!/usr/bin/env bash
#
# build_all.sh - Minigore 2: Zombies (PS Vita) one-shot port builder
#
#   ./build_all.sh
#
# 1. validates checked-in sources without regenerating them
# 2. stages existing data/ payload if needed
# 3. builds and fingerprints the VPK; deployment is separate
#
set -euo pipefail

# ----------------------------------------------------------------- config
VITA_IP="192.168.1.189"
VITA_PORT="1337"
REMOTE_DATA="ux0:data/minigore2/"
REMOTE_VPK="ux0:ajans/"
BUILD_DIR="${MINIGORE2_BUILD_DIR:-./build-luna-round2-default}"
BUILD_TAG="${MINIGORE2_BUILD_TAG:-fd32-luna-diag02}"
VPK_NAME="${MINIGORE2_VPK_NAME:-minigore2-fd32-luna-diag02.vpk}"
PROFILE_DIAGNOSTICS="${MINIGORE2_PROFILE_DIAGNOSTICS:-OFF}"
MSAA_2X="${MINIGORE2_MSAA_2X:-ON}"

RED=$'\033[0;31m'; GRN=$'\033[0;32m'; YEL=$'\033[1;33m'; BLU=$'\033[0;34m'; NC=$'\033[0m'
step() { printf "\n%s==>%s %s\n" "$BLU" "$NC" "$*"; }
ok()   { printf "    %s[ OK ]%s %s\n" "$GRN" "$NC" "$*"; }
info() { printf "    %s[INFO]%s %s\n" "$GRN" "$NC" "$*"; }
warn() { printf "    %s[WARN]%s %s\n" "$YEL" "$NC" "$*"; }
die()  { printf "    %s[FAIL]%s %s\n" "$RED" "$NC" "$*" >&2; exit 1; }

HERE="$(cd "$(dirname "$0")" && pwd)"
cd "$HERE" || die "cannot cd to script directory"

NO_DEPLOY=0
while [ "$#" -gt 0 ]; do
    case "$1" in
        --no-deploy) NO_DEPLOY=1 ;;
        --verbose-diagnostics) export MINIGORE2_VERBOSE_DIAGNOSTICS=ON ;;
        --profile-diagnostics) PROFILE_DIAGNOSTICS=ON ;;
        --no-msaa) MSAA_2X=OFF ;;
        --build-dir) [ "$#" -ge 2 ] || die "--build-dir requires a value"; BUILD_DIR="$2"; shift ;;
        --build-tag) [ "$#" -ge 2 ] || die "--build-tag requires a value"; BUILD_TAG="$2"; shift ;;
        --vpk-name) [ "$#" -ge 2 ] || die "--vpk-name requires a value"; VPK_NAME="$2"; shift ;;
        *) die "usage: bash build_all.sh [--no-deploy] [--verbose-diagnostics] [--profile-diagnostics] [--no-msaa] [--build-dir DIR] [--build-tag TAG] [--vpk-name NAME]" ;;
    esac
    shift
done

command -v python3 >/dev/null 2>&1 || die "python3 missing"
python3 preflight.py --compile || die "source pre-flight failed"

# --------------------------------------------------------- 0. sanity check
step "0/8 - environment + inputs"
[ ! -f ./libminigore2.so ] || die "refusing to move the engine binary; stage data/libminigore2.so explicitly"
[ ! -d ./assets ] || die "refusing to move the asset tree; stage data/assets explicitly"

[ -n "${VITASDK:-}" ] || die "VITASDK is not set (e.g. export VITASDK=/usr/local/vitasdk)"
[ -x "$VITASDK/bin/arm-vita-eabi-gcc" ] || warn "arm-vita-eabi-gcc not found under $VITASDK"
command -v cmake >/dev/null 2>&1 || die "cmake missing"
command -v make  >/dev/null 2>&1 || die "make missing"

# ------------------------------------------------- 1. data/ + asset layout
step "1/8 - staging data/ (engine .so + assets/  for ux0:data/minigore2/)"

mkdir -p data

if [ -f ./libminigore2.so ]; then
    mv -f ./libminigore2.so data/libminigore2.so && ok "moved libminigore2.so -> data/"
elif [ -f data/libminigore2.so ]; then
    ok "data/libminigore2.so already staged"
else
    die "libminigore2.so not found next to this script (expected ./libminigore2.so)"
fi

if [ -d ./assets ] && [ ! -d data/assets ]; then
    mv ./assets data/assets && ok "moved assets/ -> data/assets/"
elif [ -d data/assets ]; then
    ok "data/assets/ already staged"
else
    die "assets/ folder not found next to this script (expected ./assets)"
fi

[ -f data/libminigore2.so ]            || die "staging failed: data/libminigore2.so"
[ -d data/assets/Patterns ]            || die "staging failed: data/assets/Patterns/"
[ -d data/assets/Shaders ]             || die "staging failed: data/assets/Shaders/"
[ -d data/assets/Texture2048 ]         || die "staging failed: data/assets/Texture2048/"
[ -d data/assets/Sounds ]              || die "staging failed: data/assets/Sounds/"
ok "payload staged: $(du -sh data | cut -f1)"

# ------------------------------------------------------------ 2. CMakeLists
step "2/8 - validating authoritative CMakeLists.txt"

cat << 'EOF' > /dev/null
cmake_minimum_required(VERSION 3.10)

if(NOT DEFINED CMAKE_TOOLCHAIN_FILE)
    if(DEFINED ENV{VITASDK})
        set(CMAKE_TOOLCHAIN_FILE "$ENV{VITASDK}/share/vita.toolchain.cmake"
            CACHE FILEPATH "toolchain file" FORCE)
    else()
        message(FATAL_ERROR "VITASDK not set (export VITASDK=/usr/local/vitasdk)")
    endif()
endif()

project(minigore2 C)

set(VITA_TARGETID "MINZ00001")
set(VITA_VERSION  "01.03")

include("$ENV{VITASDK}/share/vita.cmake" REQUIRED)

add_executable(minigore2 main.c ndk_shim.c bridge.c opensl_audio.c)

# note: --stack/--heap linker flags are not supported by arm-vita-eabi-ld;
# thread stacks come from the Vita pthread/SELF defaults at runtime.
set_target_properties(minigore2 PROPERTIES
    C_STANDARD 11
)

target_include_directories(minigore2 PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_compile_options(minigore2 PRIVATE -O2 -g -fno-strict-aliasing -Wall -Werror)

target_link_libraries(minigore2
    # order matters for static archives: dependents first, deps after
    vitaGL                  # GLES2 + EGL implementation (C++ -> needs the C++ runtime)
    vitashark               # vitaGL custom shader compiler front-end
    SceGxm_stub             # vitaGL rendering
    SceKernelDmacMgr_stub   # sceDmacMemcpy used by vitaGL
    SceShaccCg_stub         # GLSL -> Cg compiler entry points (needed by vitashark)
    SceShaccCgExt           # sceShaccCgExtEnableExtensions (needed by vitashark)
    taihen_stub_weak        # weak tai* imports used by SceShaccCgExt
                              # (weak so the VPK still boots without a plugin loader)
    SceAppMgr_stub          # sceAppMgrGetBudgetInfo + sceSharedFb* (vitaGL)
    SceCommonDialog_stub    # sceCommonDialogUpdate (vitaGL swap path)
    SceDisplay_stub
    SceAudio_stub
    SceCtrl_stub
    SceTouch_stub
    SceLibKernel_stub       # sceKernel*/sceIo*/sceClibPrintf in this headers revision
    SceKernelThreadMgr_stub # sceKernelDelayThread
    SceSysmem_stub          # sceKernelAllocMemBlock (used by so_util + vitaGL)
    SceSysmodule_stub       # sceSysmoduleLoadModule() - shacccg module
    SceIofilemgr_stub       # sceIo* for engine + asset file access
    mathneon                # matmul4_neon / NEON helpers used by vitaGL
    so_util                 # Android .so loader (Rinnegatamante/so_util)
    stdc++                  # C++ runtime for vitaGL
    supc++                  # __cxa_* / operator new / delete
    kubridge_stub           # ku* - so_util is built with USE_KUBRIDGE
    m
    pthread
    # OpenSL PCM interfaces are implemented in opensl_audio.c.
)

# signature: vita_create_self(target source [opts])
#   target = basename of the generated .self, source = executable target
vita_create_self(minigore2.self minigore2 UNSAFE)

# extra files packed into the vpk, as (local-path dest-in-vpk) pairs
set(VPK_FILES)

# The Cg shader compiler module (libshacccg.suprx) is not part of the VitaSDK
# packages, so it comes from the project dir (fetched from the Vita over FTP)
# or from the toolchain if it happens to be installed there.
set(SHACCCG_SRC "")
if(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/libshacccg.suprx")
    set(SHACCCG_SRC "${CMAKE_CURRENT_SOURCE_DIR}/libshacccg.suprx")
elseif(EXISTS "${VITASDK}/arm-vita-eabi/lib/libshacccg.suprx")
    set(SHACCCG_SRC "${VITASDK}/arm-vita-eabi/lib/libshacccg.suprx")
endif()
if(SHACCCG_SRC)
    list(APPEND VPK_FILES "${SHACCCG_SRC}" libshacccg.suprx)   # -> app0:/libshacccg.suprx
else()
    message(WARNING "libshacccg.suprx not found: GLSL shaders will not compile at runtime")
endif()
if(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/sce_sys")
    list(APPEND VPK_FILES sce_sys sce_sys)     # optional LiveArea assets
endif()

# signature: vita_create_vpk(target titleid eboot [opts])
#   eboot (the .self above) is packed automatically as eboot.bin
vita_create_vpk(minigore2.vpk ${VITA_TARGETID} minigore2.self
    VERSION  ${VITA_VERSION}
    NAME     "Minigore 2: Zombies"
    FILE     ${VPK_FILES}
)
EOF
ok "CMakeLists.txt written"

# ------------------------------------------------------------------- 3. main.c
step "3/8 - preserving authoritative main.c"

cat << 'EOF' > /dev/null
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
    vita_log("[BOOT] Build Tag: fd32-hotfix-test");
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
EOF
ok "main.c written"

# -------------------------------------------------------------- 4. ndk_shim.c
step "4/8 - preserving authoritative ndk_shim.c"

cat << 'EOF' > /dev/null
/* ndk_shim.c - NDK + OpenSL ES emulation for the Minigore 2 Vita port */
#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <stddef.h>
#include <stdarg.h>
#include <string.h>
#include <time.h>
#include <errno.h>
#include <math.h>
#include <wchar.h>
#include <wctype.h>
#include <locale.h>
#include <signal.h>
#include <pthread.h>
#include <stdatomic.h>
#include <sys/stat.h>
#include "third_party/SLES/OpenSLES.h"
#include <sys/types.h>
#include <fcntl.h>
#include <unistd.h>
#include <limits.h>

#include <psp2/kernel/clib.h>
#include <psp2/kernel/threadmgr.h>
#include <psp2/kernel/processmgr.h>
#include <psp2/kernel/sysmem.h>
#include <psp2/io/fcntl.h>
#include <psp2/io/dirent.h>
#include <psp2/ctrl.h>
#include <psp2/touch.h>

#include <so_util.h>

extern void vita_log(const char *fmt, ...) __attribute__((format(printf, 1, 2)));
/* lives in main.c - keeps the engine's logcat out of the abort stub */
extern int forced_android_log_print(int prio, const char *tag, const char *fmt, ...);

extern int forced_android_log_write(int, const char *, const char *);

#define ASSET_ROOT "ux0:data/minigore2/assets"
#define SCR_W      960
#define SCR_H      544

#define ALOOPER_EVENT_INPUT                 1
#define AMOTION_EVENT_ACTION_DOWN           0
#define AMOTION_EVENT_ACTION_UP             1
#define AMOTION_EVENT_ACTION_MOVE           2
#define AMOTION_EVENT_ACTION_CANCEL         3
#define AINPUT_EVENT_TYPE_MOTION            2
#define AINPUT_EVENT_TYPE_KEY               1
#define AINPUT_SOURCE_CLASS_POINTER         0x00000004
#define AINPUT_SOURCE_TOUCHSCREEN           0x00001002   /* bionic value */
#define AINPUT_SOURCE_JOYSTICK              0x01000010   /* bionic value */

static _Atomic int g_exit_requested = 0;

typedef struct AAssetManagerImpl    AAssetManager;
typedef struct AAssetImpl           AAsset;
typedef struct AAssetDirImpl        AAssetDir;
typedef struct ALooperImpl          ALooper;
typedef struct AInputQueueImpl      AInputQueue;
typedef struct AInputEventImpl      AInputEvent;
typedef struct AConfigurationImpl   { int32_t dummy; } AConfiguration;
typedef struct ARect                { int32_t left, top, right, bottom; } ARect;
typedef struct ANativeWindowImpl    { int32_t width, height, format; } ANativeWindow;

/* single front-framebuffer stand-in for ANativeWindow (vitaGL owns the real one) */
static ANativeWindow ndk_window_impl = { SCR_W, SCR_H, 0 };

/* --------------------------------------------------------- assets */
#define AASSET_MODE_UNKNOWN   0
#define AASSET_MODE_RANDOM    1
#define AASSET_MODE_STREAMING 2
#define AASSET_MODE_BUFFER    3

typedef struct {
    FILE    *fp;
    uint8_t *buf;
    size_t   size;
    size_t   pos;
    int      mode;
    char path[512];
} VitaAsset;

typedef struct {
    SceUID     dp;
    SceIoDirent ent;
} VitaDir;

void *ndk_shim_asset_manager_ptr(void) { return (void *)0xA55E7001; }
void *ndk_get_window(void)      { return (void *)&ndk_window_impl; }
void *ndk_get_input_queue(void) { return (void *)0xA55E7002; }
int   ndk_exit_requested(void)  { return g_exit_requested; }

AAsset *AAssetManager_open(AAssetManager *mgr, const char *filename, int mode)
{
    char       path[512];
    VitaAsset *a;
    FILE      *f;
    long       end;

    (void)mgr;
    if (!filename || !*filename) {
        vita_log("[ASSET ERROR] AAssetManager_open() with empty filename");
        return NULL;
    }
    vita_log("[ASSET] Opening: %s (mode %d)", filename, mode);

    int path_len = snprintf(path, sizeof(path), "%s/%s", ASSET_ROOT, filename);
    if (path_len < 0 || (size_t)path_len >= sizeof(path)) return NULL;

    f = fopen(path, "rb");
    if (!f) {
        vita_log("[ASSET ERROR] Not found: %s -> %s", filename, path);
        return NULL;
    }

    a = (VitaAsset *)calloc(1, sizeof(*a));
    if (!a) { fclose(f); return NULL; }

    if (fseek(f, 0, SEEK_END) != 0) { fclose(f); free(a); return NULL; }
    end = ftell(f);
    if (end < 0 || end > INT32_MAX || fseek(f, 0, SEEK_SET) != 0) { fclose(f); free(a); return NULL; }
    a->size = (size_t)end;
    a->pos  = 0;
    a->mode = mode;
    memcpy(a->path, path, (size_t)path_len + 1);

    if (mode == AASSET_MODE_BUFFER) {
        a->buf = (uint8_t *)malloc(a->size ? a->size : 1);
        if (!a->buf) { fclose(f); free(a); return NULL; }
        if (a->size && fread(a->buf, 1, a->size, f) != a->size) {
            vita_log("[ASSET ERROR] short read: %s", filename);
            fclose(f); free(a->buf); free(a); return NULL;
        }
        fclose(f);
    } else {
        a->fp = f;
    }

    vita_log("[ASSET] OK: %s (%u bytes)", filename, (unsigned)a->size);
    return (AAsset *)a;
}

int AAsset_getLength(AAsset *asset)
{
    VitaAsset *a = (VitaAsset *)asset;
    return a ? (int)a->size : -1;
}

const void *AAsset_getBuffer(AAsset *asset)
{
    VitaAsset *a = (VitaAsset *)asset;
    if (!a) return NULL;
    if (a->buf) return a->buf;
    if (!a->fp) return NULL;
    uint8_t *buffer = malloc(a->size ? a->size : 1);
    if (!buffer) return NULL;
    int failed = fseek(a->fp, 0, SEEK_SET) != 0;
    if (!failed && fread(buffer, 1, a->size, a->fp) != a->size) failed = 1;
    if (fseek(a->fp, (long)a->pos, SEEK_SET) != 0) failed = 1;
    if (failed) {
        vita_log("[ASSET ERROR] failed to buffer complete asset");
        free(buffer); return NULL;
    }
    a->buf = buffer;
    return a->buf;
}

int AAsset_read(AAsset *asset, void *buf, size_t count)
{
    VitaAsset *a = (VitaAsset *)asset;
    if (!a || (!buf && count)) return -1;
    if (!count) return 0;
    size_t left = a->size - a->pos;
    if (count > left) count = left;
    if (count > INT_MAX) count = INT_MAX;
    size_t n;
    if (a->buf) { memcpy(buf, a->buf + a->pos, count); n = count; }
    else {
        /* read/seek/getBuffer keep the stream and logical cursor synchronized.
         * Seeking before every read discards stdio read-ahead during Ogg decoding. */
        if (!a->fp) return -1;
        n = fread(buf, 1, count, a->fp);
        if (!n && ferror(a->fp)) return -1;
    }
    a->pos += n;
    return (int)n;
}

int32_t AAsset_seek(AAsset *asset, int32_t off, int whence)
{
    VitaAsset *a = (VitaAsset *)asset;
    if (!a) return -1;
    int64_t base;
    if (whence == SEEK_SET) base = 0;
    else if (whence == SEEK_CUR) base = a->pos;
    else if (whence == SEEK_END) base = a->size;
    else return -1;
    int64_t pos = base + off;
    if (pos < 0 || pos > (int64_t)a->size || pos > INT32_MAX) return -1;
    if (!a->buf && (!a->fp || fseek(a->fp, (long)pos, SEEK_SET))) return -1;
    a->pos = (size_t)pos;
    return (int32_t)pos;
}

void AAsset_close(AAsset *asset)
{
    VitaAsset *a = (VitaAsset *)asset;
    if (!a) return;
    if (a->fp) fclose(a->fp);
    free(a->buf);
    free(a);
}

int AAsset_openFileDescriptor(AAsset *asset, int32_t *start, int32_t *len)
{
    VitaAsset *v = (VitaAsset *)asset;
    /* The original ARM engine passes two 4-byte fields. Never store 8 bytes. */
    if (start) *start = 0;
    if (len) *len = 0;
    if (!v || !v->path[0] || v->size > INT32_MAX) return -1;
    /* Separate open file description: closing AAsset must not invalidate fd.
       Caller owns this descriptor, as with Android AAsset_openFileDescriptor. */
    int fd = open(v->path, O_RDONLY);
    if (fd < 0) return -1;
    if (len) *len = (int32_t)v->size;
    vita_log("[ASSET] FD32 fd=%d len=%u", fd, (unsigned)v->size);
    return fd;
}

AAssetDir *AAssetManager_openDir(AAssetManager *mgr, const char *path)
{
    char      full[512];
    VitaDir  *d;

    (void)mgr;
    d = (VitaDir *)calloc(1, sizeof(*d));
    if (!d) return NULL;

    snprintf(full, sizeof(full), "%s/%s", ASSET_ROOT, path ? path : "");
    vita_log("[ASSET] openDir: %s", full);

    d->dp = sceIoDopen(full);
    if (d->dp < 0) {
        vita_log("[ASSET ERROR] openDir failed: %s (0x%08X)", full, d->dp);
        free(d);
        return NULL;
    }
    return (AAssetDir *)d;
}

const char *AAssetDir_getNextFileName(AAssetDir *asset)
{
    VitaDir *d = (VitaDir *)asset;

    if (!d)
        return NULL;
    /* AAssetDir never reports "." / ".." */
    for (;;) {
        if (sceIoDread(d->dp, &d->ent) <= 0)
            return NULL;
        if (strcmp(d->ent.d_name, ".") != 0 && strcmp(d->ent.d_name, "..") != 0)
            return d->ent.d_name;
    }
}

void AAssetDir_close(AAssetDir *asset)
{
    VitaDir *d = (VitaDir *)asset;

    if (!d) return;
    if (d->dp >= 0) sceIoDclose(d->dp);
    free(d);
}

AAssetManager *AAssetManager_fromJava(void *env, void *thiz)
{
    (void)env; (void)thiz;
    return (AAssetManager *)ndk_shim_asset_manager_ptr();
}

/* --------------------------------------------------- AConfiguration */
AConfiguration *AConfiguration_new(void)
{
    vita_log("[CONFIG] AConfiguration_new()");
    return (AConfiguration *)calloc(1, sizeof(AConfiguration));
}
void AConfiguration_delete(AConfiguration *c)
{
    vita_log("[CONFIG] AConfiguration_delete()");
    free(c);
}
void AConfiguration_fromAssetManager(AConfiguration *c, AAssetManager *m)
{
    vita_log("[CONFIG] AConfiguration_fromAssetManager(mgr=0x%08X)", (unsigned)(uintptr_t)m);
    (void)c;
}
/* Android ABI: two arguments, void return, exactly TWO output bytes.
 * native_app_glue uses char lang[2]/country[2]; no NUL may be appended.
 * Never read r2 as a length: the caller has supplied only r0 and r1. */
void AConfiguration_getLanguage(AConfiguration *c, char *out)
{
    static int logged = 0;
    (void)c;
    if (!logged) { logged = 1; vita_log("[CONFIG] getLanguage() -> en"); }
    if (!out)
        return;
    out[0] = 'e';
    out[1] = 'n';
}
void AConfiguration_getCountry(AConfiguration *c, char *out)
{
    (void)c;
    if (!out)
        return;
    out[0] = 'U';
    out[1] = 'S';
}
int AConfiguration_getSdkVersion(const AConfiguration *c) { (void)c; return 23; }

/* ------------------------------ looper + input queue state */
#define LOOPER_MAX_FDS 16
typedef struct { int used; int fd; int ident; void *cb; void *data; } LooperReg;
static LooperReg g_looper_fd[LOOPER_MAX_FDS];

#define IQ_MAX 4
typedef struct { int used; void *queue; int ident; void *data; } IqReg;
static IqReg g_iq[IQ_MAX];

#define MAX_PTR 8
#define EVQ     64
typedef struct {
    int     type;
    int32_t action;
    int32_t device_id;
    int32_t source;
    int32_t flags;
    int32_t meta;
    int32_t key_code;
    int32_t nptr;
    float   x[MAX_PTR];
    float   y[MAX_PTR];
    int32_t id[MAX_PTR];
} VitaInputEvent;

static VitaInputEvent g_ev[EVQ];
static _Atomic int    g_ev_head = 0, g_ev_tail = 0;
static VitaInputEvent *g_cur = NULL;
/* Consumer-thread state. The engine folds all pending events into one touch
 * state before updating gameplay; never erase DOWN/UP with a later snapshot. */
static int g_input_delivered;
void ndk_input_frame_complete(void) { g_input_delivered = 0; }
static int input_ready(void) {
    return !g_input_delivered && g_ev_head != g_ev_tail;
}

static int pipe_has_data(void);

/* ------------------------------------------------------------ ALooper */
ALooper *ALooper_prepare(int opts)
{
    vita_log("[LOOPER] ALooper_prepare(opts=0x%X)", opts);
    return (ALooper *)0xA55E1000;
}
ALooper *ALooper_forThread(void) { return (ALooper *)0xA55E1000; }
void ALooper_acquire(ALooper *looper) { (void)looper; }
void ALooper_release(ALooper *looper) { (void)looper; }

int ALooper_addFd(ALooper *looper, int fd, int ident, int events,
                  void (*callback)(int, int, void *), void *data)
{
    int i;
    vita_log("[LOOPER] addFd(fd=%d, ident=%d, events=%d, cb=0x%08X, data=0x%08X)",
             fd, ident, events, (unsigned)(uintptr_t)callback, (unsigned)(uintptr_t)data);
    for (i = 0; i < LOOPER_MAX_FDS; ++i) {
        if (!g_looper_fd[i].used) {
            g_looper_fd[i].used = 1;
            g_looper_fd[i].fd = fd;
            g_looper_fd[i].ident = ident;
            g_looper_fd[i].cb = (void *)callback;
            g_looper_fd[i].data = data;
            return 1;
        }
    }
    return -1;
}

int ALooper_removeFd(ALooper *looper, int fd)
{
    int i;
    (void)looper;
    for (i = 0; i < LOOPER_MAX_FDS; ++i)
        if (g_looper_fd[i].used && g_looper_fd[i].fd == fd) { g_looper_fd[i].used = 0; return 1; }
    return -1;
}

static LooperReg *find_ident(int ident)
{
    int i;
    for (i = 0; i < LOOPER_MAX_FDS; ++i)
        if (g_looper_fd[i].used && g_looper_fd[i].ident == ident)
            return &g_looper_fd[i];
    return NULL;
}

#define LOOPER_ID_MAIN  1
#define LOOPER_ID_INPUT 2

/* NDK ALooper poll results (android/looper.h) */
#define ALOOPER_POLL_WAKE     (-1)
#define ALOOPER_POLL_CALLBACK (-2)
#define ALOOPER_POLL_TIMEOUT  (-3)
#define ALOOPER_POLL_ERROR    (-4)

/* NOTE: the NDK prototype is
 *   int ALooper_pollAll(int timeoutMillis, int* outFd, int* outEvents,
 *                       void** outData);
 * i.e. FOUR arguments.  An earlier revision declared a fifth `out_callback`
 * parameter and CALLED it when non-zero.  The engine passes only four, so that
 * fifth slot held whatever happened to be on the stack and we branched to a
 * random address.  Keep this signature exactly four arguments wide.
 *
 * The return value on "nothing to report" must be ALOOPER_POLL_TIMEOUT (-3).
 * android_app_entry() loops with `while (ALooper_pollAll(0, ...) >= 0)`, so
 * returning 0 kept that inner loop spinning forever and the frame was never
 * rendered. */
static _Atomic unsigned diag_polls,diag_input_get,diag_input_finish;
int ALooper_pollAll(int timeout_ms, int *out_fd, int *out_events, void **out_data)
{
    LooperReg *reg;
    ++diag_polls;

    if (ndk_exit_requested())
        return ALOOPER_POLL_WAKE;

    if (pipe_has_data()) {
        reg = find_ident(LOOPER_ID_MAIN);
        if (reg) {
            if (out_fd)     *out_fd = reg->fd;
            if (out_events) *out_events = ALOOPER_EVENT_INPUT;
            if (out_data)   *out_data = reg->data;
            return reg->ident;
        }
    }

    if (input_ready()) {
        int i;
        for (i = 0; i < IQ_MAX; ++i) {
            if (g_iq[i].used) {
                if (out_fd)     *out_fd = 3;
                if (out_events) *out_events = ALOOPER_EVENT_INPUT;
                if (out_data)   *out_data = g_iq[i].data;
                return g_iq[i].ident;
            }
        }
    }

    if (timeout_ms != 0 && !g_input_delivered) {
        if (timeout_ms < 0) {
            while (!pipe_has_data() && g_ev_head == g_ev_tail && !ndk_exit_requested())
                sceKernelDelayThread(2000);
            return ALooper_pollAll(0, out_fd, out_events, out_data);
        }
        /* Wake promptly on arriving work and avoid signed millisecond overflow. */
        int remaining=timeout_ms;
        while(remaining>0 && !pipe_has_data() && g_ev_head==g_ev_tail && !ndk_exit_requested()) {
            int slice=remaining>2 ? 2 : remaining;
            sceKernelDelayThread((unsigned)slice*1000);remaining-=slice;
        }
        return ALooper_pollAll(0, out_fd, out_events, out_data);
    }

    if (out_fd)     *out_fd = -1;
    if (out_events) *out_events = 0;
    if (out_data)   *out_data = NULL;
    return ALOOPER_POLL_TIMEOUT;
}

int ALooper_pollOnce(int timeout_ms, int *out_fd, int *out_events, void **out_data)
{
    return ALooper_pollAll(timeout_ms, out_fd, out_events, out_data);
}

/* ------------------------------------------------------- AInputQueue */
/* bionic order: (queue, looper, ident, callback, data) */
int AInputQueue_attachLooper(AInputQueue *queue, ALooper *looper, int ident,
                             void (*callback)(int, int, void *), void *data)
{
    int i;
    (void)looper; (void)callback;
    for (i = 0; i < IQ_MAX; ++i) {
        if (!g_iq[i].used) {
            g_iq[i].used = 1;
            g_iq[i].queue = (void *)queue;
            g_iq[i].ident = ident;
            g_iq[i].data = data;
            vita_log("[INPUT] attachLooper(queue=0x%08X, ident=%d, data=0x%08X)",
                     (unsigned)(uintptr_t)queue, ident, (unsigned)(uintptr_t)data);
            return 0;
        }
    }
    return -1;
}

/* bionic: void AInputQueue_detachLooper(AInputQueue* queue) - ONE argument */
void AInputQueue_detachLooper(AInputQueue *queue)
{
    int i;
    for (i = 0; i < IQ_MAX; ++i)
        if (g_iq[i].used && g_iq[i].queue == (void *)queue) { g_iq[i].used = 0; return; }
}

extern void ndk_prepare_input_coordinates(void);
extern void ndk_map_stick_coordinates(int slot,float *x,float *y);
int AInputQueue_getEvent(AInputQueue *queue, AInputEvent **out)
{
    (void)queue;
    if (!input_ready() || !out)
        return -1;
    /* Drop only superseded MOVE snapshots, never a pointer transition.
     * Producer cannot overwrite these slots until we publish the new tail. */
    int tail=g_ev_tail, head=g_ev_head;
    if (g_ev[tail].action == AMOTION_EVENT_ACTION_MOVE) {
        int next=(tail+1)%EVQ;
        while(next!=head && g_ev[next].action==AMOTION_EVENT_ACTION_MOVE) {
            tail=next;next=(tail+1)%EVQ;
        }
        g_ev_tail=tail;
    }
    ndk_prepare_input_coordinates();
    g_input_delivered=1;
    ++diag_input_get;
    g_cur = &g_ev[g_ev_tail];
    for(int i=0;i<g_cur->nptr;++i)
        if(g_cur->id[i]<2)ndk_map_stick_coordinates(g_cur->id[i],&g_cur->x[i],&g_cur->y[i]);
    *out = (AInputEvent *)g_cur;
    unsigned seq=diag_input_get;
    if(seq<=32 || seq%256==0)
        vita_log("[INPUT EVENT] seq=%u action=%d source=0x%X pointers=%d first_id=%d x=%d y=%d",
            seq,g_cur->action,(unsigned)g_cur->source,g_cur->nptr,g_cur->id[0],(int)g_cur->x[0],(int)g_cur->y[0]);
    return 0;
}

int AInputQueue_preDispatchEvent(AInputQueue *q, AInputEvent *e) { (void)q; (void)e; return 0; }

/* bionic: void AInputQueue_finishEvent(AInputQueue*, AInputEvent*, int) */
void AInputQueue_finishEvent(AInputQueue *queue, AInputEvent *e, int handled)
{
    (void)queue; (void)e; (void)handled;
    if (g_ev_head != g_ev_tail) {
        ++diag_input_finish;
        g_ev_tail = (g_ev_tail + 1) % EVQ;
        g_cur = NULL;
    }
}

int AInputQueue_hasEvents(AInputQueue *q)
{
    (void)q;
    return input_ready();
}

/* ------------------------------------------------ InputEvent accessors */
int32_t AInputEvent_getType(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->type : 0; }
int32_t AInputEvent_getDeviceId(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->device_id : 0; }
int32_t AInputEvent_getSource(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->source : 0; }
int32_t AMotionEvent_getAction(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->action : 0; }
int32_t AMotionEvent_getFlags(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->flags : 0; }
int32_t AMotionEvent_getMetaState(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->meta : 0; }
size_t  AMotionEvent_getHistorySize(const AInputEvent *e) { (void)e; return 0; }
float __attribute__((pcs("aapcs"))) AMotionEvent_getHistoricalX(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h; return 0.0f; }
float __attribute__((pcs("aapcs"))) AMotionEvent_getHistoricalY(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h; return 0.0f; }
float __attribute__((pcs("aapcs"))) AMotionEvent_getX(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || p >= (size_t)v->nptr) return 0.0f;
    return v->x[p];
}
float __attribute__((pcs("aapcs"))) AMotionEvent_getY(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || p >= (size_t)v->nptr) return 0.0f;
    return v->y[p];
}
int32_t AMotionEvent_getPointerCount(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->nptr : 0; }
int32_t AMotionEvent_getPointerId(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || p >= (size_t)v->nptr) return 0;
    return v->id[p];
}
int32_t AKeyEvent_getAction(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->action : 0; }
int32_t AKeyEvent_getFlags(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->flags : 0; }
int32_t AKeyEvent_getKeyCode(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->key_code : 0; }
int32_t AKeyEvent_getMetaState(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->meta : 0; }

/* ---------------------------------------------- ANativeWindow / activity */
int32_t ANativeWindow_getWidth(const ANativeWindow *w)  { (void)w; return SCR_W; }
int32_t ANativeWindow_getHeight(const ANativeWindow *w) { (void)w; return SCR_H; }
int32_t ANativeWindow_getFormat(const ANativeWindow *w) { (void)w; return 1; }
int32_t ANativeWindow_setBuffersGeometry(ANativeWindow *w, int32_t width, int32_t height, int32_t fmt)
{
    vita_log("[ANW ] setBuffersGeometry(%dx%d, fmt=%d) ignored - vitaGL owns the framebuffer",
             width, height, fmt);
    (void)w;
    return 0;
}
void ANativeWindow_acquire(ANativeWindow *w) { (void)w; }
void ANativeWindow_release(ANativeWindow *w) { (void)w; }

void ANativeActivity_finish(void *activity)
{
    vita_log("[ACT ] ANativeActivity_finish() -> exit requested");
    (void)activity;
    g_exit_requested = 1;
}
int ANativeActivity_setWindowFlags(void *a, uint32_t add, uint32_t clear)
{
    vita_log("[ACT ] setWindowFlags(add=0x%X, clear=0x%X)", add, clear);
    (void)a;
    return 0;
}
void ANativeActivity_showSoftInput(void *a, uint32_t flags)
{ vita_log("[ACT ] showSoftInput(0x%X)", flags); (void)a; }
void ANativeActivity_hideSoftInput(void *a, uint32_t flags)
{ vita_log("[ACT ] hideSoftInput(0x%X)", flags); (void)a; }

/* ================================ native_app_glue msgpipe emulation */
typedef struct VitaPipe {
    int used, refs, read_fd, write_fd;
    _Atomic int read_open, write_open, head, tail;
    uint8_t buf[8192];
    SceUID mutex, cond;
} VitaPipe;
#define PIPE_MAX 8
#define PIPE_FD_BASE 0x40000000
static VitaPipe g_pipe[PIPE_MAX];
static int g_pipe_next_fd=PIPE_FD_BASE;
static atomic_flag pipe_gate=ATOMIC_FLAG_INIT;
static void pipe_registry_lock(void) {
    while(atomic_flag_test_and_set_explicit(&pipe_gate,memory_order_acquire)) sceKernelDelayThread(1000);
}
static void pipe_registry_unlock(void) { atomic_flag_clear_explicit(&pipe_gate,memory_order_release); }
/* References keep a closed slot from being reused while a reader wakes. */
static VitaPipe *pipe_acquire(int fd) {
    VitaPipe *p=NULL;
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX;++i) if(g_pipe[i].used && (g_pipe[i].read_fd==fd || g_pipe[i].write_fd==fd)) {
        p=&g_pipe[i];++p->refs;break;
    }
    pipe_registry_unlock();return p;
}
static void pipe_release(VitaPipe *p) {
    pipe_registry_lock();
    if(--p->refs==0 && !p->read_open && !p->write_open)p->used=0;
    pipe_registry_unlock();
}
int shim_pipe(int fds[2]) {
    if(!fds){errno=EFAULT;return -1;}
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX && g_pipe_next_fd<INT_MAX-1;++i) if(!g_pipe[i].used) {
        VitaPipe *p=&g_pipe[i];
        if(!p->mutex) {
            SceUID mutex=sceKernelCreateMutex("pipe_m",0,0,NULL);
            if(mutex<0){pipe_registry_unlock();errno=ENOMEM;return -1;}
            SceUID cond=sceKernelCreateCond("pipe_c",0,mutex,NULL);
            if(cond<0){sceKernelDeleteMutex(mutex);pipe_registry_unlock();errno=ENOMEM;return -1;}
            p->mutex=mutex;p->cond=cond;
        }
        p->used=1;p->refs=0;p->head=0;p->tail=0;p->read_open=1;p->write_open=1;
        fds[0]=p->read_fd=g_pipe_next_fd++;fds[1]=p->write_fd=g_pipe_next_fd++;
        pipe_registry_unlock();
        vita_log("[PIPE] pipe() -> read=%d write=%d",fds[0],fds[1]);return 0;
    }
    pipe_registry_unlock();errno=EMFILE;return -1;
}
static int pipe_has_data(void) {
    int ready=0;
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX;++i) if(g_pipe[i].used && g_pipe[i].read_open &&
        (g_pipe[i].head!=g_pipe[i].tail || !g_pipe[i].write_open))ready=1;
    pipe_registry_unlock();return ready;
}
ssize_t shim_read(int fd, void *buf, size_t n) {
    if(fd<PIPE_FD_BASE)return read(fd,buf,n);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    ssize_t result=0;
    sceKernelLockMutex(p->mutex,1,NULL);
    if(fd!=p->read_fd || !p->read_open){errno=EBADF;result=-1;}
    else if((!buf && n) || n>INT32_MAX){errno=EINVAL;result=-1;}
    else if(n) {
        while(p->head==p->tail && p->write_open && p->read_open)sceKernelWaitCond(p->cond,NULL);
        if(!p->read_open){errno=EBADF;result=-1;}
        else while(n && p->head!=p->tail) {
            ((uint8_t *)buf)[result++]=p->buf[p->tail];
            p->tail=(p->tail+1)%sizeof(p->buf);--n;
        }
    }
    sceKernelSignalCondAll(p->cond);
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
ssize_t shim_write(int fd, const void *buf, size_t n) {
    if(fd<PIPE_FD_BASE)return write(fd,buf,n);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    ssize_t result=0;
    sceKernelLockMutex(p->mutex,1,NULL);
    if(fd!=p->write_fd || !p->write_open){errno=EBADF;result=-1;}
    else if((!buf && n) || n>INT32_MAX){errno=EINVAL;result=-1;}
    else while(n) {
        while((p->head+1)%sizeof(p->buf)==p->tail && p->read_open && p->write_open)sceKernelWaitCond(p->cond,NULL);
        if(!p->read_open || !p->write_open){errno=!p->read_open?EPIPE:EBADF;if(!result)result=-1;break;}
        p->buf[p->head]=((const uint8_t *)buf)[result++];p->head=(p->head+1)%sizeof(p->buf);--n;
        sceKernelSignalCondAll(p->cond);
    }
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
int shim_close(int fd) {
    if(fd<PIPE_FD_BASE)return close(fd);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    sceKernelLockMutex(p->mutex,1,NULL);
    _Atomic int *open=fd==p->read_fd ? &p->read_open : &p->write_open;
    int result=*open ? 0 : -1;
    *open=0;
    if(result)errno=EBADF;
    sceKernelSignalCondAll(p->cond);
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
FILE *shim_fdopen(int fd, const char *mode) {
    if(fd>=PIPE_FD_BASE){errno=ENOTSUP;return NULL;}
    return fdopen(fd,mode);
}

/* ----------------------------------------------------- bionic leftovers */
/* ---- bionic ctype / case tables --------------------------------------
 * bionic exports three *pointer* objects:
 *     extern const char*  _ctype_;
 *     extern const short* _tolower_tab_;
 *     extern const short* _toupper_tab_;
 * each pointing one element past the start of a [1 + 256] table, so that the
 * -1 (EOF) index is valid: the flags for character c live at table[c + 1].
 * Code compiled against bionic therefore does a double indirection
 * (`ldr r3,[got]; ldr r3,[r3]; ldrb r0,[r3, c]`).  An earlier revision
 * exported the table *itself* under those names, so the engine loaded
 * 0x01010101 (four flag bytes) as a pointer and dereferenced it. */
#define CT_U 0x01   /* upper   */
#define CT_L 0x02   /* lower   */
#define CT_D 0x04   /* digit   */
#define CT_S 0x08   /* space   */
#define CT_P 0x10   /* punct   */
#define CT_C 0x20   /* control */
#define CT_X 0x40   /* xdigit  */
#define CT_B 0x80   /* blank   */

static char  g_ctype_tbl[1 + 256];
static short g_tolower_tbl[1 + 256];
static short g_toupper_tbl[1 + 256];

static const char  *g_ctype_sym   = &g_ctype_tbl[1];
static const short *g_tolower_sym = &g_tolower_tbl[1];
static const short *g_toupper_sym = &g_toupper_tbl[1];

static uint8_t   g_sF[256];          /* fake bionic FILE[3] backing store */
static uintptr_t g_guard = (uintptr_t)0x9E3779B9U;   /* golden-ratio hash seed (32-bit) */

int         *shim_errno(void)  { return &errno; }
void         shim_stack_chk_fail(void)
{
    vita_log("[SEC ] __stack_chk_fail - stack smashing detected");
    for (;;) sceKernelDelayThread(1000000);
}
/* C++ static-destructor registration.
 *
 * 113 of the engine's 158 .init_array constructors call this to register a
 * dtor for a global.  We discard every registration on purpose: the process
 * is torn down by sceKernelExitProcess(), so running dtors buys nothing, and
 * never *calling* fn means a bad pointer can never fault here.
 * Returning 0 (success) is what libc++abi's __cxa_atexit() expects.
 *
 * The first few calls are logged so the debug log PROVES this path is live
 * and returning safely, rather than us assuming it - if the log stops right
 * after a "[CXX]" line, the dying ctor is then unambiguous.
 * Signature matches bionic: int __cxa_atexit(void (*)(void*), void*, void*)
 */
int  shim_cxa_atexit(void (*fn)(void *), void *arg, void *dso)
{
    static unsigned calls = 0;
    if (calls < 6 || (calls % 50) == 0)
        vita_log("[CXX ] __cxa_atexit #%u func=0x%08X arg=0x%08X dso=0x%08X -> discarded (no-op)",
                 calls, (unsigned)(uintptr_t)fn,
                 (unsigned)(uintptr_t)arg, (unsigned)(uintptr_t)dso);
    ++calls;
    (void)fn; (void)arg; (void)dso;
    return 0;                                   /* 0 == registered OK */
}
/* bionic: void __cxa_finalize(void *dso).  Nothing is ever registered, so
 * this is a no-op; the extra arg is accepted for ABI correctness and ignored. */
void shim_cxa_finalize(void *dso)
{
    vita_log("[CXX ] __cxa_finalize(dso=0x%08X) - registry empty, no-op",
             (unsigned)(uintptr_t)dso);
}
void *shim_unwind_findexidx(void *pc, void *len)
{ (void)pc; if (len) *(size_t *)len = 0; return NULL; }
void shim_block_begin(void) {}
void shim_block_end(void) {}
void shim_exit(int code)
{
    vita_log("[SYS ] exit(%d) requested", code);
    sceKernelExitProcess(0);
}
void shim_abort(void)
{
    vita_log("[SYS ] abort() requested");
    sceKernelExitProcess(0);
}
/* newlib ships memalign() in libc.a but does not declare it in its headers */
extern void *memalign(size_t alignment, size_t size);

static unsigned g_memalign_logs;

/* Zeroed memalign payload plus a small diagnostic cushion. There is no
 * retained allocation pointer, hash-table repair, or scan of freed memory.
 * malloc/calloc/realloc retain their normal allocation sizes. */
#define MEMALIGN_SLACK 0x1000u
#define MEMALIGN_MAX (0x02000000)        /* 32 MB sanity ceiling */

void *shim_memalign(size_t align, size_t n)
{
    void *p;
    size_t a = align ? align : 16;

    if (n > MEMALIGN_MAX) {
        vita_log("[MEM ] memalign(align=0x%X, size=0x%08X) rejected",
                 (unsigned)a, (unsigned)n);
        errno = ENOMEM;
        return NULL;
    }
    if (n == 0)
        n = 1;

    if ((a & (a - 1)) != 0 || a < sizeof(void *)) {
        errno = EINVAL;
        return NULL;
    }
    p = memalign(a, n + MEMALIGN_SLACK);
    if (!p) {
        vita_log("[MEM ] memalign(align=0x%X, size=0x%X) -> NULL",
                 (unsigned)a, (unsigned)n);
        return NULL;
    }
    /* Android's memalign does not zero.  We do, so that a missing engine
     * initialisation shows up as a clean 0 instead of heap garbage. */
    memset(p, 0, n + MEMALIGN_SLACK);

    unsigned sequence = __sync_add_and_fetch(&g_memalign_logs, 1);
    if (sequence <= 32 || (sequence % 256) == 0)
        vita_log("[MEM ] memalign(align=0x%X, size=0x%X) -> 0x%08X",
                 (unsigned)a, (unsigned)n, (unsigned)(uintptr_t)p);
    return p;
}

/* malloc/calloc/realloc: exact sizes.  malloc/calloc are zeroed (cheap
 * insurance against uninitialised engine reads); realloc keeps the old bytes
 * exactly like newlib's realloc does. */
static void *shim_malloc(size_t n)
{
    void *p;

    if (n == 0)
        n = 1;
    if (n > MEMALIGN_MAX) {
        errno = ENOMEM;
        return NULL;
    }

    p = malloc(n);
    if (!p)
        return NULL;
    memset(p, 0, n);
    return p;
}

static void *shim_calloc(size_t nmemb, size_t size)
{
    void *p;

    if (nmemb == 0 || size == 0)
        return shim_malloc(1);
    if (nmemb > MEMALIGN_MAX / size) { errno = ENOMEM; return NULL; }                        /* size_t overflow */
    p = malloc(nmemb * size);
    if (!p)
        return NULL;
    memset(p, 0, nmemb * size);
    return p;
}

static void *shim_realloc(void *ptr, size_t n)
{
    void *p;

    if (!ptr)
        return shim_malloc(n);
    if (n == 0) {
        free(ptr);
        return NULL;
    }
    if (n > MEMALIGN_MAX) {
        errno = ENOMEM;
        return NULL;
    }

    p = realloc(ptr, n);
    if (!p)
        return NULL;
    return p;                               /* contents preserved by realloc */
}

/* ----------------------------------------------------- pthread_create
 * The engine's native_app_glue calls
 *     pthread_attr_init(&attr);            // bionic/pthread_attr_t, 24 bytes
 *     pthread_attr_setdetachstate(...);
 *     pthread_create(&t, &attr, fn, arg);
 * The VitaSDK's pthread is PTE, where pthread_attr_t is a *pointer* to a
 * 0x1C-byte struct; pthread_attr_init() allocates it and leaves the stack
 * size field (offset 8) at 0.  PTE's pthread_create() then calls
 * pte_osThreadCreate(stackSize = 0) and the kernel gives the thread the
 * absolute minimum 0x1000-byte stack.  The thread control block placement in
 * pte_threadStart() does not survive that, so the bootstrap branched into
 * garbage:
 *   dump: thread "pthread" status 0x4005010D, stack 0x811D3000-0x811D4000
 *         (4 KB), PC 0x810FB9F0 (eboot .bss), LR 0x81110F3E, r0 0x71BE087D.
 * Inspect attributes using the public PTE API; never depend on private offsets.
 */
#define PTE_STACK_MIN     0x8000
#define PTE_STACK_DEFAULT 0x40000

int shim_pthread_create(pthread_t *tid, const pthread_attr_t *attr,
                        void *(*fn)(void *), void *arg)
{
    pthread_attr_t own;
    size_t sz = 0;
    int r;
    if (!tid || !fn) return EINVAL;
    if (attr) {
        r = pthread_attr_getstacksize(attr, &sz);
        if (r) return r;
        if (sz >= PTE_STACK_MIN) return pthread_create(tid, attr, fn, arg);
    }
    r = pthread_attr_init(&own);
    if (r) return r;
    if (attr) {
        int detach;
        r = pthread_attr_getdetachstate(attr, &detach);
        if (!r) r = pthread_attr_setdetachstate(&own, detach);
        pthread_attr_t borrowed = *attr;
        int policy;
        struct sched_param param;
        if (!r) r = pthread_attr_getschedpolicy(&borrowed, &policy);
        if (!r) r = pthread_attr_setschedpolicy(&own, policy);
        if (!r) r = pthread_attr_getschedparam(attr, &param);
        if (!r) r = pthread_attr_setschedparam(&own, &param);
        int inherit;
        if (!r) r = pthread_attr_getinheritsched(&borrowed, &inherit);
        if (!r) r = pthread_attr_setinheritsched(&own, inherit);
    }
    if (!r) r = pthread_attr_setstacksize(&own, PTE_STACK_DEFAULT);
    if (!r) r = pthread_create(tid, &own, fn, arg);
    pthread_attr_destroy(&own);
    vita_log("[PTH ] pthread_create stack=0x%X result=%d", PTE_STACK_DEFAULT, r);
    return r;
}

/* bionic static synchronization initializers are integers, not PTE pointers. */
_Static_assert(sizeof(pthread_mutex_t)==4 && sizeof(pthread_cond_t)==4, "PTE handles must fit Android words");
static atomic_flag sync_init_gate = ATOMIC_FLAG_INIT;
static void sync_init_lock(void) {
    while(atomic_flag_test_and_set_explicit(&sync_init_gate,memory_order_acquire)) sceKernelDelayThread(1000);
}
static void sync_init_unlock(void) { atomic_flag_clear_explicit(&sync_init_gate,memory_order_release); }
static int ensure_mutex(pthread_mutex_t *mutex) {
    if(!mutex) return EINVAL;
    sync_init_lock();
    uintptr_t value=(uintptr_t)*mutex;
    int r=0;
    if(value==0 || value==0x4000 || value==0x8000) {
        pthread_mutexattr_t attr;
        r=pthread_mutexattr_init(&attr);
        if(!r) {
            int type=value==0x4000 ? PTHREAD_MUTEX_RECURSIVE : value==0x8000 ? PTHREAD_MUTEX_ERRORCHECK : PTHREAD_MUTEX_NORMAL;
            r=pthread_mutexattr_settype(&attr,type);
            if(!r) r=pthread_mutex_init(mutex,&attr);
            pthread_mutexattr_destroy(&attr);
        }
    } else if(value<0x10000) r=ENOTSUP;
    sync_init_unlock(); return r;
}
int shim_pthread_mutex_lock(pthread_mutex_t *mutex) { int r=ensure_mutex(mutex); return r ? r : pthread_mutex_lock(mutex); }
int shim_pthread_mutex_unlock(pthread_mutex_t *mutex) { int r=ensure_mutex(mutex); return r ? r : pthread_mutex_unlock(mutex); }
static int ensure_cond(pthread_cond_t *cond) {
    if(!cond) return EINVAL;
    sync_init_lock();
    int r=*cond ? 0 : pthread_cond_init(cond,NULL);
    sync_init_unlock(); return r;
}
int shim_pthread_cond_wait(pthread_cond_t *cond,pthread_mutex_t *mutex) {
    int r=ensure_cond(cond);
    if(!r) r=ensure_mutex(mutex);
    return r ? r : pthread_cond_wait(cond,mutex);
}
int shim_pthread_cond_broadcast(pthread_cond_t *cond) { int r=ensure_cond(cond); return r ? r : pthread_cond_broadcast(cond); }

/* bionic pthread_once_t is one 32-bit word. PTE accesses three words. */
int shim_pthread_once(int *control, void (*init)(void))
{
    if (!control || !init) return EINVAL;
    int expected=0;
    if (__atomic_compare_exchange_n(control,&expected,1,0,__ATOMIC_ACQUIRE,__ATOMIC_ACQUIRE)) {
        init();
        __atomic_store_n(control,2,__ATOMIC_RELEASE);
    } else {
        while (__atomic_load_n(control,__ATOMIC_ACQUIRE)!=2) sceKernelDelayThread(1000);
    }
    return 0;
}

/* ------------------------------------------------ fake JavaVM / JNIEnv
 * android_app_entry() attaches its thread to the Java VM before calling
 * android_main().  There is no Java on the Vita, so activity->vm must point
 * at a JavaVM that answers AttachCurrentThread() with a harmless JNIEnv
 * instead of faulting on a NULL dereference.
 */
#define JNI_OK          0
#define JNI_TABLE_SIZE  240

/* g_java_vm / g_jni_env hold the *values* that the engine's JavaVM* / JNIEnv*
 * point at, which is exactly what the JNI macros dereference. */
static uintptr_t g_jni_iface[4 + JNI_TABLE_SIZE];
static uintptr_t g_jni_invoke[3 + 5];
static void     *g_java_vm;
static void     *g_jni_env;

static uintptr_t jni_stub(void) { return 0; }

static int jni_AttachCurrentThread(void *vm, void **penv, void *args)
{
    vita_log("[JNI ] AttachCurrentThread(vm=0x%08X) -> dummy env",
             (unsigned)(uintptr_t)vm);
    (void)args;
    if (penv) *penv = &g_jni_env;
    return JNI_OK;
}
static int jni_DetachCurrentThread(void *vm)
{
    vita_log("[JNI ] DetachCurrentThread()");
    (void)vm;
    return JNI_OK;
}
static int jni_GetEnv(void *vm, void **penv, int version)
{
    (void)vm; (void)version;
    if (penv) *penv = &g_jni_env;
    return JNI_OK;
}
static int jni_DestroyJavaVM(void *vm) { (void)vm; return JNI_OK; }
static int jni_AttachCurrentThreadAsDaemon(void *vm, void **penv, void *args)
{ return jni_AttachCurrentThread(vm, penv, args); }

static void ndk_init_fake_jni(void)
{
    int i;

    /* JNINativeInterface_: 4 reserved slots, then the function table. */
    for (i = 0; i < 4; ++i)
        g_jni_iface[i] = 0;
    for (i = 0; i < JNI_TABLE_SIZE; ++i)
        g_jni_iface[4 + i] = (uintptr_t)&jni_stub;

    /* JNIInvokeInterface_: 3 reserved slots, then Destroy / Attach / Detach /
     * GetEnv / AttachAsDaemon. */
    for (i = 0; i < 3; ++i)
        g_jni_invoke[i] = 0;
    g_jni_invoke[3] = (uintptr_t)&jni_DestroyJavaVM;
    g_jni_invoke[4] = (uintptr_t)&jni_AttachCurrentThread;
    g_jni_invoke[5] = (uintptr_t)&jni_DetachCurrentThread;
    g_jni_invoke[6] = (uintptr_t)&jni_GetEnv;
    g_jni_invoke[7] = (uintptr_t)&jni_AttachCurrentThreadAsDaemon;

    g_java_vm = (void *)&g_jni_invoke;   /* JavaVM value */
    g_jni_env = (void *)&g_jni_iface;    /* JNIEnv value  */
}

/* main.c stores this in ANativeActivity.vm */
void *ndk_get_fake_vm(void) { return (void *)&g_java_vm; }

/* POSIX 48-bit LCG: seed=(uint32(seed)<<16)|0x330e, return state>>17.
 * The previous >>40 extraction from a 64-bit generator produced only 24 bits. */
static uint64_t g_rng = UINT64_C(0x1234abcd330e);
static atomic_flag rng_gate=ATOMIC_FLAG_INIT;
static void rng_lock(void) { while(atomic_flag_test_and_set_explicit(&rng_gate,memory_order_acquire)) {} }
static void shim_srand48(long seed) {
    rng_lock();g_rng=((uint64_t)(uint32_t)seed<<16)|UINT64_C(0x330e);
    atomic_flag_clear_explicit(&rng_gate,memory_order_release);
}
static long shim_lrand48(void) {
    rng_lock();
    g_rng=(g_rng*UINT64_C(0x5deece66d)+11)&UINT64_C(0xffffffffffff);
    long result=(long)(g_rng>>17);
    atomic_flag_clear_explicit(&rng_gate,memory_order_release);
    return result;
}
static void *shim_memmem(const void *h, size_t hl, const void *nd, size_t nl)
{
    const uint8_t *hp = (const uint8_t *)h;
    size_t i;

    if (nl == 0) return (void *)h;
    if (hl < nl) return NULL;
    for (i = 0; i <= hl - nl; ++i)
        if (!memcmp(hp + i, nd, nl)) return (void *)(hp + i);
    return NULL;
}
static wint_t shim_getwc(FILE *s) { return fgetwc(s); }
static wint_t shim_putwc(wint_t c, FILE *s) { return fputwc(c, s); }
static int    shim_getc(FILE *s) { return fgetc(s); }
static int    shim_putc(int c, FILE *s) { return fputc(c, s); }

/* ------------------------------------------------ dl* / fd io / sleep */
void  *shim_dlopen(const char *path, int flags)
{
    vita_log("[DL  ] dlopen('%s') -> NULL (no dlopen on Vita)", path ? path : "(null)");
    (void)flags;
    return NULL;
}
extern void *android_bridge_lookup(const char *name);
extern so_default_dynlib *ndk_get_dynlib(void);
extern int ndk_get_dynlib_count(void);
void *android_get_proc(const char *sym) {
    void *p;
    if (!sym) return NULL;
    p = android_bridge_lookup(sym);
    if (p) return p;
    so_default_dynlib *table = ndk_get_dynlib();
    for (int i = 0; i < ndk_get_dynlib_count(); ++i)
        if (!strcmp(sym, table[i].symbol)) return (void *)table[i].func;
    extern void *vglGetProcAddress(const char *);
    return vglGetProcAddress(sym);
}
void  *shim_dlsym(void *handle, const char *sym)
{
    void *p = android_get_proc(sym);
    if (p) return p;
    vita_log("[DL  ] dlsym(0x%08X, '%s') -> NULL", (unsigned)(uintptr_t)handle, sym);
    return NULL;
}
int    shim_dlclose(void *h) { (void)h; return 0; }
char  *shim_dlerror(void) { static char e[] = "dl* not implemented"; return e; }

int    shim_poll(void *fds, unsigned long n, int timeout)
{
    vita_log("[FD  ] poll(n=%lu, timeout=%d) -> 0 (unavailable on Vita)", n, timeout);
    if (timeout > 0)
        sceKernelDelayThread(timeout * 1000);
    return 0;
}

/* Android clock IDs differ from newlib even though both use 32-bit time_t. */
_Static_assert(sizeof(time_t) == 4, "Android time_t requires 32 bits");
_Static_assert(sizeof(struct timespec) == 8, "Android timespec requires 8 bytes");
int shim_clock_gettime(int android_clock, struct timespec *out)
{
    if (!out) { errno = EFAULT; return -1; }
    clockid_t clock;
    switch (android_clock) {
        case 0: clock = CLOCK_REALTIME; break;
        case 1: clock = CLOCK_MONOTONIC; break;
        default: errno = EINVAL; return -1;
    }
    return clock_gettime(clock, out);
}

/* bionic adds timezone fields after the nine standard struct tm integers. */
typedef struct AndroidTm {
    int32_t tm_sec,tm_min,tm_hour,tm_mday,tm_mon,tm_year,tm_wday,tm_yday,tm_isdst;
    int32_t tm_gmtoff;
    const char *tm_zone;
} AndroidTm;
_Static_assert(sizeof(AndroidTm)==44, "Android ARM tm size");
#define TM_FIELDS(X) X(tm_sec) X(tm_min) X(tm_hour) X(tm_mday) X(tm_mon) X(tm_year) X(tm_wday) X(tm_yday) X(tm_isdst)
static struct tm native_tm(const AndroidTm *a) {
    struct tm t={0};
#define TM_COPY(f) t.f=a->f;
    TM_FIELDS(TM_COPY)
#undef TM_COPY
    return t;
}
static void android_tm(AndroidTm *a,const struct tm *t) {
#define TM_COPY(f) a->f=t->f;
    TM_FIELDS(TM_COPY)
#undef TM_COPY
    char offset[16]={0};int hh=0,mm=0;
    strftime(offset,sizeof(offset),"%z",t);
    if((offset[0]=='+' || offset[0]=='-') && sscanf(offset+1,"%2d%2d",&hh,&mm)==2)
        a->tm_gmtoff=(offset[0]=='-' ? -1 : 1)*(hh*3600+mm*60);
    else a->tm_gmtoff=0;
    a->tm_zone=tzname[t->tm_isdst>0];
}
#undef TM_FIELDS
static AndroidTm *shim_localtime(const time_t *value) {
    static AndroidTm result;
    struct tm t;
    if(!value || !localtime_r(value,&t))return NULL;
    android_tm(&result,&t);return &result;
}
static time_t shim_mktime(AndroidTm *value) {
    if(!value){errno=EINVAL;return (time_t)-1;}
    struct tm t=native_tm(value);
    time_t result=mktime(&t);android_tm(value,&t);return result;
}
static size_t shim_strftime(char *out,size_t size,const char *fmt,const AndroidTm *value) {
    if(!value)return 0;
    struct tm t=native_tm(value);return strftime(out,size,fmt,&t);
}
static size_t shim_wcsftime(wchar_t *out,size_t size,const wchar_t *fmt,const AndroidTm *value) {
    if(!value)return 0;
    struct tm t=native_tm(value);return wcsftime(out,size,fmt,&t);
}

int shim_nanosleep(const struct timespec *req, struct timespec *rem)
{
    if (!req || req->tv_sec < 0 || req->tv_nsec < 0 || req->tv_nsec >= 1000000000L) {
        errno = EINVAL; return -1;
    }
    uint64_t us = (uint64_t)req->tv_sec * 1000000 + ((unsigned long)req->tv_nsec + 999) / 1000;
    while (us) {
        unsigned chunk = us > 1000000 ? 1000000 : (unsigned)us;
        sceKernelDelayThread(chunk);
        us -= chunk;
    }
    if (rem) { rem->tv_sec = 0; rem->tv_nsec = 0; }
    return 0;
}

long   shim_syscall(long n, ...)
{
    vita_log("[FD  ] syscall(%d) -> -1", (int)n);
    return -1;
}

int    shim_ioctl(int fd, unsigned long req, ...)
{
    vita_log("[FD  ] ioctl(fd=%d, req=0x%lX) -> 0", fd, req);
    return 0;
}

/* Android ARM stat64 layout (104 bytes); never clear an arbitrary 256 bytes. */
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

ssize_t shim_writev(int fd, const void *iov, int iovcnt)
{
    vita_log("[FD  ] writev(fd=%d, n=%d) -> 0", fd, iovcnt);
    (void)fd; (void)iov;
    return 0;
}

/* vitaGL provides egl* and gl* */
extern void *vglGetProcAddress(const char *name);
extern void *eglGetDisplay(void *);
extern int   eglInitialize(void *, int *, int *);
extern void *eglChooseConfig(void *, const void *, void *, int, int *);
extern void *eglCreateContext(void *, void *, void *, const void *);
extern void *eglCreateWindowSurface(void *, void *, void *, const void *);
extern int   eglMakeCurrent(void *, void *, void *, void *);
extern int   eglSwapBuffers(void *, void *);
extern int   eglGetConfigAttrib(void *, void *, int, int *);
extern void *eglGetCurrentContext(void);
extern void *eglGetCurrentSurface(int);
extern int   eglGetError(void);
extern void (*eglGetProcAddress(const char *))(void);
extern int   eglBindAPI(unsigned);
extern int   eglDestroyContext(void *, void *);
extern int   eglDestroySurface(void *, void *);
extern int   eglQuerySurface(void *, void *, int, int *);
extern int   eglTerminate(void *);

/* ================================================ ARM EABI mem helpers
 * libminigore2.so imports these; the Vita toolchain's libgcc does not
 * provide them, so emit plain memset/memcpy forwards here.
 *
 * CRITICAL: __aeabi_memset{,4,8} take (dest, n, c) - the COUNT comes before
 * the VALUE, the opposite of memset().  Forwarding them straight to memset
 * makes the engine write n as the byte value: rehash()'s -1 fill
 * __aeabi_memset4(buckets, 16, 0xFF) became memset(buckets, 16, 0xFF) =
 * 255 bytes of 0x10 = 0x10101010 poison in every bucket -> the hash table
 * chain walk computed entries + 0x10101010*40 and SIGSEGV'd in rehash().
 * memcpy/memmove keep the standard (dest, src, n) order. */
void __aeabi_memclr(void *dest, size_t n) { memset(dest, 0, n); }
void __aeabi_memclr4(void *dest, size_t n) { memset(dest, 0, n); }
void __aeabi_memclr8(void *dest, size_t n) { memset(dest, 0, n); }
void __aeabi_memset(void *dest, size_t n, int c) { memset(dest, c, n); }
static int g_memset4_probed = 0;
void __aeabi_memset4(void *dest, size_t n, int c)
{
    /* one-shot runtime probe: proves the engine actually reaches THIS wrapper
     * (and shows the raw EABI args it passes). Flag first -> no recursion if
     * vita_log itself ends up calling memset4. */
    int first = !g_memset4_probed;
    g_memset4_probed = 1;
    memset(dest, c, n);
    if (first)
        vita_log("[MEM ] PROBE __aeabi_memset4(dest=0x%08X, n=%u, c=0x%X) "
                 "-> memset(dest, c, n)", (unsigned)(uintptr_t)dest,
                 (unsigned)n, (unsigned)c);
}
void __aeabi_memset8(void *dest, size_t n, int c) { memset(dest, c, n); }

/* ================================================== so_util dynlib table */
#define D(n)     { #n, (uintptr_t)&n }
/* the caller passes an already-quoted literal: DS("SL_IID_ENGINE", &SL_IID_ENGINE) */
#define DS(n, s) { n, (uintptr_t)(s) }

static so_default_dynlib ndk_dynlib[] = {
    /* ---- platform / log -------------------------------------------- */
    D(shim_errno),
    {"__errno",                     (uintptr_t)&shim_errno},
    {"__android_log_print",         (uintptr_t)&forced_android_log_print},
    {"__android_log_write",         (uintptr_t)&forced_android_log_write},
    {"__stack_chk_fail",            (uintptr_t)&shim_stack_chk_fail},
    {"__stack_chk_guard",           (uintptr_t)&g_guard},
    D(shim_cxa_atexit),             {"__cxa_atexit",   (uintptr_t)&shim_cxa_atexit},
    D(shim_cxa_finalize),           {"__cxa_finalize", (uintptr_t)&shim_cxa_finalize},
    {"__gnu_Unwind_Find_exidx",     (uintptr_t)&shim_unwind_findexidx},
    {"__google_potentially_blocking_region_begin", (uintptr_t)&shim_block_begin},
    {"__google_potentially_blocking_region_end",   (uintptr_t)&shim_block_end},
    {"exit",   (uintptr_t)&shim_exit},
    {"abort",  (uintptr_t)&shim_abort},
    DS("__sF",           g_sF),
    {"_ctype_",        (uintptr_t)&g_ctype_sym},
    {"_tolower_tab_",  (uintptr_t)&g_tolower_sym},
    {"_toupper_tab_",  (uintptr_t)&g_toupper_sym},

    /* ---- AAssetManager --------------------------------------------- */
    {"AAssetManager_open",             (uintptr_t)&AAssetManager_open},
    {"AAssetManager_openDir",          (uintptr_t)&AAssetManager_openDir},
    {"AAssetManager_fromJava",         (uintptr_t)&AAssetManager_fromJava},
    {"AAsset_close",                   (uintptr_t)&AAsset_close},
    {"AAsset_getBuffer",               (uintptr_t)&AAsset_getBuffer},
    {"AAsset_getLength",               (uintptr_t)&AAsset_getLength},
    {"AAsset_read",                    (uintptr_t)&AAsset_read},
    {"AAsset_seek",                    (uintptr_t)&AAsset_seek},
    {"AAsset_openFileDescriptor",      (uintptr_t)&AAsset_openFileDescriptor},
    {"AAssetDir_getNextFileName",      (uintptr_t)&AAssetDir_getNextFileName},
    {"AAssetDir_close",                (uintptr_t)&AAssetDir_close},

    /* ---- AConfiguration -------------------------------------------- */
    {"AConfiguration_new",             (uintptr_t)&AConfiguration_new},
    {"AConfiguration_delete",          (uintptr_t)&AConfiguration_delete},
    {"AConfiguration_fromAssetManager",(uintptr_t)&AConfiguration_fromAssetManager},
    {"AConfiguration_getLanguage",     (uintptr_t)&AConfiguration_getLanguage},
    {"AConfiguration_getCountry",      (uintptr_t)&AConfiguration_getCountry},
    {"AConfiguration_getSdkVersion",   (uintptr_t)&AConfiguration_getSdkVersion},

    /* ---- ALooper / AInputQueue ------------------------------------- */
    {"ALooper_prepare",                (uintptr_t)&ALooper_prepare},
    {"ALooper_forThread",              (uintptr_t)&ALooper_forThread},
    {"ALooper_addFd",                  (uintptr_t)&ALooper_addFd},
    {"ALooper_removeFd",               (uintptr_t)&ALooper_removeFd},
    {"ALooper_pollAll",                (uintptr_t)&ALooper_pollAll},
    {"ALooper_pollOnce",               (uintptr_t)&ALooper_pollOnce},
    {"ALooper_acquire",                (uintptr_t)&ALooper_acquire},
    {"ALooper_release",                (uintptr_t)&ALooper_release},
    {"AInputQueue_attachLooper",       (uintptr_t)&AInputQueue_attachLooper},
    {"AInputQueue_detachLooper",       (uintptr_t)&AInputQueue_detachLooper},
    {"AInputQueue_getEvent",           (uintptr_t)&AInputQueue_getEvent},
    {"AInputQueue_preDispatchEvent",   (uintptr_t)&AInputQueue_preDispatchEvent},
    {"AInputQueue_finishEvent",        (uintptr_t)&AInputQueue_finishEvent},
    {"AInputQueue_hasEvents",          (uintptr_t)&AInputQueue_hasEvents},
    {"AInputEvent_getType",            (uintptr_t)&AInputEvent_getType},
    {"AInputEvent_getDeviceId",        (uintptr_t)&AInputEvent_getDeviceId},
    {"AInputEvent_getSource",          (uintptr_t)&AInputEvent_getSource},
    {"AMotionEvent_getAction",         (uintptr_t)&AMotionEvent_getAction},
    {"AMotionEvent_getFlags",          (uintptr_t)&AMotionEvent_getFlags},
    {"AMotionEvent_getMetaState",      (uintptr_t)&AMotionEvent_getMetaState},
    {"AMotionEvent_getHistorySize",    (uintptr_t)&AMotionEvent_getHistorySize},
    {"AMotionEvent_getHistoricalX",    (uintptr_t)&AMotionEvent_getHistoricalX},
    {"AMotionEvent_getHistoricalY",    (uintptr_t)&AMotionEvent_getHistoricalY},
    {"AMotionEvent_getX",              (uintptr_t)&AMotionEvent_getX},
    {"AMotionEvent_getY",              (uintptr_t)&AMotionEvent_getY},
    {"AMotionEvent_getPointerCount",   (uintptr_t)&AMotionEvent_getPointerCount},
    {"AMotionEvent_getPointerId",      (uintptr_t)&AMotionEvent_getPointerId},
    {"AKeyEvent_getAction",            (uintptr_t)&AKeyEvent_getAction},
    {"AKeyEvent_getFlags",             (uintptr_t)&AKeyEvent_getFlags},
    {"AKeyEvent_getKeyCode",           (uintptr_t)&AKeyEvent_getKeyCode},
    {"AKeyEvent_getMetaState",         (uintptr_t)&AKeyEvent_getMetaState},

    /* ---- window / activity ----------------------------------------- */
    {"ANativeWindow_getWidth",         (uintptr_t)&ANativeWindow_getWidth},
    {"ANativeWindow_getHeight",        (uintptr_t)&ANativeWindow_getHeight},
    {"ANativeWindow_getFormat",        (uintptr_t)&ANativeWindow_getFormat},
    {"ANativeWindow_setBuffersGeometry",(uintptr_t)&ANativeWindow_setBuffersGeometry},
    {"ANativeWindow_acquire",          (uintptr_t)&ANativeWindow_acquire},
    {"ANativeWindow_release",          (uintptr_t)&ANativeWindow_release},
    {"ANativeActivity_finish",         (uintptr_t)&ANativeActivity_finish},
    {"ANativeActivity_setWindowFlags", (uintptr_t)&ANativeActivity_setWindowFlags},
    {"ANativeActivity_showSoftInput",  (uintptr_t)&ANativeActivity_showSoftInput},
    {"ANativeActivity_hideSoftInput",  (uintptr_t)&ANativeActivity_hideSoftInput},

    /* ---- OpenSL ES -------------------------------------------------- */
    {"slCreateEngine",                 (uintptr_t)&slCreateEngine},
    DS("SL_IID_ENGINE",                      &SL_IID_ENGINE),
    DS("SL_IID_PLAY",                        &SL_IID_PLAY),
    DS("SL_IID_BUFFERQUEUE",                 &SL_IID_BUFFERQUEUE),
    DS("SL_IID_VOLUME",                      &SL_IID_VOLUME),
    DS("SL_IID_SEEK",                        &SL_IID_SEEK),
    DS("SL_IID_PLAYBACKRATE",                &SL_IID_PLAYBACKRATE),
    DS("SL_IID_EFFECTSEND",                  &SL_IID_EFFECTSEND),
    DS("SL_IID_DYNAMICINTERFACEMANAGEMENT",  &SL_IID_DYNAMICINTERFACEMANAGEMENT),
    DS("SL_IID_OUTPUTMIX",                   &SL_IID_OUTPUTMIX),

    /* ---- EGL (vitaGL provides all of these) ------------------------ */
    {"eglGetDisplay",          (uintptr_t)&eglGetDisplay},
    {"eglInitialize",          (uintptr_t)&eglInitialize},
    {"eglChooseConfig",        (uintptr_t)&eglChooseConfig},
    {"eglCreateContext",       (uintptr_t)&eglCreateContext},
    {"eglCreateWindowSurface", (uintptr_t)&eglCreateWindowSurface},
    {"eglMakeCurrent",         (uintptr_t)&eglMakeCurrent},
    {"eglSwapBuffers",         (uintptr_t)&eglSwapBuffers},
    {"eglGetConfigAttrib",     (uintptr_t)&eglGetConfigAttrib},
    {"eglGetCurrentContext",   (uintptr_t)&eglGetCurrentContext},
    {"eglGetCurrentSurface",   (uintptr_t)&eglGetCurrentSurface},
    {"eglGetError",            (uintptr_t)&eglGetError},
    {"eglGetProcAddress",      (uintptr_t)&android_get_proc},
    {"eglBindAPI",             (uintptr_t)&eglBindAPI},
    {"eglDestroyContext",      (uintptr_t)&eglDestroyContext},
    {"eglDestroySurface",      (uintptr_t)&eglDestroySurface},
    {"eglQuerySurface",        (uintptr_t)&eglQuerySurface},
    {"eglTerminate",           (uintptr_t)&eglTerminate},

    /* ---- dl* -------------------------------------------------------- */
    {"dlopen",   (uintptr_t)&shim_dlopen},
    {"dlsym",    (uintptr_t)&shim_dlsym},
    {"dlclose",  (uintptr_t)&shim_dlclose},
    {"dlerror",  (uintptr_t)&shim_dlerror},

    /* ---- file descriptors ------------------------------------------- */
    {"pipe",      (uintptr_t)&shim_pipe},
    {"read",      (uintptr_t)&shim_read},
    {"write",     (uintptr_t)&shim_write},
    {"close",     (uintptr_t)&shim_close},
    {"fdopen",    (uintptr_t)&shim_fdopen},
    {"poll",      (uintptr_t)&shim_poll},
    {"nanosleep", (uintptr_t)&shim_nanosleep},
    {"syscall",   (uintptr_t)&shim_syscall},
    {"ioctl",     (uintptr_t)&shim_ioctl},
    {"fstat",     (uintptr_t)&shim_fstat},
    {"writev",    (uintptr_t)&shim_writev},

    /* ---- libc bits the engine imports too -------------------------- */
    D(open), D(lseek), {"clock_gettime", (uintptr_t)&shim_clock_gettime},

    /* ---- libc: memory / string / stdio ----------------------------- */
    {"malloc",  (uintptr_t)&shim_malloc},    {"calloc",  (uintptr_t)&shim_calloc},
    {"realloc", (uintptr_t)&shim_realloc},
    D(free),
    {"memalign", (uintptr_t)&shim_memalign},
    D(memcpy), D(memset), D(memmove), D(memcmp), D(memchr),
    {"memmem",   (uintptr_t)&shim_memmem},
    D(strlen), D(strcmp), D(strncmp), D(strcpy), D(strcat), D(strchr),
    D(strstr), D(strcoll), D(strxfrm), D(strerror), D(strtod), D(strtol),
    D(sprintf), D(vsprintf), D(snprintf), D(vsnprintf), D(sscanf),
    D(qsort), D(atoi),
    D(fopen), D(fclose), D(fread), D(fwrite), D(fseek), D(ftell),
    D(fgets), D(fputs), D(fputc), D(fflush), D(setvbuf),
    D(ungetc), D(ungetwc),
    {"getc",  (uintptr_t)&shim_getc},
    {"putc",  (uintptr_t)&shim_putc},
    {"getwc", (uintptr_t)&shim_getwc},
    {"putwc", (uintptr_t)&shim_putwc},
    D(remove), D(rename), D(setlocale),

    /* ---- libc: math ------------------------------------------------- */
    D(ceil), D(floor), D(floorf), D(sqrt), D(sqrtf), D(pow), D(powf),
    D(fmod), D(fmodf), D(exp), D(log), D(logf), D(ldexp), D(rint), D(rintf),
    D(sin), D(sinf), D(cos), D(cosf), D(tan), D(tanf), D(asin), D(asinf),
    D(acos), D(atan), D(atan2), D(atan2f),

    /* ---- libc: time ------------------------------------------------- */
    D(time), D(clock), D(difftime), {"localtime", (uintptr_t)&shim_localtime},
    {"mktime", (uintptr_t)&shim_mktime}, {"strftime", (uintptr_t)&shim_strftime},
    {"wcsftime", (uintptr_t)&shim_wcsftime},

    /* ---- libc: rng / signals --------------------------------------- */
    {"lrand48", (uintptr_t)&shim_lrand48},
    {"srand48", (uintptr_t)&shim_srand48},
    D(raise),

    /* ---- libc: wide char ------------------------------------------- */
    D(wcslen), D(wcscoll), D(wcsxfrm), D(wmemchr), D(wmemcmp),
    D(wmemcpy), D(wmemmove), D(wmemset), D(wctype), D(iswctype),
    D(towlower), D(towupper), D(btowc), D(wctob), D(mbrtowc), D(wcrtomb),

    /* ---- pthread (newlib / SceLibc) -------------------------------- */
    {"pthread_create", (uintptr_t)&shim_pthread_create},
    D(pthread_join), D(pthread_exit), D(pthread_self),
    D(pthread_detach), D(pthread_attr_init), D(pthread_attr_setdetachstate),
    D(pthread_attr_destroy), D(pthread_mutex_init), D(pthread_mutex_destroy),
    {"pthread_mutex_lock", (uintptr_t)&shim_pthread_mutex_lock}, {"pthread_mutex_unlock", (uintptr_t)&shim_pthread_mutex_unlock}, D(pthread_cond_init),
    D(pthread_cond_destroy), {"pthread_cond_wait", (uintptr_t)&shim_pthread_cond_wait}, {"pthread_cond_broadcast", (uintptr_t)&shim_pthread_cond_broadcast},
    D(pthread_key_create), D(pthread_key_delete), D(pthread_getspecific),
    D(pthread_setspecific), {"pthread_once", (uintptr_t)&shim_pthread_once}, D(sched_yield),

    /* ---- ARM compiler helpers -------------------------------------- */
    {"__aeabi_memclr",   (uintptr_t)&__aeabi_memclr},
    {"__aeabi_memclr4",  (uintptr_t)&__aeabi_memclr4},
    {"__aeabi_memclr8",  (uintptr_t)&__aeabi_memclr8},
    {"__aeabi_memcpy",   (uintptr_t)&memcpy},
    {"__aeabi_memcpy4",  (uintptr_t)&memcpy},
    {"__aeabi_memcpy8",  (uintptr_t)&memcpy},
    {"__aeabi_memmove",  (uintptr_t)&memmove},
    {"__aeabi_memmove4", (uintptr_t)&memmove},
    {"__aeabi_memmove8", (uintptr_t)&memmove},
    {"__aeabi_memset",   (uintptr_t)&__aeabi_memset},
    {"__aeabi_memset4",  (uintptr_t)&__aeabi_memset4},
    {"__aeabi_memset8",  (uintptr_t)&__aeabi_memset8},
};

so_default_dynlib *ndk_get_dynlib(void)       { return ndk_dynlib; }
int                ndk_get_dynlib_count(void)
{ return (int)(sizeof(ndk_dynlib) / sizeof(ndk_dynlib[0])); }

/* ============================================ Vita -> Android input */
#define STICK_PRESS_DEAD 32
#define STICK_RELEASE_DEAD 24
static SceCtrlData  g_pad;
static SceTouchData g_touch;
static int touch_ids[SCE_TOUCH_MAX_REPORT];

static int ev_push(const VitaInputEvent *e)
{
    int next = (g_ev_head + 1) % EVQ;
    if (next == g_ev_tail)
        return 0;
    g_ev[g_ev_head] = *e;
    g_ev_head = next;
    return 1;
}

static void synth_motion(VitaInputEvent *e, int action, int nptr)
{
    memset(e, 0, sizeof(*e));
    e->type      = AINPUT_EVENT_TYPE_MOTION;
    e->action    = action;
    e->source    = AINPUT_SOURCE_TOUCHSCREEN;
    e->device_id = 0;
    e->nptr      = nptr;
}

/* Track one Android pointer per Vita source so the engine sees a real
 * DOWN -> MOVE* -> UP sequence instead of a DOWN storm every frame. */
typedef struct {
    int   active;
    float x, y;
} TouchPtr;

static TouchPtr g_ptr[MAX_PTR];      /* 0 = left stick, 1 = right stick, 2+i = touch */

static void ptr_emit(int slot, int id, int down, float x, float y)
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

void ndk_input_update(void)
{
    int i;

    int pad_ok=sceCtrlPeekBufferPositive(0, &g_pad, 1);
    int touch_ok=sceTouchPeek(SCE_TOUCH_PORT_FRONT, &g_touch, 1);

    /* Hysteresis prevents near-neutral drift from holding a fake finger. */
    if(pad_ok>0) {
    /* left stick -> virtual stick anchored in the left half */
    {
        int lx = (int)g_pad.lx - 128, ly = (int)g_pad.ly - 128;
        int dead=g_ptr[0].active ? STICK_RELEASE_DEAD : STICK_PRESS_DEAD;
        int on = (lx * lx + ly * ly) > dead*dead;
        /* Floating joysticks anchor at DOWN; start at neutral then send displacement. */
        if(on && !g_ptr[0].active)ptr_emit(0,0,1,240.0f,400.0f);
        ptr_emit(0, 0, on, 240.0f + (float)lx, 400.0f + (float)ly);
    }
    /* right stick -> virtual stick anchored in the right half */
    {
        int rx = (int)g_pad.rx - 128, ry = (int)g_pad.ry - 128;
        int dead=g_ptr[1].active ? STICK_RELEASE_DEAD : STICK_PRESS_DEAD;
        int on = (rx * rx + ry * ry) > dead*dead;
        if(on && !g_ptr[1].active)ptr_emit(1,1,1,720.0f,400.0f);
        ptr_emit(1, 1, on, 720.0f + (float)rx, 400.0f + (float)ry);
    }

    }
    if(touch_ok<=0)return; /* Unavailable samples contain no new state. */

    /* Reports above reportNum are unspecified; preserve IDs across reorder. */
    for(i=0;i<SCE_TOUCH_MAX_REPORT && i+2<MAX_PTR;++i) {
        int found=-1;
        for(unsigned j=0;j<g_touch.reportNum && j<SCE_TOUCH_MAX_REPORT;++j)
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
    }
}

/* ----------------------------------------------------------- init hook */
void ndk_shim_init(void)
{
    int i;

    for (i = 0; i < 256; ++i) {
        char  f = 0;
        int   c = i;

        if (c >= 'A' && c <= 'Z') f |= CT_U;
        if (c >= 'a' && c <= 'z') f |= CT_L;
        if (c >= '0' && c <= '9') f |= CT_D;
        if (c == ' ' || c == '\t') f |= CT_S | CT_B;
        if (c == '\n' || c == '\r' || c == '\v' || c == '\f') f |= CT_S;
        if (c >= 0x20 && c < 0x7f &&
            !(f & (CT_U | CT_L | CT_D)) && c != ' ') f |= CT_P;
        if (c < 0x20 || c == 0x7f) f |= CT_C;
        if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') ||
            (c >= 'A' && c <= 'F')) f |= CT_X;

        g_ctype_tbl[i + 1]   = f;
        g_tolower_tbl[i + 1] = (short)(c >= 'A' && c <= 'Z' ? c + 32 : c);
        g_toupper_tbl[i + 1] = (short)(c >= 'a' && c <= 'z' ? c - 32 : c);
    }
    g_ctype_tbl[0]   = 0;      /* EOF */
    g_tolower_tbl[0] = -1;
    g_toupper_tbl[0] = -1;
    memset(g_sF, 0, sizeof(g_sF));
    g_ev_head = g_ev_tail = 0;
    g_cur = NULL;
    g_input_delivered = 0;
    ndk_init_fake_jni();
    sceCtrlSetSamplingMode(SCE_CTRL_MODE_ANALOG);
    sceTouchSetSamplingState(SCE_TOUCH_PORT_FRONT,SCE_TOUCH_SAMPLING_STATE_START);
    for(i=0;i<SCE_TOUCH_MAX_REPORT;++i)touch_ids[i]=-1;

    vita_log("[SHIM] ndk_shim_init - asset root: %s", ASSET_ROOT);
    vita_log("[SHIM] ndk_shim_init - %d dynlib entries", ndk_get_dynlib_count());
}

void ndk_report_progress(void) {
    vita_log("[PROGRESS] looper polls=%u input_get=%u input_finish=%u input_pending=%d allocations=%u",
        (unsigned)diag_polls,(unsigned)diag_input_get,(unsigned)diag_input_finish,
        (g_ev_head-g_ev_tail+EVQ)%EVQ,__atomic_load_n(&g_memalign_logs,__ATOMIC_RELAXED));
}
EOF
ok "ndk_shim.c written"

# ------------------------------------------------------ 5b. ftp_upload.py
step "5/8 - preserving standalone FTP uploader"

cat << 'PYEOF' > /dev/null
#!/usr/bin/env python3
"""ftp_upload.py - push the Minigore 2 payload to the Vita over FTP.

Replaces lftp (which cannot be installed on this host without a root
password) using only the Python standard library.

Usage:
  ftp_upload.py --host 192.168.1.189 --port 1337 \
                --mkdir  ux0:data/minigore2/ \
                --mkdir  ux0:ajans/ \
                --mirror ./data ux0:data/minigore2/ \
                --put    build/minigore2.vpk ux0:ajans/minigore2.vpk

All remote paths are resolved against the Vita's ux0: partition (VitaShell's
FTP server exposes the partitions as the entries of "/").
"""

import argparse
import ftplib
import os
import sys
import time

RETRIES = 3
BLOCK = 32768


def log(msg):
    print(msg, flush=True)


def rel_path(remote):
    """Normalise a remote path to one relative to the ux0: partition."""
    p = remote.replace("\\", "/")
    if p.startswith("/"):
        p = p[1:]
    if p == "ux0:":
        return ""
    if p.startswith("ux0:/") or p.startswith("ux0:"):
        p = p[4:]
    return p


class VitaFTP:
    def __init__(self, host, port, user="anonymous", password="", timeout=60):
        self.host = host
        self.port = int(port)
        self.ftp = ftplib.FTP()
        self.ftp.connect(self.host, self.port, timeout=timeout)
        self.ftp.login(user, password)
        self.ftp.sendcmd("TYPE I")          # binary
        self._cwd_base()

    def _cwd_base(self):
        """VitaShell's ftpd lists partitions in '/'; live in ux0: for the session."""
        last = None
        for base in ("ux0:", "/ux0:"):
            try:
                self.ftp.cwd(base)
                log("    cwd -> %s" % self.ftp.pwd())
                return
            except ftplib.error_perm as e:
                last = e
        raise SystemExit("could not enter ux0: on the Vita: %s" % last)

    # ------------------------------------------------------------ helpers
    def mkd_p(self, remote):
        """mkdir -p for a remote path relative to the current directory."""
        parts = [p for p in rel_path(remote).split("/") if p not in ("", ".")]
        if not parts:
            return
        cur = ""
        for p in parts:
            cur = (cur + "/" + p) if cur else p
            try:
                self.ftp.mkd(cur)
            except ftplib.error_perm:
                pass                       # already exists
            except ftplib.all_errors as e:
                log("    [WARN] mkd %s: %s" % (cur, e))

    def _retry(self, fn, what):
        for attempt in range(1, RETRIES + 1):
            try:
                return fn()
            except ftplib.all_errors as e:
                log("    [WARN] %s failed (attempt %d/%d): %s" % (what, attempt, RETRIES, e))
                if attempt == RETRIES:
                    raise
                try:
                    self.ftp.close()
                except Exception:
                    pass
                self.ftp = ftplib.FTP()
                self.ftp.connect(self.host, self.port, timeout=60)
                self.ftp.login("anonymous", "")
                self.ftp.sendcmd("TYPE I")
                self._cwd_base()
                time.sleep(1.0)

    def put(self, local, remote_rel, force=False):
        size = os.path.getsize(local)

        # skip files already on the device with the same size (fast re-deploys)
        try:
            remote_size = self.ftp.size(remote_rel)
        except Exception:
            remote_size = None
        if not force and remote_size == size:
            log("    [SKIP] %s already on device (%d bytes)" % (remote_rel, size))
            return

        sent = [0]

        def _cb(data):
            sent[0] += len(data)
            if sent[0] % (4 * 1024 * 1024) < BLOCK:
                log("        %6.1f%%  %s" % (100.0 * sent[0] / max(size, 1), remote_rel))

        def _do():
            with open(local, "rb") as f:
                self.ftp.storbinary("STOR " + remote_rel, f, BLOCK, _cb)

        self._retry(_do, "upload %s" % local)

        remote_size = None
        try:
            remote_size = self.ftp.size(remote_rel)
        except Exception:
            remote_size = None
        if remote_size is not None and remote_size != size:
            raise SystemExit("size mismatch for %s: local %d remote %d" % (remote_rel, size, remote_size))
        log("    [ OK ] %s  (%d bytes%s)" % (remote_rel, size,
                                             ", verified" if remote_size is not None else ""))

    def rmd(self, remote):
        """Remove a remote directory (ignored if missing or non-empty)."""
        parts = [p for p in rel_path(remote).split("/") if p not in ("", ".")]
        cur = ""
        for p in parts:
            cur = (cur + "/" + p) if cur else p
        try:
            self.ftp.rmd(cur)
            log("    [ OK ] removed %s" % remote)
        except ftplib.error_perm as e:
            log("    [INFO] rmd %s: %s" % (remote, e))

    def mirror(self, local_root, remote_root):
        """Recursively mirror local_root onto remote_root (remote_root relative)."""
        self.mkd_p(remote_root)
        remote_root = "/".join(p for p in rel_path(remote_root).split("/") if p not in ("", "."))
        n_files = n_bytes = 0
        for dirpath, dirnames, filenames in os.walk(local_root):
            dirnames.sort()
            rel = os.path.relpath(dirpath, local_root)
            for d in dirnames:
                sub = d if rel == "." else os.path.join(rel, d)
                self.mkd_p(os.path.join(remote_root, sub).replace("\\", "/"))
            for fn in sorted(filenames):
                local = os.path.join(dirpath, fn)
                remote_rel = (os.path.join(remote_root, rel, fn) if rel != "."
                              else os.path.join(remote_root, fn)).replace("\\", "/")
                remote_rel = "/".join(p for p in rel_path(remote_rel).split("/") if p not in ("", "."))
                self.put(local, remote_rel)
                n_files += 1
                n_bytes += os.path.getsize(local)
        log("    mirrored %d files, %.1f MB" % (n_files, n_bytes / 1048576.0))

    def quit(self):
        try:
            self.ftp.quit()
        except Exception:
            pass


def main():
    ap = argparse.ArgumentParser(description="Vita FTP uploader (lftp replacement)")
    ap.add_argument("--host", default="192.168.1.189")
    ap.add_argument("--port", default=1337, type=int)
    ap.add_argument("--user", default="anonymous")
    ap.add_argument("--password", default="")
    ap.add_argument("--mkdir", action="append", default=[], help="remote dir to mkdir -p")
    ap.add_argument("--rmdir", action="append", default=[],
                    help="remote dir to remove if it exists (stale leftovers)")
    ap.add_argument("--mirror", nargs=2, action="append", default=[],
                    metavar=("LOCAL_DIR", "REMOTE_DIR"), help="mirror a directory tree")
    ap.add_argument("--put", nargs=2, action="append", default=[],
                    metavar=("LOCAL_FILE", "REMOTE_FILE"), help="upload one file")
    args = ap.parse_args()

    if not (args.mkdir or args.rmdir or args.mirror or args.put):
        ap.error("nothing to do: pass --mkdir / --rmdir / --mirror / --put")

    log("==> connecting to %s:%d" % (args.host, args.port))
    client = VitaFTP(args.host, args.port, args.user, args.password)

    for d in args.mkdir:
        log("    mkdir -p %s" % d)
        client.mkd_p(d)

    for d in args.rmdir:
        log("==> rmdir %s" % d)
        client.rmd(d)

    for local, remote in args.mirror:
        log("==> mirror %s -> %s" % (local, remote))
        if not os.path.isdir(local):
            raise SystemExit("no such local directory: %s" % local)
        client.mirror(local, remote)

    for local, remote in args.put:
        log("==> put %s -> %s" % (local, remote))
        if not os.path.isfile(local):
            raise SystemExit("no such local file: %s" % local)
        # Equal size does not imply equal contents; always replace explicit
        # uploads (including the VPK) after the build pre-flight.
        client.put(local, "/".join(p for p in rel_path(remote).split("/") if p not in ("", ".")), force=True)

    client.quit()
    log("==> done")


if __name__ == "__main__":
    main()
PYEOF
chmod +x ftp_upload.py 2>/dev/null || true
ok "ftp_upload.py written"

cat << 'BRIDGE_EOF' > /dev/null
/* Android base AAPCS -> Vita hard-float bridges. */
#include <vitaGL.h>
#include <math.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <stdatomic.h>
#include <psp2/kernel/threadmgr.h>
#include <psp2/kernel/processmgr.h>
extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));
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
    glCompileShader(id);
    glGetShaderiv(id, GL_COMPILE_STATUS, &status);
    glGetShaderInfoLog(id, sizeof(info), NULL, info);
    vita_log("[SHADER] compile id=%u status=%d %s", id, status, info);
    if (!status) shader_failure("shader compile", id);
}
static void android_glLinkProgram(GLuint id) {
    GLint status = GL_FALSE;
    GLchar info[2048] = {0};
    glLinkProgram(id);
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
    if (!strcmp(name, "glCompileShader")) return (void *)&android_glCompileShader;
    if (!strcmp(name, "glLinkProgram")) return (void *)&android_glLinkProgram;
    if (!strcmp(name, "eglSwapBuffers")) return (void *)&android_eglSwapBuffers;
    return NULL;
}
BRIDGE_EOF

cat << 'AUDIO_EOF' > /dev/null
/* OpenSL PCM buffer-queue backend. Official Android headers define every slot. */
#include "third_party/SLES/OpenSLES.h"
#include "third_party/SLES/OpenSLES_Android.h"   /* SL_DATALOCATOR_ANDROIDFD for music streaming */
#include <psp2/audioout.h>
#include <psp2/kernel/threadmgr.h>
#include <stdint.h>
#include <stddef.h>
#include <string.h>
#include <math.h>
#include <stdatomic.h>
#include <stdio.h>   /* snprintf for the player interface list log */
extern void vita_log(const char *, ...) __attribute__((format(printf, 1, 2)));
#define NPLAYERS 32
#define NQUEUE 8
#define FRAMES 256
/* These private IDs are passed only through our relocated exported pointer
 * objects. They are identities, never inspected as caller-owned memory. */
#define IID(n,v) static const struct SLInterfaceID_ id_##n = {v,0,0,0,{0}}; const SLInterfaceID SL_IID_##n = &id_##n
IID(ENGINE,1); IID(PLAY,2); IID(BUFFERQUEUE,3); IID(VOLUME,4);
IID(SEEK,5); IID(PLAYBACKRATE,6); IID(EFFECTSEND,7);
IID(DYNAMICINTERFACEMANAGEMENT,8); IID(OUTPUTMIX,9);
typedef struct Player Player;
struct Player {
    const struct SLObjectItf_ *object;
    const struct SLPlayItf_ *play;
    const struct SLBufferQueueItf_ *queue;
    const struct SLVolumeItf_ *volume;
    const struct SLPlaybackRateItf_ *rate;
    const struct SLEffectSendItf_ *effectsend;
    const struct SLSeekItf_ *seek;
    int used, callbacks, executing;
    SLuint32 generation, realized, capacity;
    SLuint32 state, channels, hz, bits, head, count, played;
    SLmillibel level, direct_level;
    SLboolean mute, stereo_enabled, loop_enabled;
    SLpermille stereo_position;
    SLpermille speed;
    float gain;
    double cursor, position;
    const uint8_t *data[NQUEUE];
    SLuint32 bytes[NQUEUE];
    slBufferQueueCallback callback;
    void *context;
};
static Player players[NPLAYERS];
static SceUID lock_id = -1;
static int audio_port = -1;
static SceUID audio_tid = -1;
static atomic_flag init_gate = ATOMIC_FLAG_INIT;
static SLuint32 engine_realized, mix_realized;
static const struct SLObjectItf_ object_vt;
static const struct SLEngineItf_ engine_vt;
static const struct SLPlayItf_ play_vt;
static const struct SLBufferQueueItf_ queue_vt;
static const struct SLVolumeItf_ volume_vt;
static const struct SLPlaybackRateItf_ rate_vt;
static const struct SLEffectSendItf_ effectsend_vt;
static const struct SLSeekItf_ seek_vt;
static const struct SLDynamicInterfaceManagementItf_ dyninterface_vt;
static const struct SLObjectItf_ *engine_object = &object_vt, *mix_object = &object_vt;
static const struct SLEngineItf_ *engine_interface = &engine_vt;
static const struct SLDynamicInterfaceManagementItf_ *engine_dyninterface = &dyninterface_vt;
#define OWNER(self,field) ((Player *)((char *)(self)-offsetof(Player,field)))
#define LOCK() sceKernelLockMutex(lock_id,1,NULL)
#define UNLOCK() sceKernelUnlockMutex(lock_id,1)
static _Atomic unsigned audio_blocks,audio_completions,audio_phase;
static int audio_thread(SceSize argc, void *arg) {
    int16_t output[FRAMES*2];
    for (;;) {
        struct { Player *p; slBufferQueueCallback cb; void *ctx; SLuint32 generation; } done[NPLAYERS*NQUEUE];
        int ndone=0;
        audio_phase=1;
        LOCK();
        audio_phase=2;
        for (int frame=0; frame<FRAMES; ++frame) {
            float left=0, right=0;
            for (int i=0; i<NPLAYERS; ++i) {
                Player *p=&players[i];
                if (!p->used || p->state != SL_PLAYSTATE_PLAYING || !p->count) continue;
                unsigned h=p->head, stride=p->channels*(p->bits/8);
                unsigned index=(unsigned)p->cursor;
                if (index >= p->bytes[h]/stride) continue;
                float l,r;
                if (p->bits==16) {
                    int16_t sample[2];
                    memcpy(sample,p->data[h]+index*stride,stride);
                    l=sample[0]; r=p->channels==2 ? sample[1] : l;
                } else {
                    const uint8_t *s=p->data[h]+index*stride;
                    l=((int)s[0]-128)*256; r=p->channels==2 ? ((int)s[1]-128)*256 : l;
                }
                if (!p->mute) {
                    float pan = p->stereo_enabled ? p->stereo_position/1000.0f : 0;
                    left += l*p->gain*(pan>0 ? 1-pan : 1);
                    right += r*p->gain*(pan<0 ? 1+pan : 1);
                }
                p->position += (double)p->hz*p->speed/48000000.0;
                p->cursor+=(double)p->hz*p->speed/48000000.0;
                while (p->count && p->cursor >= p->bytes[p->head]/stride) {
                    p->cursor-=p->bytes[p->head]/stride;
                    p->head=(p->head+1)%NQUEUE; --p->count; ++p->played;
                    if (p->callback && ndone<NPLAYERS*NQUEUE) {
                        done[ndone].p=p; done[ndone].cb=p->callback; done[ndone].ctx=p->context; done[ndone++].generation=p->generation; ++p->callbacks;
                    }
                }
                if (!p->count) p->cursor=0;
            }
            output[2*frame]=(int16_t)(left>32767?32767:left< -32768?-32768:left);
            output[2*frame+1]=(int16_t)(right>32767?32767:right< -32768?-32768:right);
        }
        UNLOCK();
        audio_phase=3;
        int result = sceAudioOutOutput(audio_port,output);
        if (result < 0) {
            static unsigned failures;
            if (++failures == 1 || failures % 256 == 0)
                vita_log("[AUDIO] output failed: 0x%X", result);
            sceKernelDelayThread(10000);
        }
        ++audio_blocks;audio_phase=4;
        for (int i=0;i<ndone;++i) {
            LOCK(); int active=done[i].p->used && done[i].generation==done[i].p->generation; done[i].p->executing=active; UNLOCK();
            if (active) { audio_phase=5;done[i].cb((SLBufferQueueItf)&done[i].p->queue,done[i].ctx);++audio_completions;audio_phase=4; }
            LOCK(); done[i].p->executing=0; --done[i].p->callbacks; UNLOCK();
        }
    }
    return 0;
}
static SLresult realize(SLObjectItf self, SLboolean async) {
    if (async) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK();
    if (self==&engine_object) engine_realized=1;
    else if (self==&mix_object) mix_realized=1;
    else OWNER(self,object)->realized=1;
    UNLOCK(); return SL_RESULT_SUCCESS;
}
static SLresult object_state(SLObjectItf self, SLuint32 *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK();
    unsigned realized = self==&engine_object ? engine_realized : self==&mix_object ? mix_realized : OWNER(self,object)->realized;
    *out=realized ? SL_OBJECT_STATE_REALIZED : SL_OBJECT_STATE_UNREALIZED;
    UNLOCK(); return SL_RESULT_SUCCESS;
}
static void destroy(SLObjectItf self) {
    if (self==&engine_object || self==&mix_object) return;
    LOCK(); Player *p=OWNER(self,object); p->used=0; p->count=0; p->callback=NULL; ++p->generation;
    while (p->executing && sceKernelGetThreadId()!=audio_tid) { UNLOCK(); sceKernelDelayThread(1000); LOCK(); }
    UNLOCK();
    vita_log("[AUDIO] PCM player destroyed (generation=%u callbacks_pending=%u)",(unsigned)p->generation,(unsigned)p->callbacks);
}
static SLresult get_interface(SLObjectItf self, SLInterfaceID iid, void *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *(void **)out=NULL;
    SLuint32 state;
    object_state(self,&state);
    if (state!=SL_OBJECT_STATE_REALIZED) return SL_RESULT_PRECONDITIONS_VIOLATED;
    if (self==&engine_object && iid==SL_IID_ENGINE) { *(void **)out=&engine_interface; return 0; }
    if (self==&engine_object && iid==SL_IID_DYNAMICINTERFACEMANAGEMENT) { *(void **)out=&engine_dyninterface; return 0; }
    if (self==&engine_object || self==&mix_object) return SL_RESULT_FEATURE_UNSUPPORTED;
    Player *p=OWNER(self,object);
    if (iid==SL_IID_PLAY) *(void **)out=&p->play;
    else if (iid==SL_IID_BUFFERQUEUE) *(void **)out=&p->queue;
    else if (iid==SL_IID_VOLUME) *(void **)out=&p->volume;
    else if (iid==SL_IID_PLAYBACKRATE) *(void **)out=&p->rate;
    else if (iid==SL_IID_EFFECTSEND) *(void **)out=&p->effectsend;
    else if (iid==SL_IID_SEEK) *(void **)out=&p->seek;
    else return SL_RESULT_FEATURE_UNSUPPORTED;
    return 0;
}
static SLresult set_play(SLPlayItf self, SLuint32 state) {
    if (state<SL_PLAYSTATE_STOPPED || state>SL_PLAYSTATE_PLAYING) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); OWNER(self,play)->state=state; UNLOCK(); return 0;
}
static SLresult get_play(SLPlayItf self, SLuint32 *state) {
    if (!state) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); *state=OWNER(self,play)->state; UNLOCK(); return 0;
}
static SLresult duration(SLPlayItf self, SLmillisecond *out) { if (!out) return SL_RESULT_PARAMETER_INVALID; *out=SL_TIME_UNKNOWN; return 0; }
static SLresult enqueue(SLBufferQueueItf self, const void *buf, SLuint32 size) {
    Player *p=OWNER(self,queue);
    if (!buf || !size || size%(p->channels*(p->bits/8))) return SL_RESULT_PARAMETER_INVALID;
    LOCK();
    if (p->count==p->capacity) { UNLOCK(); return SL_RESULT_BUFFER_INSUFFICIENT; }
    unsigned n=(p->head+p->count)%NQUEUE; p->data[n]=buf; p->bytes[n]=size; ++p->count;
    UNLOCK(); return 0;
}
static SLresult clear(SLBufferQueueItf self) { LOCK(); Player *p=OWNER(self,queue); ++p->generation;p->count=0;p->head=0;p->cursor=0;p->played=0;
    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}UNLOCK();return 0; }
static SLresult queue_state(SLBufferQueueItf self, SLBufferQueueState *out) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); Player *p=OWNER(self,queue); out->count=p->count;out->playIndex=p->played;UNLOCK();return 0;
}
static SLresult queue_callback(SLBufferQueueItf self, slBufferQueueCallback cb, void *ctx) {
    LOCK(); Player *p=OWNER(self,queue);++p->generation;p->callback=cb;p->context=ctx;
    while(p->executing && sceKernelGetThreadId()!=audio_tid){UNLOCK();sceKernelDelayThread(1000);LOCK();}UNLOCK();return 0;
}
static SLresult set_volume(SLVolumeItf self, SLmillibel level) {
    if (level>0) return SL_RESULT_PARAMETER_INVALID;
    LOCK();Player *p=OWNER(self,volume);p->level=level;p->gain=powf(10.0f,level/2000.0f);UNLOCK();return 0;
}
static SLresult get_volume(SLVolumeItf self, SLmillibel *v) { if (!v) return SL_RESULT_PARAMETER_INVALID; LOCK();*v=OWNER(self,volume)->level;UNLOCK();return 0; }
static SLresult max_volume(SLVolumeItf self, SLmillibel *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;*v=0;return 0; }
static SLresult set_mute(SLVolumeItf self, SLboolean v) { LOCK();OWNER(self,volume)->mute=v;UNLOCK();return 0; }
static SLresult get_mute(SLVolumeItf self, SLboolean *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->mute;UNLOCK();return 0; }
static SLresult set_rate(SLPlaybackRateItf self, SLpermille v) {
    if (v<250 || v>4000) return SL_RESULT_PARAMETER_INVALID;
    LOCK();OWNER(self,rate)->speed=v;UNLOCK();return 0;
}
static SLresult get_rate(SLPlaybackRateItf self, SLpermille *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,rate)->speed;UNLOCK();return 0; }
static SLresult rate_constraints(SLPlaybackRateItf self, SLuint32 v) { return v & ~SL_RATEPROP_NOPITCHCORAUDIO ? SL_RESULT_FEATURE_UNSUPPORTED : SL_RESULT_SUCCESS; }
static SLresult rate_properties(SLPlaybackRateItf self, SLuint32 *v) { if (!v) return SL_RESULT_PARAMETER_INVALID;*v=SL_RATEPROP_NOPITCHCORAUDIO;return 0; }
static SLresult rate_caps(SLPlaybackRateItf self, SLpermille rate, SLuint32 *v) { return rate<250 || rate>4000 ? SL_RESULT_PARAMETER_INVALID : rate_properties(self,v); }
static SLresult rate_range(SLPlaybackRateItf self, SLuint8 index, SLpermille *lo, SLpermille *hi, SLpermille *step, SLuint32 *caps) {
    if (index || !lo || !hi || !step || !caps) return SL_RESULT_PARAMETER_INVALID;
    *lo=250;*hi=4000;*step=1;*caps=SL_RATEPROP_NOPITCHCORAUDIO;return 0;
}
static SLresult create_mix(SLEngineItf self, SLObjectItf *out, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if (n && (!ids || !req)) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<n;++i) if (req[i]) return SL_RESULT_FEATURE_UNSUPPORTED;
    LOCK(); mix_realized=0; *out=&mix_object; UNLOCK(); return 0;
}
/* ---- SL_IID_EFFECTSEND ------------------------------------------------
 * libminigore2.so imports SL_IID_EFFECTSEND and SL_IID_SEEK and requests
 * EFFECTSEND on every audio player (its import list proves it). The Vita has
 * no auxiliary-effect bus, so these are explicit success no-ops: refusing them
 * (the old allowlist) made CreateAudioPlayer return FEATURE_UNSUPPORTED for
 * every player and the game was completely silent. */
static SLresult effectsend_enable(SLEffectSendItf self, const void *pAuxEffect, SLboolean enable, SLmillibel initialLevel)
{
    (void)self; (void)pAuxEffect; (void)enable; (void)initialLevel;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_is_enabled(SLEffectSendItf self, const void *pAuxEffect, SLboolean *pEnable)
{
    (void)self; (void)pAuxEffect;
    if (pEnable) *pEnable = SL_BOOLEAN_FALSE;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_set_direct_level(SLEffectSendItf self, SLmillibel directLevel)
{
    OWNER(self,effectsend)->direct_level = directLevel;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_get_direct_level(SLEffectSendItf self, SLmillibel *pDirectLevel)
{
    Player *p = OWNER(self,effectsend);
    if (!pDirectLevel) return SL_RESULT_PARAMETER_INVALID;
    *pDirectLevel = p->direct_level;
    return SL_RESULT_SUCCESS;
}
static SLresult effectsend_set_send_level(SLEffectSendItf self, const void *pAuxEffect, SLmillibel sendLevel)
{
    (void)self; (void)pAuxEffect; (void)sendLevel;
    return SL_RESULT_SUCCESS;                 /* no aux bus: send level is ignored */
}
static SLresult effectsend_get_send_level(SLEffectSendItf self, const void *pAuxEffect, SLmillibel *pSendLevel)
{
    (void)self; (void)pAuxEffect;
    if (pSendLevel) *pSendLevel = 0;
    return SL_RESULT_SUCCESS;
}

/* ---- SL_IID_SEEK ------------------------------------------------------
 * Buffer-queue players restart at the head buffer; seeking mid-buffer is not
 * supported. Reported honestly and never fatal, so the engine keeps playing. */
static SLresult seek_set_position(SLSeekItf self, SLmillisecond pos, SLuint32 seekMode)
{
    Player *p = OWNER(self,seek);
    static _Atomic unsigned logged;
    (void)seekMode;
    LOCK();
    p->cursor = 0;
    UNLOCK();
    if (++logged <= 4)
        vita_log("[AUDIO] seek to %d ms -> restart head buffer (mid-buffer seek unsupported)", pos);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_set_loop(SLSeekItf self, SLboolean loopEnable, SLmillisecond startPos, SLmillisecond endPos)
{
    Player *p = OWNER(self,seek);
    static _Atomic unsigned logged;
    LOCK();
    p->loop_enabled = !!loopEnable;
    UNLOCK();
    (void)startPos; (void)endPos;
    if (++logged <= 4)
        vita_log("[AUDIO] SetLoop(enable=%d) stored; seamless looping is not supported", (int)loopEnable);
    return SL_RESULT_SUCCESS;
}
static SLresult seek_get_loop(SLSeekItf self, SLboolean *pLoopEnabled, SLmillisecond *pStartPos, SLmillisecond *pEndPos)
{
    Player *p = OWNER(self,seek);
    LOCK();
    if (pLoopEnabled) *pLoopEnabled = p->loop_enabled;
    UNLOCK();
    if (pStartPos) *pStartPos = 0;
    if (pEndPos) *pEndPos = SL_TIME_UNKNOWN;
    return SL_RESULT_SUCCESS;
}

/* ---- SL_IID_DYNAMICINTERFACEMANAGEMENT (engine object) ---------------- */
static SLresult dyninterface_add(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid, SLboolean async)
{
    (void)self; (void)async;
    if (iid == SL_IID_EFFECTSEND || iid == SL_IID_SEEK)
        return SL_RESULT_SUCCESS;             /* served directly by get_interface */
    return SL_RESULT_FEATURE_UNSUPPORTED;
}
static SLresult dyninterface_remove(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid)
{
    (void)self; (void)iid; return SL_RESULT_SUCCESS;
}
static SLresult dyninterface_resume(SLDynamicInterfaceManagementItf self, const SLInterfaceID iid, SLboolean async)
{
    (void)self; (void)iid; (void)async; return SL_RESULT_SUCCESS;
}

static const char *sl_iid_name(const void *iid)
{
    if (iid == SL_IID_PLAY) return "PLAY";
    if (iid == SL_IID_BUFFERQUEUE) return "BUFFERQUEUE";
    if (iid == SL_IID_VOLUME) return "VOLUME";
    if (iid == SL_IID_PLAYBACKRATE) return "PLAYBACKRATE";
    if (iid == SL_IID_EFFECTSEND) return "EFFECTSEND";
    if (iid == SL_IID_SEEK) return "SEEK";
    if (iid == SL_IID_DYNAMICINTERFACEMANAGEMENT) return "DYNINTERFACEMGMT";
    return "(unknown)";
}

static SLresult create_player_impl(SLEngineItf self, SLObjectItf *out, SLDataSource *src, SLDataSink *sink, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if ((n && (!ids || !req)) || !sink || !sink->pLocator || !src || !src->pLocator) return SL_RESULT_PARAMETER_INVALID;
    /* NOTE: a refused player is a future SEGFAULT in this engine. When
     * CreateAudioPlayer fails, the engine keeps the dead channel object and
     * dereferences it on the next play() call (psp2core-1795923117:
     * playMusic -> Channel::play, fault 0x00043d377f). So anything servicable
     * is SANITIZED and served, never refused; only genuinely unusable requests
     * (null pointers) fail. */
    SLDataLocator_OutputMix *dest=sink->pLocator;
    if (dest->locatorType!=SL_DATALOCATOR_OUTPUTMIX || dest->outputMix!=&mix_object || !mix_realized)
        vita_log("[AUDIO] note: sink is not our output mix (type=%u mix=0x%08X realized=%u) - serving anyway",
                 (unsigned)dest->locatorType,(unsigned)(uintptr_t)dest->outputMix,(unsigned)mix_realized);
    SLuint32 locator=*(const SLuint32 *)src->pLocator;
    SLuint32 ch=2, bits=16, rate=8000000u; /* silent FD placeholder */
    if (locator!=SL_DATALOCATOR_ANDROIDFD) {
        if (!src->pFormat) return SL_RESULT_PARAMETER_INVALID;
    SLDataFormat_PCM *fmt=src->pFormat;
    ch   = (fmt->numChannels==1 || fmt->numChannels==2) ? fmt->numChannels : 2;
    bits = (fmt->bitsPerSample==8 || fmt->bitsPerSample==16) ? fmt->bitsPerSample : 16;
    rate = fmt->samplesPerSec;
    if (rate<8000000u) rate=8000000u; else if (rate>192000000u) rate=192000000u;
    if (fmt->formatType!=SL_DATAFORMAT_PCM || fmt->numChannels!=ch || fmt->bitsPerSample!=bits ||
        fmt->containerSize!=bits || fmt->endianness!=SL_BYTEORDER_LITTLEENDIAN || fmt->samplesPerSec!=rate)
        vita_log("[AUDIO] PCM request sanitized: type=%u ch=%u->%u bits=%u->%u container=%u rate=%u->%u endian=%u",
                 (unsigned)fmt->formatType,(unsigned)fmt->numChannels,(unsigned)ch,(unsigned)fmt->bitsPerSample,
                 (unsigned)bits,(unsigned)fmt->containerSize,(unsigned)fmt->samplesPerSec,(unsigned)rate,
                 (unsigned)fmt->endianness);
    }
    SLuint32 capacity;
    if (locator==SL_DATALOCATOR_ANDROIDFD) {
        /* FD compatibility placeholder; compressed decoding is not implemented. */
        SLDataLocator_AndroidFD *fdl=(SLDataLocator_AndroidFD *)src->pLocator;
        capacity=4;
        vita_log("[AUDIO] FD locator: fd=%d offset=%lld length=%lld -> compatibility queue (%u buffers); compressed decoding not implemented",
                 (int)fdl->fd,(long long)fdl->offset,(long long)fdl->length,(unsigned)capacity);
    } else if (locator==SL_DATALOCATOR_BUFFERQUEUE || locator==SL_DATALOCATOR_ANDROIDSIMPLEBUFFERQUEUE || locator==SL_DATALOCATOR_ANDROIDBUFFERQUEUE) {
        capacity=((SLDataLocator_BufferQueue *)src->pLocator)->numBuffers;
        if (!capacity || capacity>NQUEUE) {
            vita_log("[AUDIO] buffer-queue capacity=%u out of range -> using %d",(unsigned)capacity,4);
            capacity=4;
        }
    } else {
        vita_log("[AUDIO] unknown source locator=%u -> serving as a 4-buffer queue",(unsigned)locator);
        capacity=4;
    }
    for (SLuint32 i=0;i<n;++i)
        if (req[i] && ids[i]!=SL_IID_PLAY && ids[i]!=SL_IID_BUFFERQUEUE && ids[i]!=SL_IID_VOLUME && ids[i]!=SL_IID_PLAYBACKRATE && ids[i]!=SL_IID_EFFECTSEND && ids[i]!=SL_IID_SEEK)
            vita_log("[AUDIO] note: interface %u (%s) requested but not served (player still created)",i,sl_iid_name(ids[i]));
    LOCK();
    for (int i=0;i<NPLAYERS;++i) if (!players[i].used && !players[i].callbacks) {
        Player *p=&players[i]; memset(p,0,sizeof(*p));p->used=1;
        p->object=&object_vt;p->play=&play_vt;p->queue=&queue_vt;p->volume=&volume_vt;p->rate=&rate_vt;
        p->effectsend=&effectsend_vt;p->seek=&seek_vt;
        p->capacity=capacity;p->state=SL_PLAYSTATE_STOPPED;p->channels=ch;p->hz=rate/1000;p->bits=bits;p->speed=1000;p->gain=1;
        *out=&p->object;UNLOCK();
        {
            char list[128]; list[0]=0; int off=0;
            for (SLuint32 k=0;k<n;++k) {
                int space=(int)sizeof(list)-off;
                if (space<=1) break;             /* clamp: snprintf returns the would-be length */
                off+=snprintf(list+off,(size_t)space,"%s%s",k?",":"",sl_iid_name(ids[k]));
            }
            vita_log("[AUDIO] PCM player %d: %u Hz, %u ch, %u bits, capacity=%u, interfaces=[%s]",
                     i,p->hz,p->channels,p->bits,p->capacity,n?list:"");
        }
        return 0;
    }
    UNLOCK();return SL_RESULT_RESOURCE_ERROR;
}
static SLresult create_player(SLEngineItf self, SLObjectItf *out, SLDataSource *src, SLDataSink *sink, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    SLresult result=create_player_impl(self,out,src,sink,n,ids,req);
    if(result)vita_log("[AUDIO] CreateAudioPlayer rejected: result=%u interfaces=%u mix_realized=%u",(unsigned)result,(unsigned)n,(unsigned)mix_realized);
    return result;
}
static SLresult position(SLPlayItf self, SLmillisecond *out) {
    if(!out) return SL_RESULT_PARAMETER_INVALID;
    LOCK(); Player *p=OWNER(self,play); *out=(SLmillisecond)(p->position*1000/p->hz); UNLOCK(); return 0;
}
static SLresult stereo_enable(SLVolumeItf self, SLboolean v) { LOCK();OWNER(self,volume)->stereo_enabled=!!v;UNLOCK();return 0; }
static SLresult stereo_enabled(SLVolumeItf self, SLboolean *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_enabled;UNLOCK();return 0; }
static SLresult stereo_set(SLVolumeItf self, SLpermille v) { if(v< -1000 || v>1000)return SL_RESULT_PARAMETER_INVALID;LOCK();OWNER(self,volume)->stereo_position=v;UNLOCK();return 0; }
static SLresult stereo_get(SLVolumeItf self, SLpermille *v) { if(!v)return SL_RESULT_PARAMETER_INVALID;LOCK();*v=OWNER(self,volume)->stereo_position;UNLOCK();return 0; }
/* Optional operations fail explicitly; no callable interface slot is NULL. */
static SLresult unsupported_object_vt_RegisterCallback(SLObjectItf self, slObjectCallback callback, void * pContext) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static void unsupported_object_vt_AbortAsyncOperation(SLObjectItf self) { (void)self; }
static SLresult unsupported_object_vt_SetPriority(SLObjectItf self, SLint32 priority, SLboolean preemptable) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_object_vt_GetPriority(SLObjectItf self, SLint32 *pPriority, SLboolean *pPreemptable) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_object_vt_SetLossOfControlInterfaces(SLObjectItf self, SLint16 numInterfaces, SLInterfaceID * pInterfaceIDs, SLboolean enabled) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateLEDDevice(SLEngineItf self, SLObjectItf * pDevice, SLuint32 deviceID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateVibraDevice(SLEngineItf self, SLObjectItf * pDevice, SLuint32 deviceID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateAudioRecorder(SLEngineItf self, SLObjectItf * pRecorder, SLDataSource *pAudioSrc, SLDataSink *pAudioSnk, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateMidiPlayer(SLEngineItf self, SLObjectItf * pPlayer, SLDataSource *pMIDISrc, SLDataSource *pBankSrc, SLDataSink *pAudioOutput, SLDataSink *pVibra, SLDataSink *pLEDArray, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateListener(SLEngineItf self, SLObjectItf * pListener, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_Create3DGroup(SLEngineItf self, SLObjectItf * pGroup, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateMetadataExtractor(SLEngineItf self, SLObjectItf * pMetadataExtractor, SLDataSource * pDataSource, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_CreateExtensionObject(SLEngineItf self, SLObjectItf * pObject, void * pParameters, SLuint32 objectID, SLuint32 numInterfaces, const SLInterfaceID * pInterfaceIds, const SLboolean * pInterfaceRequired) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QueryNumSupportedInterfaces(SLEngineItf self, SLuint32 objectID, SLuint32 * pNumSupportedInterfaces) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QuerySupportedInterfaces(SLEngineItf self, SLuint32 objectID, SLuint32 index, SLInterfaceID * pInterfaceId) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QueryNumSupportedExtensions(SLEngineItf self, SLuint32 * pNumExtensions) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_QuerySupportedExtension(SLEngineItf self, SLuint32 index, SLchar * pExtensionName, SLint16 * pNameLength) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_engine_vt_IsExtensionSupported(SLEngineItf self, const SLchar * pExtensionName, SLboolean * pSupported) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_RegisterCallback(SLPlayItf self, slPlayCallback callback, void *pContext) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetCallbackEventsMask(SLPlayItf self, SLuint32 eventFlags) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetCallbackEventsMask(SLPlayItf self, SLuint32 *pEventFlags) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetMarkerPosition(SLPlayItf self, SLmillisecond mSec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_ClearMarkerPosition(SLPlayItf self) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetMarkerPosition(SLPlayItf self, SLmillisecond *pMsec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_SetPositionUpdatePeriod(SLPlayItf self, SLmillisecond mSec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static SLresult unsupported_play_vt_GetPositionUpdatePeriod(SLPlayItf self, SLmillisecond *pMsec) { return SL_RESULT_FEATURE_UNSUPPORTED; }
static const struct SLObjectItf_ object_vt={.Realize=realize,.Resume=realize,.GetState=object_state,.GetInterface=get_interface,.Destroy=destroy,.RegisterCallback=unsupported_object_vt_RegisterCallback,.AbortAsyncOperation=unsupported_object_vt_AbortAsyncOperation,.SetPriority=unsupported_object_vt_SetPriority,.GetPriority=unsupported_object_vt_GetPriority,.SetLossOfControlInterfaces=unsupported_object_vt_SetLossOfControlInterfaces};
static const struct SLEngineItf_ engine_vt={.CreateAudioPlayer=create_player,.CreateOutputMix=create_mix,.CreateLEDDevice=unsupported_engine_vt_CreateLEDDevice,.CreateVibraDevice=unsupported_engine_vt_CreateVibraDevice,.CreateAudioRecorder=unsupported_engine_vt_CreateAudioRecorder,.CreateMidiPlayer=unsupported_engine_vt_CreateMidiPlayer,.CreateListener=unsupported_engine_vt_CreateListener,.Create3DGroup=unsupported_engine_vt_Create3DGroup,.CreateMetadataExtractor=unsupported_engine_vt_CreateMetadataExtractor,.CreateExtensionObject=unsupported_engine_vt_CreateExtensionObject,.QueryNumSupportedInterfaces=unsupported_engine_vt_QueryNumSupportedInterfaces,.QuerySupportedInterfaces=unsupported_engine_vt_QuerySupportedInterfaces,.QueryNumSupportedExtensions=unsupported_engine_vt_QueryNumSupportedExtensions,.QuerySupportedExtension=unsupported_engine_vt_QuerySupportedExtension,.IsExtensionSupported=unsupported_engine_vt_IsExtensionSupported};
static const struct SLPlayItf_ play_vt={.SetPlayState=set_play,.GetPlayState=get_play,.GetDuration=duration,.GetPosition=position,.RegisterCallback=unsupported_play_vt_RegisterCallback,.SetCallbackEventsMask=unsupported_play_vt_SetCallbackEventsMask,.GetCallbackEventsMask=unsupported_play_vt_GetCallbackEventsMask,.SetMarkerPosition=unsupported_play_vt_SetMarkerPosition,.ClearMarkerPosition=unsupported_play_vt_ClearMarkerPosition,.GetMarkerPosition=unsupported_play_vt_GetMarkerPosition,.SetPositionUpdatePeriod=unsupported_play_vt_SetPositionUpdatePeriod,.GetPositionUpdatePeriod=unsupported_play_vt_GetPositionUpdatePeriod};
static const struct SLBufferQueueItf_ queue_vt={.Enqueue=enqueue,.Clear=clear,.GetState=queue_state,.RegisterCallback=queue_callback};
static const struct SLVolumeItf_ volume_vt={.SetVolumeLevel=set_volume,.GetVolumeLevel=get_volume,.GetMaxVolumeLevel=max_volume,.SetMute=set_mute,.GetMute=get_mute,.EnableStereoPosition=stereo_enable,.IsEnabledStereoPosition=stereo_enabled,.SetStereoPosition=stereo_set,.GetStereoPosition=stereo_get};
static const struct SLPlaybackRateItf_ rate_vt={.SetRate=set_rate,.GetRate=get_rate,.SetPropertyConstraints=rate_constraints,.GetProperties=rate_properties,.GetCapabilitiesOfRate=rate_caps,.GetRateRange=rate_range};
static const struct SLEffectSendItf_ effectsend_vt={.EnableEffectSend=effectsend_enable,.IsEnabled=effectsend_is_enabled,.SetDirectLevel=effectsend_set_direct_level,.GetDirectLevel=effectsend_get_direct_level,.SetSendLevel=effectsend_set_send_level,.GetSendLevel=effectsend_get_send_level};
static const struct SLSeekItf_ seek_vt={.SetPosition=seek_set_position,.SetLoop=seek_set_loop,.GetLoop=seek_get_loop};
static const struct SLDynamicInterfaceManagementItf_ dyninterface_vt={.AddInterface=dyninterface_add,.RemoveInterface=dyninterface_remove,.ResumeInterface=dyninterface_resume};
static SLresult create_engine(SLObjectItf *out, SLuint32 nopts, const SLEngineOption *opts, SLuint32 nids, const SLInterfaceID *ids, const SLboolean *req) {
    if (!out) return SL_RESULT_PARAMETER_INVALID;
    *out=NULL;
    if ((nopts && !opts) || (nids && (!ids || !req))) return SL_RESULT_PARAMETER_INVALID;
    for (SLuint32 i=0;i<nids;++i) if (req[i] && ids[i]!=SL_IID_ENGINE) return SL_RESULT_FEATURE_UNSUPPORTED;
    if (lock_id<0) {
        lock_id=sceKernelCreateMutex("minz_audio",0,0,NULL);
        if (lock_id<0) return SL_RESULT_RESOURCE_ERROR;
        audio_port=sceAudioOutOpenPort(SCE_AUDIO_OUT_PORT_TYPE_BGM,FRAMES,48000,SCE_AUDIO_OUT_MODE_STEREO);
        if (audio_port<0) { vita_log("[AUDIO] port open failed: 0x%X",audio_port);sceKernelDeleteMutex(lock_id);lock_id=-1;return SL_RESULT_RESOURCE_ERROR; }
        SceUID thread=sceKernelCreateThread("minz_audio",audio_thread,0x10000100,0x10000,0,0,NULL);
        audio_tid=thread;
        int result=thread<0 ? thread : sceKernelStartThread(thread,0,NULL);
        if (result<0) { if(thread>=0)sceKernelDeleteThread(thread);sceAudioOutReleasePort(audio_port);sceKernelDeleteMutex(lock_id);lock_id=-1;return SL_RESULT_RESOURCE_ERROR; }
        vita_log("[AUDIO] 48 kHz stereo PCM mixer started");
    }
    *out=&engine_object;return 0;
}

SLresult slCreateEngine(SLObjectItf *out, SLuint32 nopts, const SLEngineOption *opts, SLuint32 nids, const SLInterfaceID *ids, const SLboolean *req) {
    while(atomic_flag_test_and_set_explicit(&init_gate,memory_order_acquire)) sceKernelDelayThread(1000);
    SLresult result=create_engine(out,nopts,opts,nids,ids,req);
    atomic_flag_clear_explicit(&init_gate,memory_order_release);
    return result;
}

void audio_report_progress(void) {
    vita_log("[PROGRESS] audio blocks=%u callbacks=%u phase=%u (1=lock 2=mix 3=output 4=dispatch 5=callback)",
        (unsigned)audio_blocks,(unsigned)audio_completions,(unsigned)audio_phase);
}
AUDIO_EOF

# ------------------------------------------------------------- 5. deploy.sh
step "6/8 - preserving standalone deploy.sh"

cat << 'EOF' > /dev/null
#!/usr/bin/env bash
# deploy.sh - Upload the included data/ and a selected VPK to a PS Vita over FTP.
set -euo pipefail

HERE="$(cd "$(dirname "$0")" && pwd)"
cd "$HERE"

VITA_IP="${VITA_IP:-192.168.1.189}"
VITA_PORT="${VITA_PORT:-1337}"
VITA_VPK="${VITA_VPK:-$HERE/build/minigore2.vpk}"
REMOTE_DATA="${REMOTE_DATA:-ux0:data/minigore2/}"
VITA_VPK_FOLDER="${VITA_VPK_FOLDER:-${REMOTE_VPK:-ux0:data/}}"
REMOTE_VPK="$VITA_VPK_FOLDER"
LOCAL_DATA="$HERE/data"
UPLOADER="$HERE/ftp_upload.py"

usage() {
    cat <<'USAGE'
Usage: bash deploy.sh [options]

Options:
  --host IP        Vita IP address shown by VitaShell (default: VITA_IP or 192.168.1.189)
  --port PORT      Vita FTP port (default: VITA_PORT or 1337)
  --vpk FILE       VPK to upload (default: VITA_VPK or ./build/minigore2.vpk)
  --vpk-folder D   Vita folder for the VPK (default: VITA_VPK_FOLDER or ux0:data/)
  --remote-data D  Upload game data to this Vita path
  --remote-vpk D   Compatibility alias for --vpk-folder
  -h, --help       Show this help

Examples:
  bash deploy.sh --host 192.168.1.100 --port 1337
  bash deploy.sh --host 192.168.1.100 --vpk /path/to/game.vpk
  bash deploy.sh --host 192.168.1.100 --vpk-folder ux0:ajans/
  VITA_IP=192.168.1.100 VITA_VPK_FOLDER=ux0:ajans/ bash deploy.sh
USAGE
}

while [ "$#" -gt 0 ]; do
    case "$1" in
        --host) [ "$#" -ge 2 ] || { echo "--host requires a value" >&2; exit 2; }; VITA_IP="$2"; shift 2 ;;
        --port) [ "$#" -ge 2 ] || { echo "--port requires a value" >&2; exit 2; }; VITA_PORT="$2"; shift 2 ;;
        --vpk) [ "$#" -ge 2 ] || { echo "--vpk requires a file" >&2; exit 2; }; VITA_VPK="$2"; shift 2 ;;
        --vpk-folder) [ "$#" -ge 2 ] || { echo "--vpk-folder requires a path" >&2; exit 2; }; VITA_VPK_FOLDER="$2"; shift 2 ;;
        --remote-data) [ "$#" -ge 2 ] || { echo "--remote-data requires a path" >&2; exit 2; }; REMOTE_DATA="$2"; shift 2 ;;
        --remote-vpk) [ "$#" -ge 2 ] || { echo "--remote-vpk requires a path" >&2; exit 2; }; VITA_VPK_FOLDER="$2"; shift 2 ;;
        -h|--help) usage; exit 0 ;;
        *) echo "Unknown option: $1" >&2; usage >&2; exit 2 ;;
    esac
done

case "$VITA_PORT" in
    ''|*[!0-9]*) echo "Invalid Vita FTP port: $VITA_PORT" >&2; exit 2 ;;
esac

VITA_VPK_FOLDER="${VITA_VPK_FOLDER%/}/"
REMOTE_VPK="$VITA_VPK_FOLDER"

if [[ "$VITA_VPK" != /* ]]; then
    VITA_VPK="$HERE/$VITA_VPK"
fi

RED=$'\033[0;31m'; GRN=$'\033[0;32m'; YEL=$'\033[1;33m'; BLU=$'\033[0;34m'; NC=$'\033[0m'
step() { printf "\n%s==>%s %s\n" "$BLU" "$NC" "$*"; }
info() { printf "    %s[INFO]%s %s\n" "$GRN" "$NC" "$*"; }
err()  { printf "    %s[FAIL]%s %s\n" "$RED" "$NC" "$*" >&2; }
die()  { err "$*"; exit 1; }

step "deploy: pre-flight"
command -v python3 >/dev/null 2>&1 || die "python3 not installed"
python3 preflight.py --verify-build >/dev/null 2>&1 || true
[ -f "$UPLOADER" ] || die "missing $UPLOADER"
[ -d "$LOCAL_DATA" ] || die "missing $LOCAL_DATA/"
[ -f "$LOCAL_DATA/libminigore2.so" ] || die "missing $LOCAL_DATA/libminigore2.so"
[ -d "$LOCAL_DATA/assets" ] || die "missing $LOCAL_DATA/assets/"
[ -f "$VITA_VPK" ] || die "VPK not found: $VITA_VPK"

VPK_NAME="$(basename "$VITA_VPK")"
info "Vita: $VITA_IP:$VITA_PORT"
info "payload: $(du -sh "$LOCAL_DATA" | cut -f1) in $LOCAL_DATA"
info "VPK: $VITA_VPK ($(du -h "$VITA_VPK" | cut -f1))"

step "deploy: create remote directories"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --mkdir "$REMOTE_DATA" --mkdir "$REMOTE_VPK" \
    || die "could not connect or create remote directories"
info "created $REMOTE_DATA and $REMOTE_VPK"

step "deploy: upload game data -> $REMOTE_DATA"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --mirror "$LOCAL_DATA" "$REMOTE_DATA" || die "data upload failed"
info "data upload complete"

step "deploy: upload VPK -> $REMOTE_VPK$VPK_NAME"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --put "$VITA_VPK" "$REMOTE_VPK$VPK_NAME" || die "VPK upload failed"
info "VPK upload complete"

info "all done - install $REMOTE_VPK$VPK_NAME and check $REMOTE_DATA/log.txt"
EOF
ok "deploy.sh written"

# ---------------------------------------------------------------- 6. build
step "7/8 - building the VPK"

case "$BUILD_DIR" in /*) ;; *) BUILD_DIR="$HERE/${BUILD_DIR#./}" ;; esac
BUILD_DIR="$(python3 -c 'import pathlib,sys; print(pathlib.Path(sys.argv[1]).resolve())' "$BUILD_DIR")" || die "could not resolve build directory"
case "$BUILD_DIR" in "$HERE"/*) ;; *) die "build directory must remain inside the workspace" ;; esac

if [ -f "$BUILD_DIR/CMakeCache.txt" ]; then
    cache_source="$(sed -n 's/^CMAKE_HOME_DIRECTORY:INTERNAL=//p' "$BUILD_DIR/CMakeCache.txt" | head -n1)"
    cache_dir="$(sed -n 's/^CMAKE_CACHEFILE_DIR:INTERNAL=//p' "$BUILD_DIR/CMakeCache.txt" | head -n1)"
    expected_cache_dir="$(cd "$BUILD_DIR" && pwd)"
    if [ "$cache_source" != "$HERE" ] || [ "$cache_dir" != "$expected_cache_dir" ]; then
        stale="${BUILD_DIR%/}-stale-cache-$(date -u +%Y%m%d-%H%M%S)"
        [ ! -e "$stale" ] || die "refusing to overwrite $stale"
        mv -- "$BUILD_DIR" "$stale" || die "could not preserve incompatible cache"
        info "preserved incompatible generated build directory as $stale"
    fi
fi

case "$VPK_NAME" in */*|*..*) die "VPK name must be a simple filename" ;; esac
cmake -B "$BUILD_DIR" -S . \
    -DMINIGORE2_BUILD_TAG="$BUILD_TAG" \
    -DMINIGORE2_VPK_NAME="$VPK_NAME" \
    -DMINIGORE2_VERBOSE_DIAGNOSTICS="${MINIGORE2_VERBOSE_DIAGNOSTICS:-OFF}" \
    -DMINIGORE2_PROFILE_DIAGNOSTICS="$PROFILE_DIAGNOSTICS" \
    -DMINIGORE2_MSAA_2X="$MSAA_2X" \
    -DMINIGORE2_EXPERIMENTAL_60FPS="${MINIGORE2_EXPERIMENTAL_60FPS:-OFF}" \
    -DMINIGORE2_ASTRA_SFX_DIAG="${ASTRA_SFX_DIAG:-OFF}" || die "cmake configure failed"
cmake --build "$BUILD_DIR" --clean-first -j"$(nproc 2>/dev/null || echo 2)" || die "build failed"

[ -f "$BUILD_DIR/$VPK_NAME" ] || die "build produced no $BUILD_DIR/$VPK_NAME"
[ -f "$BUILD_DIR/$VPK_NAME" ] || die "build produced no $BUILD_DIR/$VPK_NAME"
ok "built $BUILD_DIR/$VPK_NAME ($(du -h "$BUILD_DIR/$VPK_NAME" | cut -f1))"
stat -c 'VPK timestamp=%y size=%s bytes' "$BUILD_DIR/$VPK_NAME"
sha256sum "$BUILD_DIR/$VPK_NAME"
python3 preflight.py --record-build --build-dir "${BUILD_DIR#"$HERE"/}" --vpk-name "$VPK_NAME" || die "build verification failed"

ok "build and pre-flight complete; FTP deployment is a separate operation and was not run"
exit 0
