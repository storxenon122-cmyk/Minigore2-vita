from pathlib import Path
p=Path('bridge.c')
unary_double='acos asin atan ceil cos exp floor log rint sin sqrt tan'.split()
unary_float='asinf cosf floorf logf rintf sinf sqrtf tanf'.split()
binary_double='atan2 fmod pow'.split(); binary_float='atan2f fmodf powf'.split()
s='''/* Android base AAPCS -> Vita hard-float bridges. */
#include <vitaGL.h>
#include <math.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <psp2/kernel/threadmgr.h>
#include <psp2/kernel/processmgr.h>
extern void vita_log(const char *, ...);
#define ANDROID_ABI __attribute__((pcs("aapcs")))
'''
entries=[]
for names,typ,nargs in [(unary_double,'double',1),(unary_float,'float',1),(binary_double,'double',2),(binary_float,'float',2)]:
 for n in names:
  params=f'{typ} a' + (f', {typ} b' if nargs==2 else '')
  args='a, b' if nargs==2 else 'a'
  s+=f'static {typ} ANDROID_ABI android_{n}({params}) {{ return {n}({args}); }}\n'
  entries.append(n)
for typ,n,params,args in [('double','ldexp','double a, int e','a, e'),('double','strtod','const char *s, char **end','s, end'),('double','difftime','time_t a, time_t b','a, b')]:
 s+=f'static {typ} ANDROID_ABI android_{n}({params}) {{ return {n}({args}); }}\n';entries.append(n)
for n,params,args in [('glClearColor','GLfloat r, GLfloat g, GLfloat b, GLfloat a','r,g,b,a'),('glClearDepthf','GLfloat d','d'),('glLineWidth','GLfloat w','w'),('glPolygonOffset','GLfloat f, GLfloat u','f,u'),('glUniform1f','GLint l, GLfloat v','l,v')]:
 s+=f'static void ANDROID_ABI android_{n}({params}) {{ {n}({args}); }}\n';entries.append(n)
s+='''
static void shader_failure(const char *stage, GLuint id) {
    vita_log("[FATAL] %s %u failed; stopping before an invalid GPU program is used", stage, id);
    sceKernelDelayThread(1000000);
    sceKernelExitProcess(1);
}
static void android_glCompileShader(GLuint id) {
    GLint status = GL_FALSE;
    GLchar info[2048] = {0};
    glCompileShader(id);
    glGetShaderiv(id, GL_COMPILE_STATUS, &status);
    glGetShaderInfoLog(id, sizeof(info), NULL, info);
    vita_log("[SHADER] compile id=%u status=%d %s", id, status, info);
    if (!status) shader_failure("shader compile", id);
}
static void android_glLinkProgram(GLuint id) {
    GLint status = GL_FALSE;
    GLchar info[2048] = {0};
    glLinkProgram(id);
    glGetProgramiv(id, GL_LINK_STATUS, &status);
    glGetProgramInfoLog(id, sizeof(info), NULL, info);
    vita_log("[SHADER] link id=%u status=%d %s", id, status, info);
    if (!status) shader_failure("shader link", id);
}
static EGLBoolean android_eglSwapBuffers(EGLDisplay d, EGLSurface s) {
    static unsigned frames;
    EGLBoolean result = eglSwapBuffers(d, s);
    ++frames;
    if (frames == 1 || frames == 60 || frames % 600 == 0)
        vita_log("[FRAME] presented=%u result=%u", frames, result);
    return result;
}
'''
entries+=['glCompileShader','glLinkProgram','eglSwapBuffers']
s+='void *android_bridge_lookup(const char *name) {\n'
for n in entries:s+=f'    if (!strcmp(name, "{n}")) return (void *)&android_{n};\n'
s+='    return NULL;\n}\n'
p.write_text(s)
p=Path('main.c');s=p.read_text().replace('v3-cleanup-config-abi','v4-boot-abi-shaders')
s=s.replace('static so_module g_mod;', 'static so_module g_mod;\nextern void *android_bridge_lookup(const char *name);')
s=s.replace('    vglWaitVblankStart(GL_TRUE);', '    vglSetSemanticBindingMode(VGL_MODE_GLOBAL);\n    vita_log("[SHADER] using eager compilation with global varying bindings");\n    vglWaitVblankStart(GL_TRUE);')
s=s.replace('        if (!fn)\n            fn = (uintptr_t)vglGetProcAddress(name);', '        {\n            void *bridge = android_bridge_lookup(name);\n            if (bridge) fn = (uintptr_t)bridge;\n        }\n        if (!fn)\n            fn = (uintptr_t)vglGetProcAddress(name);')
s=s.replace('if (++ticks >= 60)', 'if (++ticks >= 600)')
p.write_text(s)
p=Path('ndk_shim.c');s=p.read_text()
s=s.replace('static size_t shim_memmem', 'static void *shim_memmem').replace('if (nl == 0) return 0;', 'if (nl == 0) return (void *)h;').replace('if (hl < nl) return (size_t)-1;', 'if (hl < nl) return NULL;').replace('if (!memcmp(hp + i, nd, nl)) return i;', 'if (!memcmp(hp + i, nd, nl)) return (void *)(hp + i);').replace('    return (size_t)-1;', '    return NULL;')
# Float-valued NDK calls are also invoked with Android base AAPCS.
import re
s=re.sub(r'float\s+(AMotionEvent_\w+)\(',r'float __attribute__((pcs("aapcs"))) \1(',s)
# Forward declarations allow dynamic symbol lookup to use identical wrappers.
s=s.replace('void  *shim_dlsym(void *handle, const char *sym)\n{\n    vita_log', 'extern void *android_bridge_lookup(const char *name);\nextern so_default_dynlib *ndk_get_dynlib(void);\nextern int ndk_get_dynlib_count(void);\nvoid *android_get_proc(const char *sym) {\n    void *p;\n    if (!sym) return NULL;\n    p = android_bridge_lookup(sym);\n    if (p) return p;\n    so_default_dynlib *table = ndk_get_dynlib();\n    for (int i = 0; i < ndk_get_dynlib_count(); ++i)\n        if (!strcmp(sym, table[i].symbol)) return (void *)table[i].func;\n    extern void *vglGetProcAddress(const char *);\n    return vglGetProcAddress(sym);\n}\nvoid  *shim_dlsym(void *handle, const char *sym)\n{\n    void *p = android_get_proc(sym);\n    if (p) return p;\n    vita_log')
s=s.replace('{"eglGetProcAddress",      (uintptr_t)&vglGetProcAddress}', '{"eglGetProcAddress",      (uintptr_t)&android_get_proc}')
p.write_text(s)
p=Path('CMakeLists.txt');s=p.read_text().replace('main.c ndk_shim.c)', 'main.c ndk_shim.c bridge.c)').replace('-ffast-math ', '')
p.write_text(s)
p=Path('preflight.py');s=p.read_text().replace("'main.c', 'ndk_shim.c', 'ftp_upload.py'", "'main.c', 'ndk_shim.c', 'bridge.c', 'ftp_upload.py'").replace("('main.c', 'ndk_shim.c')", "('main.c', 'ndk_shim.c', 'bridge.c')").replace("'main.c', 'ndk_shim.c'],", "'main.c', 'ndk_shim.c', 'bridge.c'],").replace('all five heredocs', 'all source heredocs')
p.write_text(s)
p=Path('build_all.sh');s=p.read_text();needle='# ------------------------------------------------------------- 5. deploy.sh'
assert needle in s
s=s.replace(needle,"cat << 'BRIDGE_EOF' > bridge.c\n"+Path('bridge.c').read_text()+"BRIDGE_EOF\n\n"+needle)
p.write_text(s)
