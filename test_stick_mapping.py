from pathlib import Path
import subprocess,tempfile
s=Path('main.c').read_text();s=s[s.index('void ndk_map_stick_coordinates('):s.index('static void traced_touch_event(')]
prefix='''#include <math.h>
#include <assert.h>
static float size(void){return 200.0f;}
static float (*engine_stick_size)(void)=size;
'''
test='''int main(void){
 for(int slot=0;slot<2;++slot){
 float origin=slot?720:240,center=slot?860:100,x=origin,y=400;
 ndk_map_stick_coordinates(slot,&x,&y);assert(x==center && y==443);
 x=origin;y=272;ndk_map_stick_coordinates(slot,&x,&y);assert(x==center && y==343);
 x=origin;y=527;ndk_map_stick_coordinates(slot,&x,&y);assert(x==center && y==543);
 x=origin-128;y=400;ndk_map_stick_coordinates(slot,&x,&y);assert(x==center-100 && y==443);
 x=origin+127;y=400;ndk_map_stick_coordinates(slot,&x,&y);assert(x==center+100 && y==443);
 x=origin;y=450;ndk_map_stick_coordinates(slot,&x,&y);assert(y>443 && y<543 && x==center);
 x=origin+127;y=527;ndk_map_stick_coordinates(slot,&x,&y);
 assert(fabsf(hypotf(x-center,y-443)-100)<0.001);
 }
 float x=99,y=88;ndk_map_stick_coordinates(2,&x,&y);assert(x==99 && y==88);
 return 0;
}'''
with tempfile.TemporaryDirectory() as d:
 p=Path(d);(p/'t.c').write_text(prefix+s+test)
 subprocess.run(['cc','-Wall','-Werror','-fsanitize=address,undefined',str(p/'t.c'),'-lm','-o',str(p/'t')],check=True)
 subprocess.run([str(p/'t')],check=True)
print('PASS: exact pad centers, symmetric four directions, proportional partial movement, diagonal radius, untouched physical touch')
