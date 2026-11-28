from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();a=s.index('static uint64_t g_rng');b=s.index('static void *shim_memmem',a);s=s[:a]+'''/* POSIX 48-bit LCG: seed=(uint32(seed)<<16)|0x330e, return state>>17.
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
'''+s[b:];p.write_text(s)
p=Path('main.c');p.write_text(p.read_text().replace('v8-stick-origin-input-trace','v9-rng-audio-trace'))
p=Path('opensl_audio.c');s=p.read_text();s=s.replace('static SLresult create_player(', 'static SLresult create_player_impl(',1);idx=s.index('static SLresult position(');s=s[:idx]+'''static SLresult create_player(SLEngineItf self, SLObjectItf *out, SLDataSource *src, SLDataSink *sink, SLuint32 n, const SLInterfaceID *ids, const SLboolean *req) {
    SLresult result=create_player_impl(self,out,src,sink,n,ids,req);
    if(result)vita_log("[AUDIO] CreateAudioPlayer rejected: result=%u interfaces=%u mix_realized=%u",(unsigned)result,(unsigned)n,(unsigned)mix_realized);
    return result;
}
'''+s[idx:];p.write_text(s)
p=Path('PROJECT_STATUS.md');p.write_text('''# v9 random-number correction — 2026-11-27

Build tag: `v9-rng-audio-trace`. The latest v8 run stopped at 240 completed
swaps after 236 input events. Audio output continued for minutes, and queued
input accumulated. Sampled touchscreen events have plausible coordinates and
DOWN/MOVE actions; user reports initial tutorial movement works.

Found a definite libc compatibility bug: old lrand48 returned state>>40 from
a 64-bit state, producing at most 24 bits despite a 31-bit API. Replaced the
generator and seeding with the POSIX 48-bit LCG, protected across threads.
Host regression compares exact sequences to libc lrand48 for positive and
negative 32-bit seeds and checks the upper output range. This could affect
engine random selection/rejection loops; causation of the shooting/damage
freeze remains unverified. No gameplay bypass or hardcoded address patch.

Added explicit logging of unsuccessful OpenSL player creation so silent
failure paths are visible in the next test. Existing input/render/audio
progress diagnostics retained. No separate touchscreen cure is claimed.

'''+p.read_text())
p=Path('package_sources.py');s=p.read_text().replace('minigore2-v8-input-sources.zip','minigore2-v9-rng-sources.zip').replace('diagnostics/v8-build.log','diagnostics/v9-build.log').replace("'test_looper.py',", "'test_looper.py', 'test_rng.py',");p.write_text(s)
