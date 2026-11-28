from pathlib import Path
r=Path('.')
p=r/'main.c';s=p.read_text();s=s.replace('void forced_android_log_print(', 'int forced_android_log_print(').replace('    vsnprintf(msg, sizeof(msg), fmt, ap);','    int result = vsnprintf(msg, sizeof(msg), fmt ? fmt : "", ap);').replace('    vita_log("[LOGCAT] prio=%d %s: %s", prio, tag ? tag : "?", msg);\n}', '    vita_log("[LOGCAT] prio=%d %s: %s", prio, tag ? tag : "?", msg);\n    return result;\n}\n\nint forced_android_log_write(int prio, const char *tag, const char *text)\n{\n    return forced_android_log_print(prio, tag, "%s", text ? text : "");\n}')
s=s.replace('"__android_log_write", (uintptr_t)&forced_android_log_print','"__android_log_write", (uintptr_t)&forced_android_log_write').replace('v5-boot-audio-input','v6-audit-assets-audio-clock')
s=s.replace('void vita_log(const char *fmt, ...)\n{','void vita_log(const char *fmt, ...) __attribute__((format(printf, 1, 2)));\nvoid vita_log(const char *fmt, ...)\n{');p.write_text(s)
p=r/'ndk_shim.c';s=p.read_text().replace('extern void forced_android_log_print(', 'extern int forced_android_log_print(').replace('#define ASSET_ROOT', 'extern int forced_android_log_write(int, const char *, const char *);\n\n#define ASSET_ROOT',1).replace('"__android_log_write",         (uintptr_t)&forced_android_log_print','"__android_log_write",         (uintptr_t)&forced_android_log_write')
s=s.replace('static int g_exit_requested', 'static _Atomic int g_exit_requested').replace('i + nl <= hl','i <= hl - nl')
s=s.replace('    snprintf(path, sizeof(path), "%s/%s", ASSET_ROOT, filename);','    int path_len = snprintf(path, sizeof(path), "%s/%s", ASSET_ROOT, filename);\n    if (path_len < 0 || (size_t)path_len >= sizeof(path)) return NULL;')
s=s.replace('    fseek(f, 0, SEEK_SET);\n    a->size = end > 0 ? (size_t)end : 0;', '    if (end < 0 || end > INT32_MAX || fseek(f, 0, SEEK_SET) != 0) { fclose(f); free(a); return NULL; }\n    a->size = (size_t)end;')
s=s.replace('        if (a->size && fread(a->buf, 1, a->size, f) != a->size)\n            vita_log("[ASSET WARN] short read: %s", filename);', '        if (a->size && fread(a->buf, 1, a->size, f) != a->size) {\n            vita_log("[ASSET ERROR] short read: %s", filename);\n            fclose(f); free(a->buf); free(a); return NULL;\n        }')
a=s.index('const void *AAsset_getBuffer');b=s.index('int AAsset_openFileDescriptor',a)
s=s[:a]+'''const void *AAsset_getBuffer(AAsset *asset)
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
        if (!a->fp || fseek(a->fp, (long)a->pos, SEEK_SET)) return -1;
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

'''+s[b:]
a=s.index('#define PTE_ATTR_MAGIC');b=s.index('/* ------------------------------------------------ fake JavaVM',a)
s=s[:a]+'''#define PTE_STACK_MIN     0x8000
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
        int policy;
        struct sched_param param;
        if (!r) r = pthread_attr_getschedpolicy(attr, &policy);
        if (!r) r = pthread_attr_setschedpolicy(&own, policy);
        if (!r) r = pthread_attr_getschedparam(attr, &param);
        if (!r) r = pthread_attr_setschedparam(&own, &param);
        int inherit;
        if (!r) r = pthread_attr_getinheritsched(attr, &inherit);
        if (!r) r = pthread_attr_setinheritsched(&own, inherit);
    }
    if (!r) r = pthread_attr_setstacksize(&own, PTE_STACK_DEFAULT);
    if (!r) r = pthread_create(tid, &own, fn, arg);
    pthread_attr_destroy(&own);
    vita_log("[PTH ] pthread_create stack=0x%X result=%d", PTE_STACK_DEFAULT, r);
    return r;
}

'''+s[b:]
a=s.index('int    shim_nanosleep');b=s.index('long   shim_syscall',a)
s=s[:a]+'''/* Android clock IDs differ from newlib even though both use 32-bit time_t. */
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

'''+s[b:]
s=s.replace('D(open), D(lseek), D(clock_gettime),','D(open), D(lseek), {"clock_gettime", (uintptr_t)&shim_clock_gettime},')
p.write_text(s)
