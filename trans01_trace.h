/* Read-only transition telemetry. Engine layout is protected by INPUT03 guard.
 * Observations are not claims of rendering or interactive readiness. */
static uintptr_t trans_vtables[5];
static const char *trans_names[]={"menu","game","pause","settings","shop"};
static const char *trans_name(uintptr_t object) {
    if(!object)return "none";
    uintptr_t vt=nav_word((void *)object,0);
    for(unsigned i=0;i<5;i++)if(trans_vtables[i] && vt==trans_vtables[i])return trans_names[i];
    return "other";
}
static void trans_snapshot(uintptr_t s[3]) {
    s[0]=s[1]=s[2]=0;
    if(!nav_env || !*nav_env)return;
    s[0]=nav_word(*nav_env,0x1f6b7c);s[1]=nav_word(*nav_env,0x1f6b80);
    if(s[0] && nav_word((void *)s[0],0)==nav_game_vt)s[2]=nav_word((void *)s[0],4);
}
static void trans_observe(uint64_t begin,uint64_t end,const uintptr_t before[3],const char *names[3]) {
    static uintptr_t previous[3];static uint64_t last;static unsigned logs;
    uintptr_t after[3];trans_snapshot(after);
    int changed=memcmp(previous,before,sizeof(previous)) || memcmp(before,after,sizeof(previous));
    uint64_t interval=last?begin-last:0;last=begin;
    if(logs<256 && (changed || end-begin>=20000 || interval>=50000)) {
        vita_log("[TRANS01] t_us=%llu callback_us=%llu interval_us=%llu root=%s/%08X pending=%s/%08X sub=%s/%08X after=%s/%08X after_pending=%08X after_sub=%s/%08X",
          (unsigned long long)begin,(unsigned long long)(end-begin),(unsigned long long)interval,
          names[0],(unsigned)before[0],names[1],(unsigned)before[1],
          names[2],(unsigned)before[2],trans_name(after[0]),(unsigned)after[0],
          (unsigned)after[1],trans_name(after[2]),(unsigned)after[2]);
        if(++logs==256)vita_log("[TRANS01] log limit reached");
    }
    memcpy(previous,after,sizeof(previous));
}
static void trans_install(so_module *m) {
    const char *symbols[]={"_ZTV9StateMenu","_ZTV9StateGame","_ZTV10StatePause","_ZTV12StateOptions","_ZTV10StateStore"};
    for(unsigned i=0;i<5;i++) {uintptr_t v=so_symbol(m,symbols[i]);trans_vtables[i]=v?v+8:0;}
    vita_log("[TRANS01] bounded transition telemetry enabled; interval is wall time, not CPU time");
}
