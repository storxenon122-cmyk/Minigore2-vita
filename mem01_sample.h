/* Bounded sampling, not a complete allocation census. Never changes payloads. */
typedef struct {void *ptr;size_t requested,slack;} Mem01Sample;
static Mem01Sample mem01_slots[1024];
static pthread_mutex_t mem01_mutex=PTHREAD_MUTEX_INITIALIZER;
static unsigned mem01_seen,mem01_tracked,mem01_collision,mem01_freed,mem01_realloc,mem01_dirty;
static size_t mem01_live,mem01_bytes,mem01_slack_bytes;
static unsigned mem01_index(void *p){return ((uintptr_t)p>>4)%1024;}
static void mem01_add(void *p,size_t n,size_t padding) {
    pthread_mutex_lock(&mem01_mutex);
    if((++mem01_seen%64)==0) {
        Mem01Sample *s=&mem01_slots[mem01_index(p)];
        if(s->ptr)++mem01_collision;
        else {*s=(Mem01Sample){p,n,padding};++mem01_tracked;++mem01_live;mem01_bytes+=n;mem01_slack_bytes+=padding;}
    }
    pthread_mutex_unlock(&mem01_mutex);
}
static void mem01_remove(void *p,int resizing) {
    if(!p)return;
    size_t n=0,padding=0;int found=0;
    pthread_mutex_lock(&mem01_mutex);
    Mem01Sample *s=&mem01_slots[mem01_index(p)];
    if(s->ptr==p){n=s->requested;padding=s->slack;s->ptr=NULL;--mem01_live;mem01_bytes-=n;mem01_slack_bytes-=padding;found=1;
        if(resizing)++mem01_realloc;else ++mem01_freed;}
    pthread_mutex_unlock(&mem01_mutex);
    if(found) {
        const unsigned char *slack=(const unsigned char *)p+n;int dirty=0;
        for(size_t i=0;i<padding;i++)if(slack[i]){dirty=1;break;}
        if(dirty){pthread_mutex_lock(&mem01_mutex);++mem01_dirty;pthread_mutex_unlock(&mem01_mutex);}
    }
}
static void mem01_free(void *p){mem01_remove(p,0);free(p);}
static void mem01_report(void) {
    unsigned seen,tracked,collision,freed,resized,dirty;size_t live,bytes,padding;
    pthread_mutex_lock(&mem01_mutex);
    seen=mem01_seen;tracked=mem01_tracked;collision=mem01_collision;freed=mem01_freed;
    resized=mem01_realloc;dirty=mem01_dirty;live=mem01_live;bytes=mem01_bytes;padding=mem01_slack_bytes;
    pthread_mutex_unlock(&mem01_mutex);
    vita_log("[MEM01] sampled_every=64 seen=%u tracked=%u collisions=%u freed=%u realloc_untracked=%u nonzero_slack=%u sampled_live=%u requested_live=%u slack_live=%u",
        seen,tracked,collision,freed,resized,dirty,(unsigned)live,(unsigned)bytes,(unsigned)padding);
}
