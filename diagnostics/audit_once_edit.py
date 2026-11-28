from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();marker='/* ------------------------------------------------ fake JavaVM';i=s.index(marker);s=s[:i]+'''/* bionic pthread_once_t is one 32-bit word. PTE accesses three words. */
int shim_pthread_once(int *control, void (*init)(void))
{
    if (!control || !init) return EINVAL;
    int expected=0;
    if (__atomic_compare_exchange_n(control,&expected,1,0,__ATOMIC_ACQUIRE,__ATOMIC_ACQUIRE)) {
        init();
        __atomic_store_n(control,2,__ATOMIC_RELEASE);
    } else {
        while (__atomic_load_n(control,__ATOMIC_ACQUIRE)!=2) sceKernelDelayThread(1000);
    }
    return 0;
}

'''+s[i:];s=s.replace('D(pthread_setspecific), D(pthread_once),','D(pthread_setspecific), {"pthread_once", (uintptr_t)&shim_pthread_once},');s=s.replace('    if (nmemb > MEMALIGN_MAX / size)\n        return NULL;', '    if (nmemb > MEMALIGN_MAX / size) { errno = ENOMEM; return NULL; }');p.write_text(s)
