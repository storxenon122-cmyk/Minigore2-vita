from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text()
s=s.replace('static VitaInputEvent *g_cur = NULL;', '''static VitaInputEvent *g_cur = NULL;
/* Consumer-thread state. The engine folds all pending events into one touch
 * state before updating gameplay; never erase DOWN/UP with a later snapshot. */
static int g_input_delivered;
void ndk_input_frame_complete(void) { g_input_delivered = 0; }
static int input_ready(void) {
    return !g_input_delivered && g_ev_head != g_ev_tail;
}''')
s=s.replace('if (g_ev_head != g_ev_tail) {\n        int i;', 'if (input_ready()) {\n        int i;')
s=s.replace('if (timeout_ms != 0) {','if (timeout_ms != 0 && !g_input_delivered) {',1)
s=s.replace('if (g_ev_head == g_ev_tail || !out)', 'if (!input_ready() || !out)')
s=s.replace('    ++diag_input_get;\n    g_cur', '''    /* Drop only superseded MOVE snapshots, never a pointer transition.
     * Producer cannot overwrite these slots until we publish the new tail. */
    int tail=g_ev_tail, head=g_ev_head;
    if (g_ev[tail].action == AMOTION_EVENT_ACTION_MOVE) {
        int next=(tail+1)%EVQ;
        while(next!=head && g_ev[next].action==AMOTION_EVENT_ACTION_MOVE) {
            tail=next;next=(tail+1)%EVQ;
        }
        g_ev_tail=tail;
    }
    g_input_delivered=1;
    ++diag_input_get;
    g_cur''')
s=s.replace('int AInputQueue_preDispatchEvent(AInputEvent *e) { (void)e; return 0; }','int AInputQueue_preDispatchEvent(AInputQueue *q, AInputEvent *e) { (void)q; (void)e; return 0; }')
s=s.replace('    return g_ev_head != g_ev_tail;\n}', '    return input_ready();\n}')
s=s.replace('AMotionEvent_getHistoricalX(const AInputEvent *e, size_t p) { (void)e; (void)p;', 'AMotionEvent_getHistoricalX(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h;')
s=s.replace('AMotionEvent_getHistoricalY(const AInputEvent *e, size_t p) { (void)e; (void)p;', 'AMotionEvent_getHistoricalY(const AInputEvent *e, size_t p, size_t h) { (void)e; (void)p; (void)h;')
s=s.replace('#define DEAD 16','#define STICK_PRESS_DEAD 32\n#define STICK_RELEASE_DEAD 24')
s=s.replace('10+i = touch','2+i = touch')
s=s.replace('    sceCtrlPeekBufferPositive(0, &g_pad, 1);\n    sceTouchPeek(SCE_TOUCH_PORT_FRONT, &g_touch, 1);','    int pad_ok=sceCtrlPeekBufferPositive(0, &g_pad, 1);\n    int touch_ok=sceTouchPeek(SCE_TOUCH_PORT_FRONT, &g_touch, 1);')
s=s.replace('    /* left stick -> virtual stick anchored in the left half */\n    {','    /* Hysteresis prevents near-neutral drift from holding a fake finger. */\n    if(pad_ok>0) {\n    /* left stick -> virtual stick anchored in the left half */\n    {')
s=s.replace('int on = (lx * lx + ly * ly) > (DEAD * DEAD);','int dead=g_ptr[0].active ? STICK_RELEASE_DEAD : STICK_PRESS_DEAD;\n        int on = (lx * lx + ly * ly) > dead*dead;')
s=s.replace('int on = (rx * rx + ry * ry) > (DEAD * DEAD);','int dead=g_ptr[1].active ? STICK_RELEASE_DEAD : STICK_PRESS_DEAD;\n        int on = (rx * rx + ry * ry) > dead*dead;')
s=s.replace('    /* Reports above reportNum', '    }\n    if(touch_ok<=0)return; /* Unavailable samples contain no new state. */\n\n    /* Reports above reportNum')
s=s.replace('    g_cur = NULL;\n    ndk_init_fake_jni();','    g_cur = NULL;\n    g_input_delivered = 0;\n    ndk_init_fake_jni();')
p.write_text(s)
p=Path('main.c');s=p.read_text().replace('v9-rng-audio-trace','v10-input-frame-delivery')
block=r'''
/* These hooks replace symbol-resolved PLT slots, never instruction addresses.
 * All callbacks execute on the engine thread, including the frame boundary. */
extern void ndk_input_frame_complete(void);
static void (*engine_end_input)(void);
static void (*engine_touch_event)(int,int,const int *);
static void (*engine_process_input)(void *);
static void (*engine_ui_touch)(const int *,unsigned,const int *,unsigned);
static const float *engine_touch_ratio;
static unsigned touch_trace,process_trace,ui_trace;
static void traced_end_input(void) {
    engine_end_input();
    ndk_input_frame_complete();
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
    engine_touch_ratio=(const float *)so_symbol(m,"_ZN2xt6Screen21g_nativeToBufferRatioE");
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

'''
s=s.replace('/* ------------------------------------------------- __android_log_print',block+'/* ------------------------------------------------- __android_log_print')
s=s.replace('    link_resolve(&g_mod, shim_tbl, (size_t)shim_n);','    link_resolve(&g_mod, shim_tbl, (size_t)shim_n);\n    install_input_hooks(&g_mod);')
p.write_text(s)
