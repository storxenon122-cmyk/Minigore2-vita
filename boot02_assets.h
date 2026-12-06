#ifndef BOOT02_ASSETS_H
#define BOOT02_ASSETS_H
#include <stdint.h>
#include <string.h>
#define BOOT02_PATHS 128
#define BOOT02_CATEGORIES 5
typedef struct { uint64_t calls, failures, bytes, us, max_us; } Boot02Cost;
typedef struct { char path[512]; Boot02Cost cost; } Boot02Path;
typedef struct {
    Boot02Path paths[BOOT02_PATHS], top[5];
    Boot02Cost categories[BOOT02_CATEGORIES];
    uint64_t dropped, overlong, end, end_gap;
    unsigned retained;
} Boot02Assets;
/* Caller serializes updates and freeze. Full paths, never hashes, are identities.
 * Exact category totals survive table overflow; top single calls are independent. */
static inline unsigned boot02_category(const char *p) {
    const char *s=strrchr(p,'.');
    if(s && (!strcmp(s,".ogg") || !strcmp(s,".wav"))) return 0;
    if(s && (!strcmp(s,".png") || !strcmp(s,".jpg") || !strcmp(s,".pvr") || !strcmp(s,".tga"))) return 1;
    if(s && (!strcmp(s,".json") || !strcmp(s,".xml"))) return 2;
    if(s && (!strcmp(s,".dat") || !strcmp(s,".guard"))) return 3;
    return 4;
}
static inline void boot02_cost(Boot02Cost *c,uint64_t bytes,uint64_t us,int ok) {
    ++c->calls;c->failures+=!ok;c->bytes+=ok?bytes:0;c->us+=us;
    if(us>c->max_us)c->max_us=us;
}
static inline void boot02_record(Boot02Assets *a,const char *p,uint64_t bytes,uint64_t us,int ok,uint64_t end) {
    if(!p)return;
    boot02_cost(&a->categories[boot02_category(p)],bytes,us,ok);
    /* End-to-end spacing is NOT file-free CPU time, especially with concurrency. */
    if(end>=a->end) { if(a->end && end-a->end>a->end_gap)a->end_gap=end-a->end;a->end=end; }
    size_t len=strlen(p);
    if(len>=sizeof(a->paths[0].path)){++a->overlong;++a->dropped;return;}
    unsigned i;
    for(i=0;i<a->retained;++i)if(!strcmp(a->paths[i].path,p))break;
    if(i<a->retained)boot02_cost(&a->paths[i].cost,bytes,us,ok);
    else if(i<BOOT02_PATHS){memcpy(a->paths[i].path,p,len+1);++a->retained;boot02_cost(&a->paths[i].cost,bytes,us,ok);}
    else ++a->dropped;
    for(i=0;i<5;++i)if(!a->top[i].cost.calls || us>a->top[i].cost.us){
        for(unsigned j=4;j>i;--j)a->top[j]=a->top[j-1];
        memset(&a->top[i],0,sizeof(a->top[i]));memcpy(a->top[i].path,p,len+1);
        boot02_cost(&a->top[i].cost,bytes,us,ok);break;
    }
}
#endif
