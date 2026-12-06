/* Engine layout offsets below are guarded by exact original-engine identity.
 * Functions, globals and vtables are resolved by symbol, never load addresses. */
#include "input03_policy.h"
#include "fps60_policy.h"
extern void ndk_set_gameplay_input(int enabled);
extern int ndk_input_menu_ready(void);
static MenuNav menu_nav;
static void **nav_env;
static unsigned char *nav_suspended,*nav_focused,*nav_hibernated;
static uintptr_t nav_game_vt,nav_pause_vt;
static void *nav_context,*nav_root;
static int nav_mode,nav_transition_busy,nav_action_used;
static int nav_settling;
static int nav_owner=-1;
static void (*nav_toggle)(void *);
static int (*nav_alive)(void *);
static void (*nav_set_active)(unsigned);
static void *(*nav_touches)(void);
typedef void __attribute__((pcs("aapcs"))) NavFloat(float);
typedef void __attribute__((pcs("aapcs"))) NavTransition(void *,float);
static NavFloat *nav_original_begin;
static NavTransition *nav_original_transition;
static void (*nav_original_end)(void);
static int (*nav_original_button)(unsigned,int,int,int,int);
static unsigned (*nav_original_commands)(unsigned *,unsigned,unsigned);
static uintptr_t nav_word(const void *p,unsigned offset){uintptr_t v;memcpy(&v,(const char *)p+offset,sizeof(v));return v;}
static int nav_context_mode(void **context,void **root) {
    *root=NULL;*context=NULL;
    if(!nav_env || !*nav_env || *nav_suspended || *nav_hibernated || !*nav_focused || nav_transition_busy)return 0;
    void *env=*nav_env;
    if(nav_word(env,0x1f6b80))return 0;
    void *state=(void *)nav_word(env,0x1f6b7c);
    if(!state)return 0;
    *root=state;*context=state;
    if(nav_word(state,0)==nav_game_vt) {
        if(nav_word(state,8))return 0; /* pending substate */
        void *sub=(void *)nav_word(state,4);
        if(sub){*context=sub;return 2;}
        return nav_alive(state)?1:0;
    }
    return 2;
}
#include "trans01_trace.h"
static void __attribute__((pcs("aapcs"))) nav_transition(void *self,float dt) {
    uintptr_t before[3];trans_snapshot(before);
    const char *names[3]={trans_name(before[0]),trans_name(before[1]),trans_name(before[2])};
    uint64_t start=sceKernelGetProcessTimeWide();
    nav_original_transition(self,dt);
    trans_observe(start,sceKernelGetProcessTimeWide(),before,names);
    float timer;memcpy(&timer,self,sizeof(timer));nav_transition_busy=timer>0.0f;
}
static void __attribute__((pcs("aapcs"))) nav_begin(float dt) {
    nav_original_begin(dt);
    static uint64_t last;
    uint64_t now=sceKernelGetProcessTimeWide();int gap=last && now-last>500000;last=now;
    void *context,*root;int mode=nav_context_mode(&context,&root);
    if(context!=nav_context || root!=nav_root || mode!=nav_mode || gap) {
        memset(&menu_nav,0,sizeof(menu_nav));nav_owner=-1;nav_set_active(0);
        nav_settling=1;
        vita_log("[INPUT03 STATE] mode=%d root=%08X context=%08X gap=%d",mode,
            (unsigned)(uintptr_t)root,(unsigned)(uintptr_t)context,gap);
    }
    nav_context=context;nav_root=root;nav_mode=mode;nav_action_used=0;
    ndk_set_gameplay_input(mode==1);
    if(nav_settling && ndk_input_menu_ready())nav_settling=0;
    SceCtrlData pad;
    if(sceCtrlPeekBufferPositive(0,&pad,1)<=0){menu_nav.armed=0;return;}
    unsigned start=nav_sample(&menu_nav,(int)pad.lx-128,(int)pad.ly-128,pad.buttons,
        mode!=0 && !gap && !nav_settling,SCE_CTRL_CROSS,SCE_CTRL_START);
    if(mode!=2){menu_nav.selected=0;menu_nav.confirm=0;}
    if(start && root && nav_word(root,0)==nav_game_vt && nav_alive(root)) {
        void *sub=(void *)nav_word(root,4);
        /* Ordinary play or a live pause, never options/store/death/next-substate. */
        if(!sub || (nav_word(sub,0)==nav_pause_vt && !*((unsigned char *)sub+0x238))) {
            nav_toggle(root);menu_nav.confirm=0;nav_action_used=1;
            ndk_set_gameplay_input(0);
            vita_log("[INPUT03 START] engine togglePause invoked");
        }
    }
}
static void nav_end(void){nav_original_end();nav_finish(&menu_nav);}
static int nav_button(unsigned id,int x,int y,int w,int h) {
    if(nav_action_used || nav_mode==0)return 0;
    if(nav_mode!=2)return nav_original_button(id,x,y,w,h);
    nav_record(&menu_nav,id,x,y,w,h);
    int touch=nav_original_button(id,x,y,w,h);
    if(nav_action_used)return 0;
    if(menu_nav.confirm==id && id) {
        menu_nav.confirm=0;nav_action_used=1;nav_set_active(0);
        vita_log("[INPUT03 CONFIRM] button=%08X rect=%d,%d,%d,%d",id,x,y,w,h);
        return 1;
    }
    if(touch){nav_action_used=1;menu_nav.confirm=0;menu_nav.selected=0;}
    return touch;
}
static unsigned nav_commands(unsigned *commands,unsigned capacity,unsigned mask) {
    unsigned count=nav_original_commands(commands,capacity,mask);
    if(nav_mode==2 && commands)for(unsigned i=0;i<count && i<capacity;i++) {
        unsigned *c=commands+i*13; /* verified 52-byte Command, type at 0/id at 4 */
        if(c[0]==2 && c[1]==menu_nav.selected)c[0]=3;
    }
    return count;
}
/* Menu buttons implement a single-pointer focus contract. Choose the newest
 * actual DOWN and retain its ID; a pre-existing stationary finger cannot steal
 * focus back. The full engine/gameplay touch list remains untouched. */
static int nav_ui_touch(void) {
    if(nav_action_used || nav_mode==0){engine_ui_touch(NULL,0,NULL,0);return 1;}
    if(nav_mode!=2)return 0;
    if(nav_settling){engine_ui_touch(NULL,0,NULL,0);return 1;}
    void *array=nav_touches();const unsigned char *p=(const unsigned char *)nav_word(array,0);
    unsigned count=(unsigned)nav_word(array,4);
    if(count>8)return 0;
    int xy[2]={0,0},released[2]={0,0};unsigned active=0,up=0;int old=nav_owner,found=0;
    for(unsigned i=0;i<count;i++) {
        const int *t=(const int *)(p+i*28);
        if(t[6]==0)nav_owner=t[0];
    }
    if(nav_owner!=old)nav_set_active(0);
    for(unsigned i=0;i<count;i++) {
        const int *t=(const int *)(p+i*28);
        if(t[0]!=nav_owner)continue;
        found=1;
        if(t[6]<3){xy[0]=t[1];xy[1]=t[2];active=1;}
        else {if(t[6]==3){released[0]=t[1];released[1]=t[2];up=1;}nav_owner=-1;}
    }
    if(!found && nav_owner!=-1){nav_owner=-1;nav_set_active(0);}
    engine_ui_touch(xy,active,released,up);return 1;
}
static void nav_install(so_module *m) {
    nav_env=(void **)so_symbol(m,"m_env");
    nav_suspended=(unsigned char *)so_symbol(m,"_ZN2xt6Global11isSuspendedE");
    nav_focused=(unsigned char *)so_symbol(m,"_ZN2xt6Global15isWindowFocusedE");
    nav_hibernated=(unsigned char *)so_symbol(m,"_ZN2xt6Global12isHibernatedE");
    nav_game_vt=so_symbol(m,"_ZTV9StateGame");nav_pause_vt=so_symbol(m,"_ZTV10StatePause");
    nav_toggle=(void (*)(void *))so_symbol(m,"_ZN9StateGame11togglePauseEv");
    nav_alive=(int (*)(void *))so_symbol(m,"_ZNK9StateGame19isGameSessionActiveEv");
    nav_set_active=(void (*)(unsigned))so_symbol(m,"_ZN2xt5Imgui9setActiveEj");
    nav_touches=(void *(*)(void))so_symbol(m,"_ZN2xt5Input10getTouchesEv");
    if(!nav_env || !nav_suspended || !nav_focused || !nav_hibernated || !nav_game_vt || !nav_pause_vt || !nav_toggle || !nav_alive || !nav_set_active || !nav_touches){vita_log("[FATAL] INPUT03 symbol missing");sceKernelExitProcess(1);return;}
    nav_game_vt+=8;nav_pause_vt+=8;
    trans_install(m);
    nav_original_transition=(NavTransition *)bind_engine_plt(m,"_ZN13StateMinigore21updateStateTransitionEf",(uintptr_t)nav_transition);
    nav_original_begin=(NavFloat *)bind_engine_plt(m,"_ZN2xt5Imgui10beginFrameEf",(uintptr_t)nav_begin);
    nav_original_end=(void (*)(void))bind_engine_plt(m,"_ZN2xt5Imgui8endFrameEv",(uintptr_t)nav_end);
    nav_original_button=(int (*)(unsigned,int,int,int,int))bind_engine_plt(m,"_ZN2xt5Imgui11buttonLogicEjiiii",(uintptr_t)nav_button);
    nav_original_commands=(unsigned (*)(unsigned *,unsigned,unsigned))bind_engine_plt(m,"_ZN2xt5Imgui15getCommandQueueEPNS0_7CommandEjj",(uintptr_t)nav_commands);
}
