from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text();s=s.replace('    *out = (AInputEvent *)g_cur;','''    *out = (AInputEvent *)g_cur;
    unsigned seq=diag_input_get;
    if(seq<=32 || seq%256==0)
        vita_log("[INPUT EVENT] seq=%u action=%d source=0x%X pointers=%d first_id=%d x=%d y=%d",
            seq,g_cur->action,(unsigned)g_cur->source,g_cur->nptr,g_cur->id[0],(int)g_cur->x[0],(int)g_cur->y[0]);''')
s=s.replace('ptr_emit(0, 0, on, 240.0f + (float)lx, 400.0f + (float)ly);','''/* Floating joysticks anchor at DOWN; start at neutral then send displacement. */
        if(on && !g_ptr[0].active)ptr_emit(0,0,1,240.0f,400.0f);
        ptr_emit(0, 0, on, 240.0f + (float)lx, 400.0f + (float)ly);''').replace('ptr_emit(1, 1, on, 720.0f + (float)rx, 400.0f + (float)ry);','''if(on && !g_ptr[1].active)ptr_emit(1,1,1,720.0f,400.0f);
        ptr_emit(1, 1, on, 720.0f + (float)rx, 400.0f + (float)ry);''');p.write_text(s)
p=Path('main.c');p.write_text(p.read_text().replace('v7-tutorial-progress','v8-stick-origin-input-trace'))
p=Path('PROJECT_STATUS.md');p.write_text('''# v8 input investigation

Latest v7 run fetched/finished 448 input events, then stalled at 193 completed
swaps. No dump was listed. Source disassembly confirms the engine accepts
source 0x1002 and reads coordinates via the base AAPCS return convention.

v8 starts virtual analog-stick touches at their neutral anchors before
emitting displacement. Previously a stick already held off-center started
DOWN at the displaced position, so a floating joystick could treat that as
neutral. Sampled event traces now show actions, source, IDs and coordinates
actually returned to the engine. This does not establish the cause of physical
touchscreen non-response or the damage freeze; both still need investigation.

'''+p.read_text())
p=Path('package_sources.py');p.write_text(p.read_text().replace('minigore2-v7-tutorial-sources.zip','minigore2-v8-input-sources.zip').replace('diagnostics/v7-build.log','diagnostics/v8-build.log'))
