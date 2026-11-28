import urllib.request,base64
from pathlib import Path
for name in ('pthread.h','time.h'):
 url='https://android.googlesource.com/platform/bionic/+/android-5.1.1_r38/libc/include/'+name+'?format=TEXT'
 data=base64.b64decode(urllib.request.urlopen(url,timeout=30).read())
 Path('diagnostics/bionic-'+name).write_bytes(data)
 print(name)
 for line in data.decode().splitlines():
  if any(x in line for x in ['pthread_once_t','PTHREAD_MUTEX_INITIALIZER','PTHREAD_RECURSIVE_MUTEX_INITIALIZER','PTHREAD_ERRORCHECK_MUTEX_INITIALIZER','tm_gmtoff','tm_zone']):print(line)
