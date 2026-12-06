#ifndef INPUT03_POLICY_H
#define INPUT03_POLICY_H
#include <stdint.h>
#include <string.h>
#include <limits.h>
#define NAV_CAP 256
typedef struct { unsigned id; int x,y,w,h; } NavButton;
typedef struct {
    NavButton previous[NAV_CAP], current[NAV_CAP];
    unsigned count, previous_count, selected, confirm;
    int armed, direction_latched;
    unsigned last_buttons;
} MenuNav;
static int nav_direction(int x,int y) {
    int ax=x<0?-x:x, ay=y<0?-y:y;
    if(ax<48 && ay<48)return 0;
    return ax>ay ? (x<0?1:2) : (y<0?3:4);
}
static void nav_move(MenuNav *n,int direction) {
    int selected=-1;
    for(unsigned i=0;i<n->previous_count;i++)if(n->previous[i].id==n->selected)selected=(int)i;
    if(selected<0) {
        /* Visual reading order: top to bottom, then left to right. UI Y is bottom-origin. */
        int best=-1;
        for(unsigned i=0;i<n->previous_count;i++)
            if(best<0 || n->previous[i].y>n->previous[best].y ||
              (n->previous[i].y==n->previous[best].y && n->previous[i].x<n->previous[best].x))best=(int)i;
        if(best>=0)n->selected=n->previous[best].id;
        return;
    }
    NavButton a=n->previous[selected];long long best_score=LLONG_MAX;int best=-1;
    for(unsigned i=0;i<n->previous_count;i++) {
        NavButton b=n->previous[i];int dx=(b.x*2+b.w)-(a.x*2+a.w),dy=(b.y*2+b.h)-(a.y*2+a.h);
        int forward=direction==1?-dx:direction==2?dx:direction==3?dy:-dy;
        int side=direction<=2?dy:dx;
        long long score=(long long)forward*forward+4LL*side*side;
        if(forward>0 && score<best_score){best_score=score;best=(int)i;}
    }
    if(best>=0)n->selected=n->previous[best].id;
}
static unsigned nav_sample(MenuNav *n,int x,int y,unsigned buttons,int enabled,
                           unsigned cross,unsigned start) {
    unsigned pressed=buttons & ~n->last_buttons;n->last_buttons=buttons;n->confirm=0;
    if(!enabled){n->armed=0;n->direction_latched=0;return 0;}
    if(!n->armed){if(x*x+y*y<24*24 && !(buttons&(cross|start)))n->armed=1;return 0;}
    int d=nav_direction(x,y);
    if(x*x+y*y<24*24)n->direction_latched=0;
    if(d && !n->direction_latched){nav_move(n,d);n->direction_latched=1;}
    if(pressed&cross)n->confirm=n->selected;
    return pressed&start;
}
static void nav_record(MenuNav *n,unsigned id,int x,int y,int w,int h) {
    if(!id || w<=0 || h<=0 || x<0 || y<0 || x+w>960 || y+h>544)return;
    for(unsigned i=0;i<n->count;i++)if(n->current[i].id==id)return;
    if(n->count<NAV_CAP)n->current[n->count++]=(NavButton){id,x,y,w,h};
}
static void nav_finish(MenuNav *n) {
    memcpy(n->previous,n->current,n->count*sizeof(NavButton));n->previous_count=n->count;n->count=0;
    int found=0;for(unsigned i=0;i<n->previous_count;i++)if(n->previous[i].id==n->selected)found=1;
    if(!found)n->selected=0;
    n->confirm=0;
}
#endif
