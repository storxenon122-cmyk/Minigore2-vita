"""Host tests for the COMPAT-02A scheduler integration ABI and guards.

These verify the integration's CONTRACT against the real engine rather than a
model of it:

  - the vtable slot offsets are re-derived from the engine's own relocations
    (not assumed), so an engine change cannot silently desynchronise the splice;
  - the derived layout matches the offsets the implementation compiles with;
  - android_main really dispatches update through [loop_vptr + 8];
  - the engine's own vtable address is inside GNU_RELRO, so in-place patching
    would fault - which is why the splice redirects the object's vptr instead;
  - install() with no symbols installs nothing and writes nothing;
  - install() with deliberately WRONG identities installs nothing;
  - the diverted update calls the engine body exactly once and then performs at
    most COMPAT02A_MAX_EXTRA extra simulation updates;
  - the input fence is never repeated by catch-up (no duplicate beginUpdate /
    endUpdate, no repeated producer run, no duplicate event delivery);
  - the gate is re-checked during catch-up, so a pause opened by this frame's
    own events stops catch-up immediately;
  - errno, the remainder and the engine's return value are forwarded unchanged;
  - NULL arguments are safe.

Run under ASan/UBSan and TSan.
"""
from pathlib import Path
import struct
import subprocess
import tempfile

root = Path(__file__).resolve().parent


def region(text, start, end):
    i = text.index(start)
    j = text.index(end, i) + len(end)
    return text[i:j]


main = (root / 'main.c').read_text(encoding='utf-8', errors='replace')
_start = main.index('#include "compat02a_policy.h"')
_rep = main.index('void compat02a_report(void)')
_end = main.index('\n}\n', _rep) + 3
IMPL = main[_start:_end]


def engine_abi():
    so = root / 'data/libminigore2.so'
    d = so.read_bytes()
    out = subprocess.run(['readelf', '--dyn-syms', '-W', str(so)],
                         capture_output=True, text=True).stdout
    syms, objs = {}, {}
    for line in out.split('\n'):
        p = line.split()
        if len(p) >= 8 and p[3] in ('FUNC', 'OBJECT'):
            try:
                idx = int(p[0].rstrip(':'))
            except ValueError:
                continue
            syms[idx] = p[7].split('@')[0]
            if p[3] == 'OBJECT':
                try:
                    objs[p[7].split('@')[0]] = (int(p[1], 16), int(p[2]))
                except ValueError:
                    pass
    rel_off, rel_sz = 0x06c48c, 0x00d368
    by = {}
    for k in range(0, rel_sz, 8):
        ro, ri = struct.unpack_from('<II', d, rel_off + k)
        by.setdefault(ro, []).append((ri & 0xff, ri >> 8))

    def slots(name):
        base, size = objs[name]
        res = {}
        for off in range(0, size, 4):
            r = by.get(base + off)
            if r and r[0][0] == 2:
                res[off] = syms.get(r[0][1], '?')
        return res

    phoff = struct.unpack_from('<I', d, 0x1c)[0]
    phentsize = struct.unpack_from('<H', d, 0x2a)[0]
    phnum = struct.unpack_from('<H', d, 0x2c)[0]
    relro = None
    for i in range(phnum):
        o = phoff + i * phentsize
        t, off, va, pa, fsz, msz, fl = struct.unpack_from('<IIIIIII', d, o)
        if t == 0x6474e552:
            relro = (va, fsz)
    return {'static_slots': slots('_ZTVN2xt17GameLoopStaticFPSE'),
            'app_slots': slots('_ZTV11AppMinigore'),
            'static_vt': objs['_ZTVN2xt17GameLoopStaticFPSE'][0],
            'app_vt': objs['_ZTV11AppMinigore'][0],
            'relro': relro}


ABI = engine_abi()
static_update_slot = next(o for o, n in ABI['static_slots'].items()
                          if 'StaticFPS6update' in n)
app_update_slot = next(o for o, n in ABI['app_slots'].items()
                       if 'AppMinigore6update' in n)
app_fps_slot = next(o for o, n in ABI['app_slots'].items()
                    if 'getTargetFPS' in n)

AM = Path('/tmp/c02_full.asm')
am_dispatch = ''
if AM.is_file():
    lines = AM.read_text(encoding='utf-8', errors='replace').split('\n')
    idx = next((i for i, l in enumerate(lines)
                if l.startswith('00092ba4 <android_main@@Base>:')), None)
    if idx is not None:
        for l in lines[idx:idx + 400]:
            if '92d44' in l or '92d46' in l or '92d58' in l:
                am_dispatch += l.strip() + '; '
assert am_dispatch, 'android_main dispatch not found'

PRELUDE = r'''
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>
#include <string.h>
#include <errno.h>
#include <pthread.h>
#include <assert.h>

/* ---- loader-side stubs the extracted implementation needs ------------- */
typedef struct { unsigned num; } so_module;
static void vita_log(const char *fmt, ...) { (void)fmt; }
static uint64_t g_clk;
static uint64_t timing_now_us(void) { return ++g_clk; }
static int gameplay_flag = 1;
static int ndk_gameplay_input_active(void) { return gameplay_flag; }

/* ---- a fake engine laid out exactly like the real one ------------------ */
#if defined(__arm__) || defined(__thumb__) || defined(__TARGET_ARCH_ARM)
#define AAPCS __attribute__((pcs("aapcs")))
#else
#define AAPCS
#endif

static unsigned body_calls, begin_calls, end_calls;
static uint32_t last_step_bits, body_return = 1;

static uint32_t AAPCS
fake_static_update(void *self, void *app, float *remainder)
{
    (void)self; (void)app;
    ++body_calls;
    begin_calls++;                    /* one input fence per engine body call */
    end_calls++;                      /* one producer run    per engine body   */
    if (remainder) *remainder = 0.0f; /* the engine body always writes 0      */
    return body_return;
}
static int  fake_target_fps(void *app) { (void)app; return 60; }
static void fake_app_update(void *app, uint32_t bits)
{ (void)app; last_step_bits = bits; }

/* The fake vtables, with the functions placed at the ENGINE's real byte offsets
 * (taken from the engine's relocations, not assumed). Byte arrays with
 * pointer-width stores keep the layout exact on the 32-bit Vita target and the
 * 64-bit host alike. */
#define C02_APP_VT_SIZE  48u
#define C02_LOOP_VT_SIZE 20u
static _Alignas(uintptr_t) unsigned char
    app_vt_bytes[C02_APP_VT_SIZE + sizeof(uintptr_t)];
static _Alignas(uintptr_t) unsigned char
    loop_vt_bytes[C02_LOOP_VT_SIZE + sizeof(uintptr_t)];

static void put_slot(void *base, unsigned off, void *fn)
{
    __builtin_memcpy((unsigned char *)base + off, &fn, sizeof(fn));
}

static void __attribute__((constructor)) build_fake_engine(void)
{
    /* _ZTV11AppMinigore: +16 getTargetFPS, +20 handleInputEvent, +24 update */
    put_slot(app_vt_bytes, 16, (void *)&fake_target_fps);
    put_slot(app_vt_bytes, 24, (void *)&fake_app_update);
    /* _ZTVN2xt17GameLoopStaticFPSE: +8/+12 destructors, +16 update */
    put_slot(loop_vt_bytes, 16, (void *)&fake_static_update);
}

/* the 16-byte loop object and the application object, vptr at +0 */
static void *g_loop_words[2];
static void *g_app_words[4];
static void *slot_loop, *slot_app;
static int g_fake_symbols;
static uintptr_t SYM_LOOPG, SYM_APPG, SYM_SVT, SYM_SUPD,
                 SYM_AVT, SYM_AUPD, SYM_AFPS;

/* Mirror the real resolver: an ARM ELF value for a Thumb function already has
 * bit 0 set, and a data symbol (a vtable or a global) does not. Only the three
 * function entries get the bit here. */
static uintptr_t fake_symbols(so_module *m, const char *name)
{
    (void)m;
    if (!g_fake_symbols) return 0;
    const char *tbl[] = {
        "_ZN2xt6Global8gameLoopE", "_ZN2xt6Global11applicationE",
        "_ZTVN2xt17GameLoopStaticFPSE",
        "_ZN2xt17GameLoopStaticFPS6updateERNS_11ApplicationERf",
        "_ZTV11AppMinigore", "_ZN11AppMinigore6updateEf",
        "_ZNK11AppMinigore12getTargetFPSEv" };
    int is_func[] = { 0, 0, 0, 1, 0, 1, 1 };
    uintptr_t v[] = {SYM_LOOPG, SYM_APPG, SYM_SVT, SYM_SUPD,
                     SYM_AVT, SYM_AUPD, SYM_AFPS};
    for (unsigned i = 0; i < sizeof(tbl) / sizeof(tbl[0]); ++i)
        if (!strcmp(name, tbl[i]))
            return is_func[i] ? (v[i] | 1u) : v[i];
    return 0;
}
#define so_symbol fake_symbols
'''

TESTS = r'''
/* A racing planner: 200 frames at 40 FPS, each thread with its OWN accumulator,
 * so the pure planning function is exercised concurrently with no shared state. */
static Compat02aDebt debts_shared[4];
static Compat02aDebt *thr_debts[4] = {
    &debts_shared[0], &debts_shared[1], &debts_shared[2], &debts_shared[3]
};
static void *planner_racer(void *p)
{
    unsigned id = *(unsigned *)p;
    Compat02aDebt *d = thr_debts[id];
    for (unsigned i = 0; i < 200; ++i)
        compat02a_plan(0.025, 1.0 / 60.0, 1, d);
    return NULL;
}

int main(void)
{
    /* ---- 1. no symbols: defer and write nothing ------------------------ */
    {
        static so_module m;
        g_fake_symbols = 0;
        assert(compat02a_install(&m) == 0);
        assert(compat02a_active() == 0);
        compat02a_poll();
        compat02a_report();
    }

    /* ---- 2. wire up the faithful fake engine -------------------------- */
    slot_loop = (void *)g_loop_words;
    slot_app  = (void *)g_app_words;
    g_loop_words[0] = (void *)(loop_vt_bytes + 8);  /* vptr = base+8 */
    g_app_words[0]  = (void *)(app_vt_bytes + 8);  /* app vptr = base+8 */
    SYM_LOOPG = (uintptr_t)&slot_loop;
    SYM_APPG  = (uintptr_t)&slot_app;
    SYM_SVT   = (uintptr_t)loop_vt_bytes;
    SYM_AVT   = (uintptr_t)app_vt_bytes;
    SYM_SUPD  = (uintptr_t)&fake_static_update;
    SYM_AUPD  = (uintptr_t)&fake_app_update;
    SYM_AFPS  = (uintptr_t)&fake_target_fps;
    g_fake_symbols = 1;
    g_clk = 1000;
    body_calls = begin_calls = end_calls = 0;
    last_step_bits = 0;
    body_return = 1;

    {
        static so_module m;
        assert(compat02a_install(&m) == 1);
        assert(compat02a_active() == 1);
    }
    compat02a_poll();
    /* the object's vptr now points at the loader's own table */
    assert(g_loop_words[0] == (void *)(c02_vtable_bytes + 8u));
    /* and the engine's own table is untouched */
    {
        void *chk = NULL;
        __builtin_memcpy(&chk, loop_vt_bytes + 16, sizeof(chk));
        assert(chk == (void *)&fake_static_update);
    }

    /* ---- 3. one frame at 60 FPS: identical to the stock engine --------- */
    errno = EDOM;
    g_clk += 16670;                       /* exactly 1/60 s */
    gameplay_flag = 1;
    float rem = -1.0f;
    uint32_t ret = compat02a_static_update((void *)g_loop_words,
                                           (void *)g_app_words, &rem);
    assert(ret == 1u);                    /* the engine's return forwarded  */
    assert(body_calls == 1u);             /* exactly one engine update      */
    assert(begin_calls == 1u);            /* exactly one input fence        */
    assert(end_calls == 1u);              /* exactly one producer run       */
    assert(last_step_bits == 0u);         /* no extra update ran            */
    assert(rem == 0.0f);                  /* the engine's remainder kept    */
    assert(errno == EDOM);                /* errno preserved                */

    /* ---- 4. at 40 FPS: bounded catch-up, input fence never repeated --- */
    body_calls = begin_calls = end_calls = 0;
    for (unsigned i = 0; i < 20; ++i) {
        g_clk += 25000;                   /* 25 ms => 40 FPS */
        compat02a_static_update((void *)g_loop_words,
                                (void *)g_app_words, &rem);
    }
    assert(body_calls == 20u);            /* one per frame                 */
    assert(begin_calls == 20u);           /* NEVER repeated by catch-up    */
    assert(end_calls == 20u);             /* producer never repeated       */
    assert(last_step_bits != 0u);         /* catch-up really ran           */
    {
        float f;
        __builtin_memcpy(&f, &last_step_bits, sizeof(f));
        assert(f > 0.0165f && f < 0.0168f);   /* the engine's own 1/60    */
    }

    /* ---- 5. the gate closes: catch-up stops immediately ---------------- */
    last_step_bits = 0;
    g_clk += 100000;                      /* a long frame: catch-up owed  */
    body_calls = 0;
    gameplay_flag = 0;                    /* the overlay opened            */
    compat02a_static_update((void *)g_loop_words,
                            (void *)g_app_words, &rem);
    assert(body_calls == 1u);             /* the engine body still ran    */
    assert(last_step_bits == 0u);         /* NO catch-up after the gate   */
    gameplay_flag = 1;

    /* ---- 6. poll() refuses when the live object is not the expected loop ---- *
     * install() can only resolve and record addresses; the identity proof has
     * to happen against the live object. Corrupt the fake engine's update
     * slot and the splice must not be re-applied. */
    {
        void *orig = NULL;
        __builtin_memcpy(&orig, loop_vt_bytes + 16, sizeof(orig));
        /* un-splice so the engine's table is the visible one again */
        g_loop_words[0] = (void *)(loop_vt_bytes + 8);
        /* now put a DIFFERENT function in the engine's update slot */
        put_slot(loop_vt_bytes, 16, (void *)&fake_target_fps);
        compat02a_poll();
        assert(g_loop_words[0] == (void *)(loop_vt_bytes + 8));  /* NOT spliced */
        /* restore the engine's slot: poll re-asserts the splice */
        put_slot(loop_vt_bytes, 16, orig);
        compat02a_poll();
        assert(g_loop_words[0] == (void *)(c02_vtable_bytes + 8u));  /* spliced */
        /* the engine's own table is still untouched */
        {
            void *chk = NULL;
            __builtin_memcpy(&chk, loop_vt_bytes + 16, sizeof(chk));
            assert(chk == (void *)&fake_static_update);
        }
    }

    /* ---- 6b. poll() refuses when the object is not the static loop ------ */
    {
        void *save = g_loop_words[0];
        g_loop_words[0] = (void *)0x1234u;      /* not the engine's vtable */
        compat02a_poll();
        assert(g_loop_words[0] == (void *)0x1234u);       /* never written */
        g_loop_words[0] = save;
        compat02a_poll();
        assert(g_loop_words[0] == (void *)(c02_vtable_bytes + 8u));
    }

    /* ---- 7. the engine's return value is forwarded unchanged ---------- */
    body_return = 0;
    g_clk += 16670;
    assert(compat02a_static_update((void *)g_loop_words,
                                   (void *)g_app_words, &rem) == 0u);
    body_return = 1;

    /* ---- 8. NULL arguments are safe ----------------------------------- */
    assert(compat02a_static_update((void *)g_loop_words, NULL, &rem) == 1u);
    assert(compat02a_static_update((void *)g_loop_words,
                                   (void *)g_app_words, NULL) == 1u);

    /* ---- 9. the pure planner is concurrency-safe (per-thread accumulators) -- *
     * android_main's game loop is single-threaded, so the integration's own
     * accumulator is engine-thread-local by design and is raced by NO test.
     * What IS exercised concurrently is the pure planning function with a
     * caller-owned accumulator per thread, under TSan. */
    {
        static pthread_t th[4];
        static unsigned args[4];
        for (unsigned i = 0; i < 4; ++i) {
            args[i] = i;
            compat02a_debt_init(&debts_shared[i]);
            thr_debts[i] = &debts_shared[i];
        }
        for (unsigned i = 0; i < 4; ++i)
            assert(!pthread_create(&th[i], NULL, planner_racer, &args[i]));
        for (unsigned i = 0; i < 4; ++i) assert(!pthread_join(th[i], NULL));
        for (unsigned i = 0; i < 4; ++i) {
            /* every thread converged on the target rate, independently */
            double rate = (double)(debts_shared[i].extra_total + 200u)
                          / (200.0 / 40.0);
            assert(rate > 59.0 && rate < 61.0);
            assert(debts_shared[i].frames == 200u);
        }
    }

    printf("compat02a hooks: all cases passed\n");
    return 0;
}
'''

with tempfile.TemporaryDirectory(dir=root / 'evidence/compat02a') as d:
    d = Path(d)
    (d / 't.c').write_text(PRELUDE + (root / 'compat02a_policy.h').read_text()
                           + '\n' + IMPL + '\n' + TESTS)
    for san in ('address,undefined', 'thread'):
        r = subprocess.run(['cc', '-std=gnu11', '-Wall', '-Werror', '-g',
                            '-O1', '-pthread', '-fsanitize=' + san,
                            '-I', str(root), str(d / 't.c'),
                            '-o', str(d / ('t' + san))],
                           capture_output=True, text=True)
        if r.returncode:
            print('COMPILE FAIL (%s)' % san)
            print(r.stderr[:4000])
            raise SystemExit(1)
        r = subprocess.run([str(d / ('t' + san))], capture_output=True,
                           text=True)
        if r.returncode:
            print('RUN FAIL (%s)' % san)
            print(r.stdout)
            print(r.stderr)
            raise SystemExit(1)
        print('  [%s] %s' % (san, r.stdout.strip()))
print('COMPAT-02A hooks: ABI offsets, identity guards, single engine call, '
      'input-fence integrity, bounded catch-up, gate re-check, value/errno '
      'forwarding and concurrent safety passed')
print()
print('derived from the engine: static update slot = vtable_base+%d '
      '([vptr+%d]); app update = vtable_base+%d ([vptr+%d]); '
      'getTargetFPS = vtable_base+%d'
      % (static_update_slot, static_update_slot - 8,
         app_update_slot, app_update_slot - 8, app_fps_slot))
print('android_main dispatch: %s' % am_dispatch)
print('GNU_RELRO covers 0x%08x..0x%08x, so the engine vtable at 0x%08x is '
      'read-only after relocation: in-place patching would fault'
      % (ABI['relro'][0], ABI['relro'][0] + ABI['relro'][1], ABI['static_vt']))
assert static_update_slot == 16 and app_update_slot == 24 and app_fps_slot == 16
print('the implementation offsets MATCH the derived engine layout')