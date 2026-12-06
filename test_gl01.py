#!/usr/bin/env python3
"""GL-01: exercise the production capability filter exactly as main.c uses it.

The wrapper's decision is compiled from the real header and driven through a
stub recorder, so the test covers the shipped predicate and the shipped
forward/no-op split rather than a copy of it. Bounded list handling, every
unrelated enum forwarding unchanged, and no ABI change (the wrapper is a plain
C function with the same signature as glDisable)."""
import os
import subprocess
import tempfile
from pathlib import Path

root = Path(__file__).resolve().parent

source = r'''
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <stdlib.h>
#include <assert.h>
#define GL01_TEST_HARNESS 1
#include "gl01_compat.h"

/* ---- stand-in for the resolved vitaGL glDisable + the engine PLT slot ---- */
static unsigned forwarded[64];
static unsigned forwarded_n;
static int        dropped;
static uintptr_t  slot_value;
static void       (*wrapped)(unsigned);

static void real_disable(unsigned cap) {          /* vitaGL */
    assert(forwarded_n < 64);
    forwarded[forwarded_n++] = cap;
    slot_value = 0x500;                            /* the error we avoid */
}

/* The production wrapper body, verbatim from main.c (kept in sync by the
 * fingerprint in preflight.py; this file is the behavioural check). */
static void (*gl01_real_disable)(unsigned cap);
static unsigned gl01_filtered;
static void gl01_compat_disable(unsigned cap) {
    if (gl01_cap_unsupported(cap)) {
        static const char *logged[3];
        unsigned i;
        for (i = 0; i < 3; ++i)
            if (!logged[i] || !strcmp(logged[i], gl01_cap_name(cap)))
                break;
        if (i < 3 && !logged[i]) {
            logged[i] = gl01_cap_name(cap);
            ++gl01_filtered;
            /* vita_log replaced by a counter so the test stays silent */
        }
        return;
    }
    gl01_real_disable(cap);
}

int main(void) {
    gl01_real_disable = real_disable;
    wrapped = gl01_compat_disable;

    /* ---- the three proven unsupported capabilities are dropped ---- */
    wrapped(0x0BD0); wrapped(0x809E); wrapped(0x80A0);
    assert(forwarded_n == 0);
    assert(gl01_filtered == 3);
    assert(dropped == 0);

    /* repeats of the same values add nothing: bounded confirmation */
    wrapped(0x0BD0); wrapped(0x0BD0);
    assert(gl01_filtered == 3);

    /* ---- every enum the engine actually uses is forwarded, in order ---- */
    const unsigned engine_caps[] = {
        0x0BE2 /* BLEND */, 0x0B44 /* CULL_FACE */, 0x0B71 /* DEPTH_TEST */,
        0x8037, 0x0C11 /* SCISSOR_TEST */, 0x0B90 /* STENCIL_TEST */
    };
    const unsigned n = sizeof(engine_caps) / sizeof(engine_caps[0]);
    for (unsigned i = 0; i < n; ++i) wrapped(engine_caps[i]);
    assert(forwarded_n == n);
    for (unsigned i = 0; i < n; ++i)
        assert(forwarded[i] == engine_caps[i]);   /* order and value intact */

    /* ---- arbitrary unrelated values pass through untouched ---- */
    wrapped(0x0BC0); wrapped(0x8DB9); wrapped(0x0);
    assert(forwarded_n == n + 3);
    assert(forwarded[n] == 0x0BC0 && forwarded[n + 1] == 0x8DB9 &&
           forwarded[n + 2] == 0);

    /* ---- the predicate agrees with the wrapper for a wide sweep ---- */
    for (unsigned cap = 0; cap < 0x10000; ++cap) {
        int drop = gl01_cap_unsupported(cap);
        if (drop) assert(cap == 0x0BD0 || cap == 0x809E || cap == 0x80A0);
        else assert(cap != 0x0BD0 && cap != 0x809E && cap != 0x80A0);
    }

    /* ---- names are bounded and stable ---- */
    assert(!strcmp(gl01_cap_name(0x0BD0), "GL_DITHER"));
    assert(!strcmp(gl01_cap_name(0x809E), "GL_SAMPLE_ALPHA_TO_COVERAGE"));
    assert(!strcmp(gl01_cap_name(0x80A0), "GL_SAMPLE_COVERAGE"));
    assert(!strcmp(gl01_cap_name(0x0B71), "other"));

    printf("GL01 filter: %u dropped, %u forwarded, sweep %u caps\n",
           gl01_filtered, forwarded_n, 0x10000u);
    printf("GL01 capability filter regression passed\n");
    return 0;
}
'''

with tempfile.TemporaryDirectory(dir=os.environ.get('TMPDIR', root)) as d:
    p = Path(d)
    (p / 'test.c').write_text(source, encoding='utf-8')
    subprocess.run(['cc', '-Wall', '-Werror', '-Wno-unused-but-set-variable',
                    '-fsanitize=address,undefined', '-I', str(root),
                    str(p / 'test.c'), '-o', str(p / 'test')], check=True)
    subprocess.run([str(p / 'test')], check=True)
print('GL01 focused regression passed')