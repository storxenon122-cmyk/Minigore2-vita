from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();i=s.index('int shim_nanosleep(')
s=s[:i]+'''/* bionic adds timezone fields after the nine standard struct tm integers. */
typedef struct AndroidTm {
    int32_t tm_sec,tm_min,tm_hour,tm_mday,tm_mon,tm_year,tm_wday,tm_yday,tm_isdst;
    int32_t tm_gmtoff;
    const char *tm_zone;
} AndroidTm;
_Static_assert(sizeof(AndroidTm)==44, "Android ARM tm size");
#define TM_FIELDS(X) X(tm_sec) X(tm_min) X(tm_hour) X(tm_mday) X(tm_mon) X(tm_year) X(tm_wday) X(tm_yday) X(tm_isdst)
static struct tm native_tm(const AndroidTm *a) {
    struct tm t={0};
#define TM_COPY(f) t.f=a->f;
    TM_FIELDS(TM_COPY)
#undef TM_COPY
    return t;
}
static void android_tm(AndroidTm *a,const struct tm *t) {
#define TM_COPY(f) a->f=t->f;
    TM_FIELDS(TM_COPY)
#undef TM_COPY
    static char zone[32];
    char offset[16]={0};int hh=0,mm=0;
    strftime(offset,sizeof(offset),"%z",t);
    if((offset[0]=='+' || offset[0]=='-') && sscanf(offset+1,"%2d%2d",&hh,&mm)==2)
        a->tm_gmtoff=(offset[0]=='-' ? -1 : 1)*(hh*3600+mm*60);
    else a->tm_gmtoff=0;
    if(!strftime(zone,sizeof(zone),"%Z",t))zone[0]=0;
    a->tm_zone=zone;
}
#undef TM_FIELDS
static AndroidTm *shim_localtime(const time_t *value) {
    static AndroidTm result;
    struct tm t;
    if(!value || !localtime_r(value,&t))return NULL;
    android_tm(&result,&t);return &result;
}
static time_t shim_mktime(AndroidTm *value) {
    if(!value){errno=EINVAL;return (time_t)-1;}
    struct tm t=native_tm(value);
    time_t result=mktime(&t);android_tm(value,&t);return result;
}
static size_t shim_strftime(char *out,size_t size,const char *fmt,const AndroidTm *value) {
    if(!value)return 0;
    struct tm t=native_tm(value);return strftime(out,size,fmt,&t);
}
static size_t shim_wcsftime(wchar_t *out,size_t size,const wchar_t *fmt,const AndroidTm *value) {
    if(!value)return 0;
    struct tm t=native_tm(value);return wcsftime(out,size,fmt,&t);
}

'''+s[i:]
s=s.replace('D(time), D(clock), D(difftime), D(localtime), D(mktime), D(strftime),\n    D(wcsftime),','D(time), D(clock), D(difftime), {"localtime", (uintptr_t)&shim_localtime},\n    {"mktime", (uintptr_t)&shim_mktime}, {"strftime", (uintptr_t)&shim_strftime},\n    {"wcsftime", (uintptr_t)&shim_wcsftime},')
p.write_text(s)
p=Path('test_io_regressions.py');s=p.read_text().replace("clock=section(shim,'int shim_clock_gettime','long   shim_syscall')", "clock=section(shim,'int shim_clock_gettime','long   shim_syscall').replace('_Static_assert(sizeof(AndroidTm)==44, \"Android ARM tm size\");','')")
s=s.replace('#include <time.h>', '#include <time.h>\n#include <wchar.h>')
s=s.replace(' pthread_t threads[8];', ''' setenv("TZ","UTC",1);tzset();
 time_t epoch=0;AndroidTm *calendar=shim_localtime(&epoch);
 assert(calendar && calendar->tm_year==70 && calendar->tm_gmtoff==0 && calendar->tm_zone);
 AndroidTm copy=*calendar;char date[32];wchar_t wdate[32];
 assert(shim_mktime(&copy)==0);
 assert(shim_strftime(date,sizeof(date),"%Y-%m-%d",&copy)==10 && !strcmp(date,"1970-01-01"));
 assert(shim_wcsftime(wdate,32,L"%Y",&copy)==4 && !wcscmp(wdate,L"1970"));
 pthread_t threads[8];''')
p.write_text(s)
