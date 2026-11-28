from pathlib import Path
import subprocess,tempfile
s=Path('main.c').read_text();a=s.index('void ndk_prepare_input_coordinates(void)');b=s.index('static void traced_end_input',a)
prefix='''#include <assert.h>
#include <math.h>
static float *engine_touch_ratio;
#define vita_log(...) ((void)0)
'''
test='''int main(void) {
 ndk_prepare_input_coordinates();
 float ratio[2]={INFINITY,INFINITY};engine_touch_ratio=ratio;
 ndk_prepare_input_coordinates();assert(ratio[0]==1 && ratio[1]==1);
 assert((int)(865.0f*ratio[0])==865 && (int)(421.0f*ratio[1])==421);
 ratio[0]=NAN;ratio[1]=0;ndk_prepare_input_coordinates();assert(ratio[0]==1 && ratio[1]==1);
 ratio[0]=2;ratio[1]=-1;ndk_prepare_input_coordinates();assert(ratio[0]==1 && ratio[1]==1);
 ndk_prepare_input_coordinates();assert(ratio[0]==1 && ratio[1]==1);
 return 0;
}'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'t.c').write_text(prefix+s[a:b]+test)
 subprocess.run(['cc','-Wall','-Werror','-fsanitize=address,undefined',str(p/'t.c'),'-o',str(p/'t')],check=True)
 subprocess.run([str(p/'t')],check=True)
shim=Path('ndk_shim.c').read_text();body=shim[shim.index('int AInputQueue_getEvent('):shim.index('int AInputQueue_preDispatchEvent(')]
assert body.index('ndk_prepare_input_coordinates();')<body.index('*out =')
print('PASS: infinite/NaN/zero/stale scale, pixel coordinates, null binding; normalization precedes event exposure')
