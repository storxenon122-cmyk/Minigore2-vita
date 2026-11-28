#!/usr/bin/env python3
"""Exercise actual msgpipe code using host mutexes/conditions as Vita stand-ins."""
from pathlib import Path
import subprocess,tempfile
root=Path(__file__).resolve().parent;s=(root/'ndk_shim.c').read_text();src=s[s.index('typedef struct VitaPipe'):s.index('/* ----------------------------------------------------- bionic leftovers')]
prefix=r'''
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <limits.h>
#include <stdatomic.h>
#include <pthread.h>
#include <string.h>
typedef int SceUID;
static pthread_mutex_t mutexes[16];static pthread_cond_t conds[16];static int cond_mutex[16],nm,nc;
static int sceKernelCreateMutex(const char*a,int b,int c,void*d){int id=++nm;assert(id<16);assert(!pthread_mutex_init(&mutexes[id],NULL));return id;}
static int sceKernelDeleteMutex(int id){return pthread_mutex_destroy(&mutexes[id]);}
static int sceKernelCreateCond(const char*a,int b,int m,void*d){int id=++nc;assert(id<16);assert(!pthread_cond_init(&conds[id],NULL));cond_mutex[id]=m;return id;}
static int sceKernelLockMutex(int id,int n,void*t){return pthread_mutex_lock(&mutexes[id]);}
static int sceKernelUnlockMutex(int id,int n){return pthread_mutex_unlock(&mutexes[id]);}
static int sceKernelWaitCond(int id,void*t){return pthread_cond_wait(&conds[id],&mutexes[cond_mutex[id]]);}
static int sceKernelSignalCondAll(int id){return pthread_cond_broadcast(&conds[id]);}
static int sceKernelDelayThread(unsigned n){usleep(n);return 0;}
void vita_log(const char*fmt,...){}
'''
tests=r'''
static unsigned char payload[30000],received[30000];
static void *reader(void *arg){int fd=*(int*)arg;size_t n=0;ssize_t got;while((got=shim_read(fd,received+n,sizeof(received)-n))>0)n+=got;assert(n==sizeof(received));return NULL;}
static void *eof_reader(void *arg){char c;assert(shim_read(*(int*)arg,&c,1)==0);return NULL;}
int main(void){
 int fds[2];char c;
 assert(shim_pipe(fds)==0 && fds[0]>=PIPE_FD_BASE);
 assert(shim_read(fds[0],NULL,0)==0 && !pipe_has_data());
 assert(shim_read(fds[1],&c,1)==-1 && errno==EBADF);
 assert(shim_write(fds[0],"a",1)==-1 && errno==EBADF);
 for(unsigned i=0;i<sizeof(payload);++i)payload[i]=i;
 pthread_t t;assert(!pthread_create(&t,NULL,reader,&fds[0]));
 assert(shim_write(fds[1],payload,sizeof(payload))==sizeof(payload));
 assert(!shim_close(fds[1]));assert(!pthread_join(t,NULL));
 assert(!memcmp(payload,received,sizeof(payload)));
 assert(shim_read(fds[0],&c,1)==0);assert(!shim_close(fds[0]));
 assert(shim_close(fds[0])==-1 && errno==EBADF);
 for(int i=0;i<100;++i){assert(!shim_pipe(fds));assert(!shim_close(fds[0]));assert(shim_write(fds[1],"a",1)==-1 && errno==EPIPE);assert(!shim_close(fds[1]));}
 assert(nm==1 && nc==1);
 assert(!shim_pipe(fds));assert(!pthread_create(&t,NULL,eof_reader,&fds[0]));usleep(10000);assert(!shim_close(fds[1]));assert(!pthread_join(t,NULL));assert(!shim_close(fds[0]));
 int real[2];assert(!pipe(real));assert(shim_write(real[1],"z",1)==1);assert(shim_read(real[0],&c,1)==1 && c=='z');assert(!shim_close(real[0]));assert(!shim_close(real[1]));
 int all[PIPE_MAX][2];for(int i=0;i<PIPE_MAX;++i)assert(!shim_pipe(all[i]));assert(shim_pipe(fds)==-1 && errno==EMFILE);
 for(int i=0;i<PIPE_MAX;++i){assert(!shim_close(all[i][0]));assert(!shim_close(all[i][1]));}
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(prefix+src+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-g','-fsanitize=address,undefined','-pthread',str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],timeout=15,check=True)
print('PASS: pipe descriptor isolation, 30 KB blocking transfer, zero reads, EOF wakeup, bad ends, EPIPE, reuse and exhaustion')
