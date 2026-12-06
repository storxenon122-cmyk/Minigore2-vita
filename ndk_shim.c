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
#ifndef MINIGORE2_VERBOSE_DIAGNOSTICS
#define MINIGORE2_VERBOSE_DIAGNOSTICS 0
#endif
#ifndef MINIGORE2_PROFILE_DIAGNOSTICS
#define MINIGORE2_PROFILE_DIAGNOSTICS 0
#endif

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
#define AMOTION_EVENT_AXIS_X                 0
#define AMOTION_EVENT_AXIS_Y                 1
#define AMOTION_EVENT_AXIS_PRESSURE           2
#if defined(__arm__) && !defined(__aarch64__)
#define NDK_AAPCS __attribute__((pcs("aapcs")))
#else
#define NDK_AAPCS
#endif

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

/* BOOT-01: bounded startup asset accounting lives in main.c so ndk_shim.c keeps
 * one small extern surface. `boot01_asset_note` is a no-op until main() enables
 * tracking, and `boot01_tracking()` gates the clock read so steady-state cost is
 * a single compare. */
extern int boot01_tracking(void);
extern void boot01_asset_note(const char *path, uint64_t bytes,
                              uint64_t elapsed_us, int ok);
extern uint64_t boot01_clock_us(void);

/* The open path with no instrumentation or allocation changes: returns the asset
 * and reports success/size through `out` so the timed wrapper stays shape-free.
 * Behaviour and error messages are byte-for-byte the MEM-02 ones. */
static AAsset *asset_open_inner(const char *filename, int mode, int *ok, uint64_t *bytes)
{
    char       path[512];
    VitaAsset *a;
    FILE      *f;
    long       end;
    int        path_len;

    *ok = 0;
    *bytes = 0;

    if (!filename || !*filename) {
        vita_log("[ASSET ERROR] AAssetManager_open() with empty filename");
        return NULL;
    }
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    vita_log("[ASSET] Opening: %s (mode %d)", filename, mode);
#endif

    path_len = snprintf(path, sizeof(path), "%s/%s", ASSET_ROOT, filename);
    if (path_len < 0 || (size_t)path_len >= sizeof(path)) return NULL;

    if (mode == AASSET_MODE_BUFFER) {
        /* BOOT-01: the whole payload is wanted up front, so read it straight into
         * the destination with one descriptor instead of running it through a
         * stdio FILE* (extra allocation + extra buffer copy) into a heap buffer.
         * Identical bytes, identical failure handling, strictly less work. */
        int   fd;
        off_t sz;
        void *buf;

        fd = open(path, O_RDONLY);
        if (fd < 0) {
            int e = errno;                 /* record the real errno before logging */
            vita_log("[ASSET ERROR] Not found: %s -> %s errno=%d (%s)",
                     filename, path, e, e == ENOENT ? "ENOENT (optional/probe or missing)"
                                                    : "RESOURCE ERROR");
            return NULL;
        }
        sz = lseek(fd, 0, SEEK_END);
        if (sz < 0 || sz > INT32_MAX || lseek(fd, 0, SEEK_SET) != 0) {
            if (sz < 0) { int e = errno;
                vita_log("[ASSET ERROR] size query failed: %s errno=%d (%s)",
                         filename, e, e == ENOENT ? "ENOENT (optional/probe or missing)"
                                                 : "RESOURCE ERROR"); }
            close(fd);
            return NULL;
        }
        a = (VitaAsset *)calloc(1, sizeof(*a));
        if (!a) { close(fd); return NULL; }
        a->size = (size_t)sz;
        a->pos  = 0;
        a->mode = mode;
        a->fp   = NULL;
        memcpy(a->path, path, (size_t)path_len + 1);
        buf = malloc(a->size ? a->size : 1);
        if (!buf) { close(fd); free(a); return NULL; }
        a->buf = (uint8_t *)buf;
        {
            size_t off = 0;
            while (off < a->size) {
                ssize_t got = read(fd, (uint8_t *)buf + off, a->size - off);
                if (got < 0 && errno == EINTR) continue;
                if (got < 0) {
                    vita_log("[ASSET ERROR] read failed: %s errno=%d", filename, errno);
                    close(fd); free(a->buf); free(a); return NULL;
                }
                if (got == 0) {
                    vita_log("[ASSET ERROR] short read: %s", filename);
                    close(fd); free(a->buf); free(a); return NULL;
                }
                off += (size_t)got;
            }
        }
        close(fd);
        *ok = 1; *bytes = a->size;
        return (AAsset *)a;
    }

    f = fopen(path, "rb");
    if (!f) {
        /* Stage 5 (MEM-1): record the real errno so an expected optional-fallback
         * probe (ENOENT for a missing variant) is distinguishable from a genuine
         * EIO / ENFILE / EMFILE / ENOMEM resource failure. */
        int e = errno;
        vita_log("[ASSET ERROR] Not found: %s -> %s errno=%d (%s)",
                 filename, path, e, e == ENOENT ? "ENOENT (optional/probe or missing)"
                                                : "RESOURCE ERROR");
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
    a->fp   = f;
    *ok = 1; *bytes = a->size;
    return (AAsset *)a;
}

AAsset *AAssetManager_open(AAssetManager *mgr, const char *filename, int mode)
{
    int      ok = 0;
    uint64_t bytes = 0;
    uint64_t t0, t1;
    int      tracking;

    (void)mgr;

    if (!filename || !*filename) {
        vita_log("[ASSET ERROR] AAssetManager_open() with empty filename");
        return NULL;
    }

    /* One clock read before and one after, only while startup is being tracked. */
    tracking = boot01_tracking();
    t0 = tracking ? boot01_clock_us() : 0;
    AAsset *a = asset_open_inner(filename, mode, &ok, &bytes);
    int result_errno=errno;
    t1 = tracking ? boot01_clock_us() : 0;
    if (tracking) {
        boot01_asset_note(filename, ok ? bytes : 0,
                          t1 > t0 ? t1 - t0 : 0, ok);
    }
    errno=result_errno;
    return a;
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

/* Bounded, always-on asset-descriptor ledger (Stage 5, AUD-FD-2).
 * A fixed 64-slot table, O(slots) only on acquire/release of an asset
 * descriptor (rare: once per music track), guarded by a spin lock. The
 * counters are always maintained; the verbose per-op lines and the
 * periodic [FD] summary are rate-limited. No per-read logging. */
#define ASSET_FD_TRACK_CAP 64
typedef struct { int fd; int active; } AssetFdTrack;
static AssetFdTrack g_asset_fd_tracks[ASSET_FD_TRACK_CAP];
static atomic_flag g_asset_fd_gate = ATOMIC_FLAG_INIT;
static unsigned g_asset_fd_opened, g_asset_fd_closed, g_asset_fd_outstanding;
static unsigned g_asset_fd_high_water, g_asset_fd_close_failed, g_asset_fd_untracked;
static unsigned g_asset_fd_open_failed;

static void asset_fd_lock(void)
{
    while (atomic_flag_test_and_set_explicit(&g_asset_fd_gate, memory_order_acquire)) {}
}
static void asset_fd_unlock(void)
{
    atomic_flag_clear_explicit(&g_asset_fd_gate, memory_order_release);
}
static void asset_fd_track_open(int fd)
{
    asset_fd_lock();
    for (unsigned i = 0; i < ASSET_FD_TRACK_CAP; ++i) {
        if (!g_asset_fd_tracks[i].active) {
            g_asset_fd_tracks[i].fd = fd;
            g_asset_fd_tracks[i].active = 1;
            ++g_asset_fd_opened;
            if (++g_asset_fd_outstanding > g_asset_fd_high_water)
                g_asset_fd_high_water = g_asset_fd_outstanding;
            asset_fd_unlock();
            return;
        }
    }
    ++g_asset_fd_untracked;
    asset_fd_unlock();
}
static void asset_fd_track_close(int fd, int result)
{
    asset_fd_lock();
    for (unsigned i = 0; i < ASSET_FD_TRACK_CAP; ++i) {
        if (g_asset_fd_tracks[i].active && g_asset_fd_tracks[i].fd == fd) {
            if (result == 0) {
                g_asset_fd_tracks[i].active = 0;
                ++g_asset_fd_closed;
                if (g_asset_fd_outstanding) --g_asset_fd_outstanding;
            } else {
                ++g_asset_fd_close_failed;
            }
            asset_fd_unlock();
            return;
        }
    }
    asset_fd_unlock();
}

/* Bounded one-line summary of the asset-descriptor ledger. Never allocates. */
int ndk_shim_asset_fd_report(char *out, int cap)
{
    asset_fd_lock();
    int n = snprintf(out, (size_t)(cap > 0 ? cap : 0),
        "[FD] asset-descriptors opened=%u closed=%u live_owned=%u peak_owned=%u "
        "failed_open=%u failed_close=%u untracked_slots=%u",
        g_asset_fd_opened, g_asset_fd_closed, g_asset_fd_outstanding,
        g_asset_fd_high_water, g_asset_fd_open_failed, g_asset_fd_close_failed,
        g_asset_fd_untracked);
    int live = (int)g_asset_fd_outstanding;
    asset_fd_unlock();
    return n < 0 ? -1 : live;      /* also returns the live count to the caller */
}

int AAsset_openFileDescriptor(AAsset *asset, int32_t *start, int32_t *len)
{
    VitaAsset *v = (VitaAsset *)asset;
    /* The original ARM engine passes two 4-byte fields. Never store 8 bytes. */
    if (start) *start = 0;
    if (len) *len = 0;
    if (!v || !v->path[0] || v->size > INT32_MAX) return -1;
    /* Separate open file description: closing AAsset must not invalidate fd.
       Ownership: opened here, handed to the engine, then to the audio player,
       which now closes it exactly once at stream teardown (owns_fd). The
       cursor is saved/restored by that reader (opensl ms_read_at). */
    int fd = open(v->path, O_RDONLY);
    if (fd < 0) {
        int e = errno;                 /* record the real errno before any logging */
        asset_fd_lock(); ++g_asset_fd_open_failed; asset_fd_unlock();
        vita_log("[ASSET ERROR] openFileDescriptor open('%s') failed errno=%d", v->path, e);
        return -1;
    }
    asset_fd_track_open(fd);
    if (len) *len = (int32_t)v->size;
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    {
        char fdl[168];
        if (ndk_shim_asset_fd_report(fdl, (int)sizeof(fdl)) >= 0)
            vita_log("[ASSET] FD32 acquired fd=%d len=%u | %s", fd, (unsigned)v->size, fdl);
    }
#endif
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
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    vita_log("[ASSET] openDir: %s", full);
#endif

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
static _Atomic int g_gameplay_input=1, g_synthetic_active, g_input_busy;
void ndk_set_gameplay_input(int enabled){g_gameplay_input=enabled;}
/* COMPAT-02A: the loader's scheduler catch-up is allowed only while this is
 * active gameplay input, so it can never run a simulation update across a
 * menu, pause, overlay or shop transition. Read-only, atomic, no clock. */
int ndk_gameplay_input_active(void) {
    return __atomic_load_n(&g_gameplay_input, __ATOMIC_ACQUIRE);
}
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
int ndk_input_menu_ready(void){return !g_input_busy && !g_synthetic_active && g_ev_head==g_ev_tail;}
static VitaInputEvent *g_cur = NULL;
/* Consumer-thread state. The engine folds all pending events into one touch
 * state before updating gameplay; never erase DOWN/UP with a later snapshot. */
static int g_input_delivered;
void ndk_input_frame_complete(void) { g_input_delivered = 0; }
static int input_ready(void) {
    return !g_input_delivered && g_ev_head != g_ev_tail;
}

static int pipe_has_data(void);
#if MINIGORE2_PROFILE_DIAGNOSTICS
static _Atomic int diag_looper_thread;
#endif

/* ------------------------------------------------------------ ALooper */
ALooper *ALooper_prepare(int opts)
{
#if MINIGORE2_PROFILE_DIAGNOSTICS
    diag_looper_thread = sceKernelGetThreadId();
#endif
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
#if MINIGORE2_PROFILE_DIAGNOSTICS
static _Atomic unsigned diag_poll_zero, diag_poll_positive, diag_poll_negative;
static _Atomic unsigned diag_poll_input, diag_poll_timeout, diag_poll_wake, diag_poll_wait_calls;
static _Atomic uint64_t diag_poll_wait_us;
static void diag_poll_result(int timeout_ms, int result)
{
    if (timeout_ms == 0) ++diag_poll_zero;
    else if (timeout_ms > 0) ++diag_poll_positive;
    else ++diag_poll_negative;
    if (result >= 0) ++diag_poll_input;
    else if (result == ALOOPER_POLL_TIMEOUT) ++diag_poll_timeout;
    else if (result == ALOOPER_POLL_WAKE) ++diag_poll_wake;
}
#endif
int ALooper_pollAll(int timeout_ms, int *out_fd, int *out_events, void **out_data)
{
    LooperReg *reg;
    ++diag_polls;

    if (ndk_exit_requested()) {
#if MINIGORE2_PROFILE_DIAGNOSTICS
        diag_poll_result(timeout_ms, ALOOPER_POLL_WAKE);
#endif
        return ALOOPER_POLL_WAKE;
    }

    if (pipe_has_data()) {
        reg = find_ident(LOOPER_ID_MAIN);
        if (reg) {
            if (out_fd)     *out_fd = reg->fd;
            if (out_events) *out_events = ALOOPER_EVENT_INPUT;
            if (out_data)   *out_data = reg->data;
#if MINIGORE2_PROFILE_DIAGNOSTICS
            diag_poll_result(timeout_ms, reg->ident);
#endif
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
#if MINIGORE2_PROFILE_DIAGNOSTICS
                diag_poll_result(timeout_ms, g_iq[i].ident);
#endif
                return g_iq[i].ident;
            }
        }
    }

    if (timeout_ms != 0 && !g_input_delivered) {
        if (timeout_ms < 0) {
            while (!pipe_has_data() && g_ev_head == g_ev_tail && !ndk_exit_requested()) {
                sceKernelDelayThread(2000);
#if MINIGORE2_PROFILE_DIAGNOSTICS
                ++diag_poll_wait_calls;
                diag_poll_wait_us += 2000;
#endif
            }
            return ALooper_pollAll(0, out_fd, out_events, out_data);
        }
        /* Wake promptly on arriving work and avoid signed millisecond overflow. */
        int remaining=timeout_ms;
        while(remaining>0 && !pipe_has_data() && g_ev_head==g_ev_tail && !ndk_exit_requested()) {
            int slice=remaining>2 ? 2 : remaining;
            sceKernelDelayThread((unsigned)slice*1000);
#if MINIGORE2_PROFILE_DIAGNOSTICS
            ++diag_poll_wait_calls;
            diag_poll_wait_us += (unsigned)slice * 1000u;
#endif
            remaining-=slice;
        }
        return ALooper_pollAll(0, out_fd, out_events, out_data);
    }

    if (out_fd)     *out_fd = -1;
    if (out_events) *out_events = 0;
    if (out_data)   *out_data = NULL;
#if MINIGORE2_PROFILE_DIAGNOSTICS
    diag_poll_result(timeout_ms, ALOOPER_POLL_TIMEOUT);
#endif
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
size_t AMotionEvent_getHistorySize(const AInputEvent *e) { (void)e; return 0; }
float NDK_AAPCS AMotionEvent_getAxisValue(
    const AInputEvent *e, int32_t axis, size_t pointer_index)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || v->type != AINPUT_EVENT_TYPE_MOTION || v->nptr <= 0 ||
        v->nptr > MAX_PTR || pointer_index >= (size_t)v->nptr)
        return 0.0f;
    if (axis == AMOTION_EVENT_AXIS_X) return v->x[pointer_index];
    if (axis == AMOTION_EVENT_AXIS_Y) return v->y[pointer_index];
    return 0.0f;
}
float NDK_AAPCS AMotionEvent_getHistoricalAxisValue(
    const AInputEvent *e, int32_t axis, size_t pointer_index, size_t history_index)
{
    (void)e; (void)axis; (void)pointer_index; (void)history_index;
    return 0.0f;
}
float __attribute__((pcs("aapcs"))) AMotionEvent_getHistoricalX(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h; return 0.0f; }
float __attribute__((pcs("aapcs"))) AMotionEvent_getHistoricalY(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h; return 0.0f; }
float __attribute__((pcs("aapcs"))) AMotionEvent_getX(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || v->type != AINPUT_EVENT_TYPE_MOTION || v->nptr <= 0 ||
        v->nptr > MAX_PTR || p >= (size_t)v->nptr) return 0.0f;
    return v->x[p];
}
float __attribute__((pcs("aapcs"))) AMotionEvent_getY(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || v->type != AINPUT_EVENT_TYPE_MOTION || v->nptr <= 0 ||
        v->nptr > MAX_PTR || p >= (size_t)v->nptr) return 0.0f;
    return v->y[p];
}
int32_t AMotionEvent_getPointerCount(const AInputEvent *e)
{ return e ? ((const VitaInputEvent *)e)->nptr : 0; }
int32_t AMotionEvent_getPointerId(const AInputEvent *e, size_t p)
{
    const VitaInputEvent *v = (const VitaInputEvent *)e;
    if (!v || v->type != AINPUT_EVENT_TYPE_MOTION || v->nptr <= 0 ||
        v->nptr > MAX_PTR || p >= (size_t)v->nptr) return 0;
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
        while((int)((p->head+1)%sizeof(p->buf))==p->tail && p->read_open && p->write_open)sceKernelWaitCond(p->cond,NULL);
        if(!p->read_open || !p->write_open){errno=!p->read_open?EPIPE:EBADF;if(!result)result=-1;break;}
        p->buf[p->head]=((const uint8_t *)buf)[result++];p->head=(int)((p->head+1)%sizeof(p->buf));--n;
        sceKernelSignalCondAll(p->cond);
    }
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
int shim_close(int fd) {
    if(fd<PIPE_FD_BASE) {
        int result=close(fd);
        asset_fd_track_close(fd,result);   /* Stage 5: always-on ledger update */
        return result;
    }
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
#include "mem01_sample.h"
#include "mem02_policy.h"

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
    size_t slack=mem02_slack(a,n);
    p = memalign(a, n + slack);
    if (!p) {
        int saved_errno=errno;
#ifdef __arm__
        extern void minz_heap_snapshot(uintptr_t, size_t, int);
        minz_heap_snapshot((uintptr_t)__builtin_return_address(0),
                          n + slack, saved_errno);
#endif
        vita_log("[MEM ] memalign(align=0x%X, size=0x%X) -> NULL",
                 (unsigned)a, (unsigned)n);
        errno=saved_errno;
        return NULL;
    }
    /* Android's memalign does not zero.  We do, so that a missing engine
     * initialisation shows up as a clean 0 instead of heap garbage. */
    memset(p, 0, n + slack);
    mem01_add(p,n,slack);

    unsigned sequence = __sync_add_and_fetch(&g_memalign_logs, 1);
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    if (sequence <= 32 || (sequence % 256) == 0)
        vita_log("[MEM ] memalign(align=0x%X, size=0x%X) -> 0x%08X",
                 (unsigned)a, (unsigned)n, (unsigned)(uintptr_t)p);
#else
    (void)sequence;
#endif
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
        mem01_free(ptr);
        return NULL;
    }
    if (n > MEMALIGN_MAX) {
        errno = ENOMEM;
        return NULL;
    }

    /* A failed realloc keeps ownership, but deliberately drops this sample. */
    mem01_remove(ptr,1);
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
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    if (first)
        vita_log("[MEM ] PROBE __aeabi_memset4(dest=0x%08X, n=%u, c=0x%X) "
                 "-> memset(dest, c, n)", (unsigned)(uintptr_t)dest,
                 (unsigned)n, (unsigned)c);
#else
    (void)first;
#endif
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
    {"AMotionEvent_getAxisValue",      (uintptr_t)&AMotionEvent_getAxisValue},
    {"AMotionEvent_getHistoricalAxisValue", (uintptr_t)&AMotionEvent_getHistoricalAxisValue},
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
    {"free", (uintptr_t)&mem01_free},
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
    /* A MOVE flood must leave room for all eight active pointers to release.
     * Do not overwrite published slots: the consumer may be reading one. */
    int pending = (g_ev_head - g_ev_tail + EVQ) % EVQ;
    if (e->action == AMOTION_EVENT_ACTION_MOVE && pending >= EVQ-1-MAX_PTR)
        return 0;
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
    if (slot < 0 || slot >= MAX_PTR) return;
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
    if(!ev_push(&e)) {
        static unsigned rejected;
        unsigned n=++rejected;
        if(n<=8 || n%256==0)
            vita_log("[INPUT QUEUE] rejected=%u slot=%d action=%d pending=%d",n,slot,e.action,
                (g_ev_head-g_ev_tail+EVQ)%EVQ);
        g_ptr[slot]=old;return;
    }
    if(e.action != AMOTION_EVENT_ACTION_MOVE) {
        static unsigned transitions;
        unsigned n=++transitions;
        if(n<=64 || n%128==0)
            vita_log("[INPUT SYNTH] seq=%u slot=%d action=%d pointers=%d xy=%d,%d",n,slot,
                e.action,e.nptr,(int)g_ptr[slot].x,(int)g_ptr[slot].y);
    }
    if(!down)g_ptr[slot].active=0;
}

void ndk_input_update(void)
{
    int i;
    g_input_busy=1;

    int pad_ok=sceCtrlPeekBufferPositive(0, &g_pad, 1);
    int touch_ok=sceTouchPeek(SCE_TOUCH_PORT_FRONT, &g_touch, 1);
    /* Raw reports are logged before ID mapping or stick synthesis. Bound the
     * cost independently of jitter so a bad sample cannot flood the logger. */
    static unsigned sample;
    unsigned sample_id=++sample;
    if(sample_id<=8 || sample_id%300==0) {
        vita_log("[INPUT03 SAMPLE] poll=%u hardware_time=%llu",sample_id,
            touch_ok>0 ? (unsigned long long)g_touch.timeStamp : 0ULL);
        vita_log("[INPUT RAW] sample=%u pad_ok=%d touch_ok=%d reports=%u sticks=%u,%u,%u,%u",
            sample_id,pad_ok,touch_ok,touch_ok>0 ? (unsigned)g_touch.reportNum : 0,
            (unsigned)g_pad.lx,(unsigned)g_pad.ly,(unsigned)g_pad.rx,(unsigned)g_pad.ry);
        if(touch_ok>0) for(unsigned j=0;j<g_touch.reportNum && j<SCE_TOUCH_MAX_REPORT;++j)
            vita_log("[INPUT RAW POINT] sample=%u index=%u hardware_id=%u xy=%u,%u",sample_id,j,
                (unsigned)g_touch.report[j].id,(unsigned)g_touch.report[j].x,(unsigned)g_touch.report[j].y);
    }

    /* Producer-owned latch. A neutral sample during an overlay is a real
     * release too; requiring another one after resume stranded held sticks.
     * Snapshot the mode once so one poll cannot both disable and re-enable. */
    static int sticks_rearm, sticks_enabled=1;
    int gameplay_enabled=g_gameplay_input;
    if(!gameplay_enabled) {
        if(sticks_enabled)sticks_rearm=1;
        ptr_emit(0,0,0,0,0);ptr_emit(1,1,0,0,0);
    }
    sticks_enabled=gameplay_enabled;
    /* Do not rearm while a rejected terminal event still needs retrying. */
    if(pad_ok>0 && sticks_rearm && !g_ptr[0].active && !g_ptr[1].active &&
       abs((int)g_pad.lx-128)<24 && abs((int)g_pad.ly-128)<24 &&
       abs((int)g_pad.rx-128)<24 && abs((int)g_pad.ry-128)<24)sticks_rearm=0;
    /* Gameplay geometry/dead zones unchanged; menus use engine-thread navigation. */
    if(pad_ok>0 && gameplay_enabled && !sticks_rearm) {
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
    g_synthetic_active=g_ptr[0].active || g_ptr[1].active;
    if(touch_ok<=0){g_input_busy=0;return;} /* No new physical state. */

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
    g_input_busy=0;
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
    mem01_report();
    vita_log("[PROGRESS] looper polls=%u input_get=%u input_finish=%u input_pending=%d memalign_requests=%u",
        (unsigned)diag_polls,(unsigned)diag_input_get,(unsigned)diag_input_finish,
        (g_ev_head-g_ev_tail+EVQ)%EVQ,__atomic_load_n(&g_memalign_logs,__ATOMIC_RELAXED));
#if MINIGORE2_PROFILE_DIAGNOSTICS
    vita_log("[PROFILE] looper thread=%d poll_ms(zero/positive/negative)=%u/%u/%u results(input/timeout/wake)=%u/%u/%u waits=%u wait_us=%llu",
        (int)diag_looper_thread,(unsigned)diag_poll_zero,(unsigned)diag_poll_positive,
        (unsigned)diag_poll_negative,(unsigned)diag_poll_input,(unsigned)diag_poll_timeout,
        (unsigned)diag_poll_wake,(unsigned)diag_poll_wait_calls,
        (unsigned long long)diag_poll_wait_us);
    asset_fd_lock();
    vita_log("[PROFILE] asset_fd opened=%u closed=%u outstanding=%u high_water=%u close_failed=%u untracked=%u",
        g_asset_fd_opened,g_asset_fd_closed,g_asset_fd_outstanding,g_asset_fd_high_water,
        g_asset_fd_close_failed,g_asset_fd_untracked);
    asset_fd_unlock();
#endif
}
