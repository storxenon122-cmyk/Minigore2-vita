from pathlib import Path
p=Path('main.c');s=p.read_text().replace('v10-input-frame-delivery','v11-input-coordinate-scale').replace('static const float *engine_touch_ratio;','static float *engine_touch_ratio;')
s=s.replace('static unsigned touch_trace,process_trace,ui_trace;', '''static unsigned touch_trace,process_trace,ui_trace;
/* Vita touch coordinates are already converted to the actual 960x544
 * framebuffer in ndk_shim.c. setBuffersGeometry cannot resize that buffer.
 * Android's native/buffer ratio is therefore exactly one on this platform.
 * Apply BEFORE Android reads X/Y and multiplies, not after integer saturation. */
void ndk_prepare_input_coordinates(void) {
    if(engine_touch_ratio &&
       (engine_touch_ratio[0]!=1.0f || engine_touch_ratio[1]!=1.0f)) {
        static unsigned repairs;
        if(++repairs<=8 || repairs%256==0)
            vita_log("[INPUT SCALE] platform mapping %.3f,%.3f -> 1,1 (960x544)",
                     engine_touch_ratio[0],engine_touch_ratio[1]);
        engine_touch_ratio[0]=1.0f;
        engine_touch_ratio[1]=1.0f;
    }
}''').replace('engine_touch_ratio=(const float *)','engine_touch_ratio=(float *)')
p.write_text(s)
p=Path('ndk_shim.c');s=p.read_text().replace('int AInputQueue_getEvent(AInputQueue *queue, AInputEvent **out)', 'extern void ndk_prepare_input_coordinates(void);\nint AInputQueue_getEvent(AInputQueue *queue, AInputEvent **out)').replace('    g_input_delivered=1;\n    ++diag_input_get;', '    ndk_prepare_input_coordinates();\n    g_input_delivered=1;\n    ++diag_input_get;');p.write_text(s)
p=Path('test_input.py');s=p.read_text().replace('static unsigned diag_input_get,diag_input_finish;', 'static unsigned diag_input_get,diag_input_finish;\nstatic void ndk_prepare_input_coordinates(void) {}');p.write_text(s)
p=Path('package_sources.py');s=p.read_text().replace('v10-build.log','v11-build.log').replace('minigore2-v10-input-sources.zip','minigore2-v11-input-sources.zip').replace("'test_rng.py',", "'test_rng.py', 'test_input_scale.py',");p.write_text(s)
p=Path('diagnostics/verify_v11_ftp.py');p.write_text(Path('diagnostics/verify_v10_ftp.py').read_text().replace('v10-deployment','v11-deployment'))
