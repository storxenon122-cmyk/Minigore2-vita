#!/usr/bin/env python3
"""Run actual shim bodies in an ASan/UBSan host harness (no Vita emulation)."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parent
src = (root / 'ndk_shim.c').read_text()
config = src[src.index('void AConfiguration_getLanguage('):src.index('int AConfiguration_getSdkVersion(')]
memory = '#ifndef MINIGORE2_VERBOSE_DIAGNOSTICS\n#define MINIGORE2_VERBOSE_DIAGNOSTICS 0\n#endif\n' + src[src.index('static unsigned g_memalign_logs;'):src.index('/* ----------------------------------------------------- pthread_create')]
eabi = src[src.index('void __aeabi_memclr('):src.index('/* ================================================== so_util dynlib table')]
prefix = r'''
#include <assert.h>
#include <errno.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <malloc.h>
#include <pthread.h>   /* mem01_sample.h uses pthread mutexes */
typedef struct { int dummy; } AConfiguration;
static unsigned alloc_logs;
static void vita_log(const char *fmt, ...) {
    if (strstr(fmt, "[MEM ] memalign")) ++alloc_logs;
}
'''
tests = r'''
int main(void) {
    /* mem01_report() is part of the extracted allocator section; reference it so
     * the harness stays warning-clean under -Werror. */
    assert(&mem01_report != NULL);
    unsigned char language[4] = {0xa5, 0, 0, 0x5a};
    unsigned char country[4] = {0xa5, 0, 0, 0x5a};
    AConfiguration_getLanguage(NULL, (char *)language + 1);
    AConfiguration_getCountry(NULL, (char *)country + 1);
    assert(language[0] == 0xa5 && language[1] == 'e' && language[2] == 'n' && language[3] == 0x5a);
    assert(country[0] == 0xa5 && country[1] == 'U' && country[2] == 'S' && country[3] == 0x5a);
    AConfiguration_getLanguage(NULL, NULL);
    AConfiguration_getCountry(NULL, NULL);
    void (*fill[])(void *, size_t, int) = {__aeabi_memset, __aeabi_memset4, __aeabi_memset8};
    void (*clear[])(void *, size_t) = {__aeabi_memclr, __aeabi_memclr4, __aeabi_memclr8};
    unsigned char b[272];
    for (unsigned k = 0; k < 3; ++k) {
        memset(b, 0xa5, sizeof(b));
        fill[k](b + 8, 16, 0xff);
        for (unsigned i = 0; i < sizeof(b); ++i)
            assert(b[i] == (i >= 8 && i < 24 ? 0xff : 0xa5));
        clear[k](b + 8, 16);
        for (unsigned i = 0; i < sizeof(b); ++i)
            assert(b[i] == (i >= 8 && i < 24 ? 0 : 0xa5));
    }
    for (unsigned k = 0; k < 512; ++k) {
        unsigned char *p = shim_memalign(16, 17);
        assert(p && ((uintptr_t)p % 16) == 0);
        /* MEM-02 eligible small allocation: 256-byte cushion, not 4 KB. */
        size_t pad = mem02_slack(16, 17);
        assert(pad == 256);
        for (unsigned i = 0; i < 17 + pad; ++i) assert(p[i] == 0);
        free(p);
    }
    /* and the non-eligible path still keeps the historical 4 KB cushion */
    assert(mem02_slack(16, 257) == 4096);
    assert(mem02_slack(32, 17) == 4096);
#if MINIGORE2_VERBOSE_DIAGNOSTICS
    assert(alloc_logs == 34); /* 1..32, 256, 512 */
#else
    assert(alloc_logs == 0);
#endif
    assert(shim_memalign(3, 16) == NULL && errno == EINVAL);
    assert(shim_memalign(16, SIZE_MAX) == NULL && errno == ENOMEM);
    assert(shim_malloc(SIZE_MAX) == NULL);
    assert(shim_calloc(SIZE_MAX, 2) == NULL);
    unsigned char *p = shim_malloc(16);
    assert(p);
    memset(p, 0x5a, 16);
    assert(shim_realloc(p, SIZE_MAX) == NULL);
    for (unsigned i = 0; i < 16; ++i) assert(p[i] == 0x5a);
    p = shim_realloc(p, 32);
    assert(p);
    for (unsigned i = 0; i < 16; ++i) assert(p[i] == 0x5a);
    assert(shim_realloc(p, 0) == NULL);
    puts("PASS: config canaries, EABI argument order, zeroed 4 KB slack, allocation sampling, realloc/overflow");
    return 0;
}
'''
with tempfile.TemporaryDirectory(prefix='minz-shim-test-') as td:
    path = Path(td)
    (path / 'test.c').write_text(prefix + config + memory + eabi + tests)
    exe = path / 'test'
    # -I<root>: the extracted allocator section #includes mem01_sample.h and
    # mem02_policy.h (added by MEM-01/MEM-02), which live beside this test.
    subprocess.run(['cc', '-std=gnu11', '-O1', '-g', '-Wall', '-Wextra', '-Werror',
                    '-fsanitize=address,undefined', '-fno-omit-frame-pointer',
                    '-I', str(root), str(path / 'test.c'), '-o', str(exe)], check=True)
    subprocess.run([str(exe)], check=True)
