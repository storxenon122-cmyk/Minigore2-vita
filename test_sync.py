#!/usr/bin/env python3
"""Validate lazy Android synchronization initializer translation."""
from pathlib import Path
import subprocess,tempfile,re
root=Path(__file__).resolve().parent;s=(root/'ndk_shim.c').read_text()
s=s[s.index('static atomic_flag sync_init_gate'):s.index('/* bionic pthread_once_t')]
prefix=r'''
#include <assert.h>
#include <stdint.h>
#include <errno.h>
#include <stddef.h>
#include <stdatomic.h>
typedef uintptr_t pthread_mutex_t;typedef uintptr_t pthread_cond_t;typedef int pthread_mutexattr_t;
#define PTHREAD_MUTEX_NORMAL 0
#define PTHREAD_MUTEX_RECURSIVE 1
#define PTHREAD_MUTEX_ERRORCHECK 2
static int init_calls,last_type,cond_calls;
static int sceKernelDelayThread(unsigned n){return 0;}
static int pthread_mutexattr_init(pthread_mutexattr_t *a){*a=0;return 0;}
static int pthread_mutexattr_settype(pthread_mutexattr_t *a,int type){*a=type;return 0;}
static int pthread_mutexattr_destroy(pthread_mutexattr_t *a){return 0;}
static int pthread_mutex_init(pthread_mutex_t *m,const pthread_mutexattr_t *a){++init_calls;last_type=*a;*m=0x10000+init_calls;return 0;}
static int pthread_mutex_lock(pthread_mutex_t *m){assert(*m>=0x10000);return 0;}
static int pthread_mutex_unlock(pthread_mutex_t *m){assert(*m>=0x10000);return 0;}
static int pthread_cond_init(pthread_cond_t *c,void*a){++cond_calls;*c=0x10000+cond_calls;return 0;}
static int pthread_cond_wait(pthread_cond_t *c,pthread_mutex_t *m){assert(*c>=0x10000 && *m>=0x10000);return 0;}
static int pthread_cond_broadcast(pthread_cond_t *c){assert(*c>=0x10000);return 0;}
'''
tests=r'''
int main(void){
 pthread_mutex_t normal=0,recursive=0x4000,errorcheck=0x8000,unsupported=0x2000;
 assert(!shim_pthread_mutex_lock(&normal) && init_calls==1 && last_type==0);
 assert(!shim_pthread_mutex_unlock(&normal));assert(!shim_pthread_mutex_lock(&normal) && init_calls==1);
 assert(!shim_pthread_mutex_lock(&recursive) && last_type==1);
 assert(!shim_pthread_mutex_lock(&errorcheck) && last_type==2);
 assert(shim_pthread_mutex_lock(&unsupported)==ENOTSUP);
 assert(shim_pthread_mutex_lock(NULL)==EINVAL);
 pthread_cond_t cond=0;assert(!shim_pthread_cond_broadcast(&cond) && cond_calls==1);
 assert(!shim_pthread_cond_wait(&cond,&normal) && cond_calls==1);
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(prefix+s+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-g','-fsanitize=address,undefined',str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],check=True)
print('PASS: normal/recursive/errorcheck static mutex translation, unsupported initializer rejection, lazy conditions')
