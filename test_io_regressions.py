#!/usr/bin/env python3
"""Regression tests for actual asset, log, clock, and once shim implementations."""
from pathlib import Path
import subprocess,tempfile
root=Path(__file__).resolve().parent
shim=(root/'ndk_shim.c').read_text();main=(root/'main.c').read_text()
def section(text,a,b):return text[text.index(a):text.index(b,text.index(a))]
assets=section(shim,'AAsset *AAssetManager_open','int AAsset_openFileDescriptor')
clock=section(shim,'int shim_clock_gettime','long   shim_syscall').replace('_Static_assert(sizeof(AndroidTm)==44, "Android ARM tm size");','')
logs=section(main,'int forced_android_log_print','static so_default_dynlib forced_dynlib')
thread=section(shim,'#define PTE_STACK_MIN','/* bionic static synchronization')
once=section(shim,'int shim_pthread_once','/* ------------------------------------------------ fake JavaVM')
prefix=r'''
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <stdarg.h>
#include <stddef.h>
#include <string.h>
#include <limits.h>
#include <errno.h>
#include <time.h>
#include <wchar.h>
#include <pthread.h>
#include <unistd.h>
#include <stdatomic.h>
#define ASSET_ROOT "."
#define AASSET_MODE_BUFFER 3
typedef void AAssetManager;
typedef void AAsset;
typedef struct {FILE *fp;uint8_t *buf;size_t size,pos;int mode;} VitaAsset;
static char last_log[2048];
void vita_log(const char *fmt,...){va_list ap;va_start(ap,fmt);vsnprintf(last_log,sizeof(last_log),fmt,ap);va_end(ap);}
static _Atomic uint64_t slept;
static int sceKernelDelayThread(unsigned n){slept+=n;return 0;}
static int clock_seen;
static int fake_clock(clockid_t c,struct timespec *out){clock_seen=c;out->tv_sec=123;out->tv_nsec=456;return 0;}
#define clock_gettime fake_clock
'''
tests=r'''
static void *thread_worker(void *arg){return arg;}
static int once_count;
static struct {uint32_t before;int control;uint32_t after;} guard={0x12345678,0,0x89abcdef};
static void once_init(void){++once_count;usleep(10000);}
static void *once_worker(void *arg){assert(shim_pthread_once(&guard.control,once_init)==0);return NULL;}
int main(void){
 FILE *f=fopen("sample","wb");assert(f);assert(fwrite("abcdef",1,6,f)==6);fclose(f);
 for(int mode=1;mode<=3;++mode){
  AAsset *a=AAssetManager_open(NULL,"sample",mode);assert(a && AAsset_getLength(a)==6);
  char out[8]={0};assert(AAsset_read(a,out,2)==2 && !memcmp(out,"ab",2));
  assert(AAsset_read(a,out,2)==2 && !memcmp(out,"cd",2));
  assert(AAsset_seek(a,-2,SEEK_CUR)==2);
  assert(!memcmp(AAsset_getBuffer(a),"abcdef",6));
  assert(AAsset_read(a,out,2)==2 && !memcmp(out,"cd",2));
  assert(AAsset_seek(a,-1,SEEK_CUR)==3);
  assert(AAsset_read(a,out,8)==3 && !memcmp(out,"def",3));
  assert(AAsset_read(a,out,8)==0);
  assert(AAsset_seek(a,-7,SEEK_END)==-1 && AAsset_seek(a,0,SEEK_CUR)==6);
  assert(AAsset_seek(a,0,77)==-1 && AAsset_seek(a,0,SEEK_CUR)==6);
  assert(AAsset_seek(a,INT32_MAX,SEEK_CUR)==-1);
  assert(AAsset_seek(a,-6,SEEK_END)==0);
  assert(AAsset_read(a,NULL,0)==0);
  AAsset_close(a);
 }
 char longname[600];memset(longname,'a',599);longname[599]=0;
 assert(!AAssetManager_open(NULL,longname,1));
 f=fopen("empty","wb");assert(f);fclose(f);
 AAsset *empty=AAssetManager_open(NULL,"empty",1);assert(empty && AAsset_getBuffer(empty));AAsset_close(empty);
 assert(forced_android_log_write(1,"TEST","literal 100% %s %n")==18);
 assert(strstr(last_log,"literal 100% %s %n"));
 struct timespec ts={0,0},rem={11,22};
 assert(shim_clock_gettime(0,&ts)==0 && clock_seen==CLOCK_REALTIME);
 assert(shim_clock_gettime(1,&ts)==0 && clock_seen==CLOCK_MONOTONIC);
 assert(shim_clock_gettime(77,&ts)==-1 && errno==EINVAL);
 ts.tv_sec=2;ts.tv_nsec=1;assert(shim_nanosleep(&ts,&rem)==0 && slept==2000001 && !rem.tv_sec && !rem.tv_nsec);
 ts.tv_nsec=1000000000;assert(shim_nanosleep(&ts,&rem)==-1);
 ts.tv_sec=-1;ts.tv_nsec=0;assert(shim_nanosleep(&ts,NULL)==-1);
 setenv("TZ","UTC",1);tzset();
 time_t epoch=0;AndroidTm *calendar=shim_localtime(&epoch);
 assert(calendar && calendar->tm_year==70 && calendar->tm_gmtoff==0 && calendar->tm_zone);
 AndroidTm copy=*calendar;char date[32];wchar_t wdate[32];
 assert(shim_mktime(&copy)==0);
 assert(shim_strftime(date,sizeof(date),"%Y-%m-%d",&copy)==10 && !strcmp(date,"1970-01-01"));
 assert(shim_wcsftime(wdate,32,L"%Y",&copy)==4 && !wcscmp(wdate,L"1970"));
 pthread_t created;void *returned;
 assert(shim_pthread_create(&created,NULL,thread_worker,(void*)123)==0);
 assert(pthread_join(created,&returned)==0 && returned==(void*)123);
 pthread_attr_t small;assert(!pthread_attr_init(&small));assert(!pthread_attr_setstacksize(&small,16384));
 assert(!shim_pthread_create(&created,&small,thread_worker,(void*)456));
 assert(!pthread_join(created,&returned) && returned==(void*)456);
 size_t original_size;assert(!pthread_attr_getstacksize(&small,&original_size) && original_size==16384);
 pthread_attr_destroy(&small);
 pthread_t threads[8];for(int i=0;i<8;++i)assert(pthread_create(&threads[i],NULL,once_worker,NULL)==0);
 for(int i=0;i<8;++i)assert(pthread_join(threads[i],NULL)==0);
 assert(once_count==1 && guard.before==0x12345678 && guard.after==0x89abcdef);
 return 0;
}
'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'test.c').write_text(prefix+assets+clock+logs+thread+once+tests)
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-g','-fsanitize=address,undefined','-pthread',str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],cwd=p,check=True)
print('PASS: asset cursor/seek/buffering, literal logging, clock mapping, sleep bounds, concurrent four-byte once control')
