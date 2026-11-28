from pathlib import Path
p=Path('main.c');s=p.read_text().replace('v11-input-coordinate-scale','v12-stick-centers');s='#include <math.h>\n'+s
s=s.replace('static float *engine_touch_ratio;', 'static float *engine_touch_ratio;\ntypedef float __attribute__((pcs("aapcs"))) EngineStickSize(void);\nstatic EngineStickSize *engine_stick_size;')
block='''/* The engine's fixed pads use radius=size/2 and bottom-origin centers.
 * Convert only synthetic stick pointers; physical touchscreen pixels stay intact. */
void ndk_map_stick_coordinates(int slot,float *x,float *y) {
    if(slot<0 || slot>1 || !engine_stick_size)return;
    float radius=engine_stick_size()*0.5f;
    if(!isfinite(radius) || radius<1.0f || radius>240.0f)return;
    float dx=*x-(slot ? 720.0f : 240.0f),dy=*y-400.0f;
    dx/=dx<0 ? 128.0f : 127.0f;
    dy/=dy<0 ? 128.0f : 127.0f;
    float length=sqrtf(dx*dx+dy*dy);
    const float dead=24.0f/128.0f;
    float gain=0.0f;
    if(length>dead) {
        float amount=((length>1.0f ? 1.0f : length)-dead)/(1.0f-dead);
        gain=radius*amount/length;
    }
    *x=(float)(int)(slot ? 960.0f-radius : radius)+dx*gain;
    *y=(float)(543-(int)radius)+dy*gain;
}
'''
s=s.replace('static void traced_touch_event(',block+'static void traced_touch_event(')
s=s.replace('    engine_touch_ratio=(float *)so_symbol', '''    engine_stick_size=(EngineStickSize *)so_symbol(m,"_Z19getVirtualStickSizev");
    if(!engine_stick_size) {
        vita_log("[FATAL] Engine joystick geometry symbol missing");sceKernelExitProcess(1);
    }
    engine_touch_ratio=(float *)so_symbol''');p.write_text(s)
p=Path('ndk_shim.c');s=p.read_text().replace('extern void ndk_prepare_input_coordinates(void);','extern void ndk_prepare_input_coordinates(void);\nextern void ndk_map_stick_coordinates(int slot,float *x,float *y);')
s=s.replace('    *out = (AInputEvent *)g_cur;', '''    for(int i=0;i<g_cur->nptr;++i)
        if(g_cur->id[i]<2)ndk_map_stick_coordinates(g_cur->id[i],&g_cur->x[i],&g_cur->y[i]);
    *out = (AInputEvent *)g_cur;''');p.write_text(s)
p=Path('test_input.py');s=p.read_text().replace('static void ndk_prepare_input_coordinates(void) {}','static void ndk_prepare_input_coordinates(void) {}\nstatic void ndk_map_stick_coordinates(int slot,float *x,float *y) {(void)slot;(void)x;(void)y;}');p.write_text(s)
p=Path('package_sources.py');s=p.read_text().replace('v11-build.log','v12-build.log').replace('minigore2-v11-input-sources.zip','minigore2-v12-stick-sources.zip').replace("'test_input_scale.py',", "'test_input_scale.py', 'test_stick_mapping.py',");p.write_text(s)
Path('diagnostics/verify_v12_ftp.py').write_text(Path('diagnostics/verify_v11_ftp.py').read_text().replace('v11-deployment','v12-deployment'))
