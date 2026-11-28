from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();i=s.index('/* bionic pthread_once_t');s=s[:i]+'''/* bionic static synchronization initializers are integers, not PTE pointers. */
_Static_assert(sizeof(pthread_mutex_t)==4 && sizeof(pthread_cond_t)==4, "PTE handles must fit Android words");
static atomic_flag sync_init_gate = ATOMIC_FLAG_INIT;
static void sync_init_lock(void) {
    while(atomic_flag_test_and_set_explicit(&sync_init_gate,memory_order_acquire)) sceKernelDelayThread(1000);
}
static void sync_init_unlock(void) { atomic_flag_clear_explicit(&sync_init_gate,memory_order_release); }
static int ensure_mutex(pthread_mutex_t *mutex) {
    if(!mutex) return EINVAL;
    sync_init_lock();
    uintptr_t value=(uintptr_t)*mutex;
    int r=0;
    if(value==0 || value==0x4000 || value==0x8000) {
        pthread_mutexattr_t attr;
        r=pthread_mutexattr_init(&attr);
        if(!r) {
            int type=value==0x4000 ? PTHREAD_MUTEX_RECURSIVE : value==0x8000 ? PTHREAD_MUTEX_ERRORCHECK : PTHREAD_MUTEX_NORMAL;
            r=pthread_mutexattr_settype(&attr,type);
            if(!r) r=pthread_mutex_init(mutex,&attr);
            pthread_mutexattr_destroy(&attr);
        }
    }
    sync_init_unlock(); return r;
}
int shim_pthread_mutex_lock(pthread_mutex_t *mutex) { int r=ensure_mutex(mutex); return r ? r : pthread_mutex_lock(mutex); }
int shim_pthread_mutex_unlock(pthread_mutex_t *mutex) { int r=ensure_mutex(mutex); return r ? r : pthread_mutex_unlock(mutex); }
static int ensure_cond(pthread_cond_t *cond) {
    if(!cond) return EINVAL;
    sync_init_lock();
    int r=*cond ? 0 : pthread_cond_init(cond,NULL);
    sync_init_unlock(); return r;
}
int shim_pthread_cond_wait(pthread_cond_t *cond,pthread_mutex_t *mutex) {
    int r=ensure_cond(cond);
    if(!r) r=ensure_mutex(mutex);
    return r ? r : pthread_cond_wait(cond,mutex);
}
int shim_pthread_cond_broadcast(pthread_cond_t *cond) { int r=ensure_cond(cond); return r ? r : pthread_cond_broadcast(cond); }

'''+s[i:]
s=s.replace('D(pthread_mutex_lock), D(pthread_mutex_unlock), D(pthread_cond_init),','{"pthread_mutex_lock", (uintptr_t)&shim_pthread_mutex_lock}, {"pthread_mutex_unlock", (uintptr_t)&shim_pthread_mutex_unlock}, D(pthread_cond_init),').replace('D(pthread_cond_destroy), D(pthread_cond_wait), D(pthread_cond_broadcast),','D(pthread_cond_destroy), {"pthread_cond_wait", (uintptr_t)&shim_pthread_cond_wait}, {"pthread_cond_broadcast", (uintptr_t)&shim_pthread_cond_broadcast},')
p.write_text(s)
