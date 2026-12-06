#!/usr/bin/env python3
"""Regression tests for actual asset, log, clock, and once shim implementations."""
from pathlib import Path
import subprocess,tempfile
root=Path(__file__).resolve().parent
shim=(root/'ndk_shim.c').read_text();main=(root/'main.c').read_text()
def section(text,a,b):return text[text.index(a):text.index(b,text.index(a))]
# starts at asset_open_inner so the extracted text still contains the real
# implementation the public AAssetManager_open() wrapper times.
assets=section(shim,'static AAsset *asset_open_inner','#define ASSET_FD_TRACK_CAP')
asset_fd=section(shim,'int AAsset_openFileDescriptor','AAssetDir *AAssetManager_openDir')
fdtrack=section(shim,'#define ASSET_FD_TRACK_CAP','int ndk_shim_asset_fd_report')
fdtrack_prefix=fdtrack[:fdtrack.index('static void asset_fd_track_open')]
fdtrack_decls='static void asset_fd_track_open(int);\n'
fdtrack_funcs=fdtrack[fdtrack.index('static void asset_fd_track_open'):]
clock=section(shim,'int shim_clock_gettime','long   shim_syscall').replace('_Static_assert(sizeof(AndroidTm)==44, "Android ARM tm size");','')
logs=section(main,'int forced_android_log_print','static so_default_dynlib forced_dynlib')
thread=section(shim,'#define PTE_STACK_MIN','/* bionic static synchronization')
once=section(shim,'int shim_pthread_once','/* ------------------------------------------------ fake JavaVM')
prefix=r'''
#include <stdint.h>
#include <assert.h>
#include <stddef.h>
/* BOOT-01 hooks the timed asset-open wrapper calls. The stubs record what was
 * observed so the harness can assert instrumentation does not disturb opens. */
static int boot01_tracking_on;
static int boot01_tracking(void){return boot01_tracking_on;}
static unsigned long long boot01_note_calls;static const char *boot01_last_path;
static unsigned long long boot01_last_bytes;static int boot01_last_ok;
static unsigned long long boot01_last_elapsed_valid;
static uint64_t boot01_clock_us(void){static uint64_t c;c+=1000;return c;}
static void boot01_asset_note(const char *p,uint64_t b,uint64_t e,int ok){
  ++boot01_note_calls;boot01_last_path=p;boot01_last_bytes=b;boot01_last_ok=ok;
  boot01_last_elapsed_valid=e;}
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
#include <fcntl.h>
#include <stdatomic.h>
#define ASSET_ROOT "."
#define AASSET_MODE_BUFFER 3
typedef void AAssetManager;
typedef void AAsset;
typedef struct {FILE *fp;uint8_t *buf;size_t size,pos;int mode;char path[512];} VitaAsset;
static char last_log[2048];
void vita_log(const char *fmt,...){va_list ap;va_start(ap,fmt);vsnprintf(last_log,sizeof(last_log),fmt,ap);va_end(ap);}
static _Atomic uint64_t slept;
static int sceKernelDelayThread(unsigned n){slept+=n;return 0;}
static int clock_seen;
static int fake_clock(clockid_t c,struct timespec *out){clock_seen=c;out->tv_sec=123;out->tv_nsec=456;return 0;}
#define clock_gettime fake_clock
static int read_fault;
static ssize_t fault_read(int fd,void *p,size_t n){
 if(read_fault==1){read_fault=2;errno=EINTR;return -1;}
 if(read_fault==2){read_fault=0;return read(fd,p,n>2?2:n);}
 if(read_fault==3)return 0;
 if(read_fault==4){errno=EIO;return -1;}
 return read(fd,p,n);
}
#define read fault_read
'''
tests=r'''
static void *thread_worker(void *arg){return arg;}
static int once_count;
static struct {uint32_t before;int control;uint32_t after;} guard={0x12345678,0,0x89abcdef};
static void once_init(void){++once_count;usleep(10000);}
static void *once_worker(void *arg){assert(shim_pthread_once(&guard.control,once_init)==0);return NULL;}
int main(void){
 FILE *f=fopen("sample","wb");assert(f);assert(fwrite("abcdef",1,6,f)==6);fclose(f);
 read_fault=1;AAsset *retry=AAssetManager_open(NULL,"sample",3);assert(retry);
 assert(!memcmp(AAsset_getBuffer(retry),"abcdef",6));AAsset_close(retry);
 read_fault=3;assert(!AAssetManager_open(NULL,"sample",3));
 read_fault=4;assert(!AAssetManager_open(NULL,"sample",3));read_fault=0;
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
  struct {uint32_t before;int32_t start,len;uint32_t after;} fdguard={0x12345678,-1,-1,0x89abcdef};
  int fd=AAsset_openFileDescriptor(a,&fdguard.start,&fdguard.len);
  assert(fd>=0 && fdguard.start==0 && fdguard.len==6);
  assert(fdguard.before==0x12345678 && fdguard.after==0x89abcdef);
  AAsset_close(a);
  char fddata[6];assert(read(fd,fddata,sizeof(fddata))==6 && !memcmp(fddata,"abcdef",6));close(fd);
 }
 char longname[600];memset(longname,'a',599);longname[599]=0;
 assert(!AAssetManager_open(NULL,longname,1));
 f=fopen("empty","wb");assert(f);fclose(f);
 AAsset *empty=AAssetManager_open(NULL,"empty",1);assert(empty && AAsset_getBuffer(empty));AAsset_close(empty);
  /* BOOT-01: with tracking off the wrapper must be a pure pass-through. */
  assert(boot01_note_calls==0);
  boot01_tracking_on=1;
  AAsset *tracked=AAssetManager_open(NULL,"sample",3);assert(tracked && AAsset_getLength(tracked)==6);
  assert(boot01_note_calls==1 && boot01_last_path && !strcmp(boot01_last_path,"sample"));
  assert(boot01_last_ok==1 && boot01_last_bytes==6 && boot01_last_elapsed_valid>0);
  assert(AAsset_read(tracked,(void*)"",0)==0);AAsset_close(tracked);
  /* a missing file must be reported as a probe miss, with zero bytes */
  AAsset *missed=AAssetManager_open(NULL,"definitely-absent.xyz",3);
  assert(!missed);
  assert(boot01_note_calls==2 && boot01_last_ok==0 && boot01_last_bytes==0);
  boot01_tracking_on=0;
  AAsset *untracked=AAssetManager_open(NULL,"sample",3);assert(untracked);AAsset_close(untracked);
  assert(boot01_note_calls==2); /* tracking off again: no new note */
 int32_t fd_start=9,fd_len=9;assert(AAsset_openFileDescriptor(NULL,&fd_start,&fd_len)==-1 && fd_start==0 && fd_len==0);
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
 fdtrack_test='''\nvoid test_fd_tracking(void){
 asset_fd_track_open(10);asset_fd_track_open(11);
 assert(g_asset_fd_opened==2 && g_asset_fd_outstanding==2 && g_asset_fd_high_water==2);
 asset_fd_track_close(10,-1);assert(g_asset_fd_close_failed==1 && g_asset_fd_outstanding==2);
 asset_fd_track_close(10,0);assert(g_asset_fd_closed==1 && g_asset_fd_outstanding==1);
 asset_fd_track_open(12);assert(g_asset_fd_outstanding==2 && g_asset_fd_high_water==2);
 for(int fd=100;fd<100+ASSET_FD_TRACK_CAP;++fd)asset_fd_track_open(fd);
 assert(g_asset_fd_untracked==2);
 asset_fd_track_close(999,0);assert(g_asset_fd_closed==1 && g_asset_fd_outstanding==ASSET_FD_TRACK_CAP);
}
'''
 p=Path(d);(p/'test.c').write_text('#define MINIGORE2_PROFILE_DIAGNOSTICS 1\n'+prefix+assets+fdtrack_prefix+fdtrack_decls+asset_fd+clock+logs+thread+once+fdtrack_funcs+fdtrack_test+tests.replace('int main(void){','int main(void){test_fd_tracking();'))
 subprocess.run(['cc','-std=gnu11','-Wall','-Werror','-g','-fsanitize=address,undefined','-pthread',str(p/'test.c'),'-o',str(p/'test')],check=True)
 subprocess.run([str(p/'test')],cwd=p,check=True)
print('PASS: asset cursor/seek/buffering, literal logging, clock mapping, sleep bounds, FD tracking reuse/failure/cap, concurrent four-byte once control')
