from urllib.request import urlopen
from pathlib import Path
import base64
root=Path('third_party/SLES'); root.mkdir(parents=True,exist_ok=True)
base='https://android.googlesource.com/platform/frameworks/wilhelm/+/android-5.1.1_r38/include/SLES/'
for name in ['OpenSLES.h','OpenSLES_Platform.h','OpenSLES_Android.h','OpenSLES_AndroidConfiguration.h','OpenSLES_AndroidMetadata.h']:
 try:
  data=base64.b64decode(urlopen(base+name+'?format=TEXT',timeout=20).read());(root/name).write_bytes(data);print(name,len(data))
 except Exception as e:print(name,e)
url='https://android.googlesource.com/platform/bionic/+/android-5.1.1_r38/libc/include/sys/stat.h?format=TEXT'
Path('diagnostics/bionic-stat.h').write_bytes(base64.b64decode(urlopen(url,timeout=20).read()))
