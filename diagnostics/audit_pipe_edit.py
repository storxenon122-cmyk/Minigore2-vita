from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();a=s.index('typedef struct VitaPipe');b=s.index('/* ----------------------------------------------------- bionic leftovers',a)
s=s[:a]+'''typedef struct VitaPipe {
    int used, refs, read_fd, write_fd;
    _Atomic int read_open, write_open, head, tail;
    uint8_t buf[8192];
    SceUID mutex, cond;
} VitaPipe;
#define PIPE_MAX 8
#define PIPE_FD_BASE 0x40000000
static VitaPipe g_pipe[PIPE_MAX];
static int g_pipe_next_fd=PIPE_FD_BASE;
static atomic_flag pipe_gate=ATOMIC_FLAG_INIT;
static void pipe_registry_lock(void) {
    while(atomic_flag_test_and_set_explicit(&pipe_gate,memory_order_acquire)) sceKernelDelayThread(1000);
}
static void pipe_registry_unlock(void) { atomic_flag_clear_explicit(&pipe_gate,memory_order_release); }
/* References keep a closed slot from being reused while a reader wakes. */
static VitaPipe *pipe_acquire(int fd) {
    VitaPipe *p=NULL;
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX;++i) if(g_pipe[i].used && (g_pipe[i].read_fd==fd || g_pipe[i].write_fd==fd)) {
        p=&g_pipe[i];++p->refs;break;
    }
    pipe_registry_unlock();return p;
}
static void pipe_release(VitaPipe *p) {
    pipe_registry_lock();
    if(--p->refs==0 && !p->read_open && !p->write_open)p->used=0;
    pipe_registry_unlock();
}
int shim_pipe(int fds[2]) {
    if(!fds){errno=EFAULT;return -1;}
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX && g_pipe_next_fd<INT_MAX-1;++i) if(!g_pipe[i].used) {
        VitaPipe *p=&g_pipe[i];
        if(!p->mutex) {
            SceUID mutex=sceKernelCreateMutex("pipe_m",0,0,NULL);
            if(mutex<0){pipe_registry_unlock();errno=ENOMEM;return -1;}
            SceUID cond=sceKernelCreateCond("pipe_c",0,mutex,NULL);
            if(cond<0){sceKernelDeleteMutex(mutex);pipe_registry_unlock();errno=ENOMEM;return -1;}
            p->mutex=mutex;p->cond=cond;
        }
        p->used=1;p->refs=0;p->head=0;p->tail=0;p->read_open=1;p->write_open=1;
        fds[0]=p->read_fd=g_pipe_next_fd++;fds[1]=p->write_fd=g_pipe_next_fd++;
        pipe_registry_unlock();
        vita_log("[PIPE] pipe() -> read=%d write=%d",fds[0],fds[1]);return 0;
    }
    pipe_registry_unlock();errno=EMFILE;return -1;
}
static int pipe_has_data(void) {
    int ready=0;
    pipe_registry_lock();
    for(int i=0;i<PIPE_MAX;++i) if(g_pipe[i].used && g_pipe[i].read_open &&
        (g_pipe[i].head!=g_pipe[i].tail || !g_pipe[i].write_open))ready=1;
    pipe_registry_unlock();return ready;
}
ssize_t shim_read(int fd, void *buf, size_t n) {
    if(fd<PIPE_FD_BASE)return read(fd,buf,n);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    ssize_t result=0;
    sceKernelLockMutex(p->mutex,1,NULL);
    if(fd!=p->read_fd || !p->read_open){errno=EBADF;result=-1;}
    else if((!buf && n) || n>SSIZE_MAX){errno=EINVAL;result=-1;}
    else if(n) {
        while(p->head==p->tail && p->write_open && p->read_open)sceKernelWaitCond(p->cond,NULL);
        if(!p->read_open){errno=EBADF;result=-1;}
        else while(n && p->head!=p->tail) {
            ((uint8_t *)buf)[result++]=p->buf[p->tail];
            p->tail=(p->tail+1)%sizeof(p->buf);--n;
        }
    }
    sceKernelSignalCondAll(p->cond);
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
ssize_t shim_write(int fd, const void *buf, size_t n) {
    if(fd<PIPE_FD_BASE)return write(fd,buf,n);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    ssize_t result=0;
    sceKernelLockMutex(p->mutex,1,NULL);
    if(fd!=p->write_fd || !p->write_open){errno=EBADF;result=-1;}
    else if((!buf && n) || n>SSIZE_MAX){errno=EINVAL;result=-1;}
    else while(n) {
        while((p->head+1)%sizeof(p->buf)==p->tail && p->read_open && p->write_open)sceKernelWaitCond(p->cond,NULL);
        if(!p->read_open || !p->write_open){errno=!p->read_open?EPIPE:EBADF;if(!result)result=-1;break;}
        p->buf[p->head]=((const uint8_t *)buf)[result++];p->head=(p->head+1)%sizeof(p->buf);--n;
        sceKernelSignalCondAll(p->cond);
    }
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
int shim_close(int fd) {
    if(fd<PIPE_FD_BASE)return close(fd);
    VitaPipe *p=pipe_acquire(fd);
    if(!p){errno=EBADF;return -1;}
    sceKernelLockMutex(p->mutex,1,NULL);
    _Atomic int *open=fd==p->read_fd ? &p->read_open : &p->write_open;
    int result=*open ? 0 : -1;
    *open=0;
    if(result)errno=EBADF;
    sceKernelSignalCondAll(p->cond);
    sceKernelUnlockMutex(p->mutex,1);pipe_release(p);return result;
}
FILE *shim_fdopen(int fd, const char *mode) {
    if(fd>=PIPE_FD_BASE){errno=ENOTSUP;return NULL;}
    return fdopen(fd,mode);
}

'''+s[b:]
s=s.replace('    for (i = 0; i < 128; ++i)\n        g_pipe_of_fd[i] = 0;\n','')
s=s.replace('j<g_touch.reportNum;++j)', 'j<g_touch.reportNum && j<SCE_TOUCH_MAX_REPORT;++j)')
p.write_text(s)
