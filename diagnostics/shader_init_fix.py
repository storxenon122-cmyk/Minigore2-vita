from pathlib import Path
p=Path('main.c');s=p.read_text();s=s.replace('r = sceKernelLoadStartModule(paths[i], 0, NULL, 0, NULL, NULL);','r = shark_init(paths[i]);').replace('[SHADER] %s loaded: 0x%08X','[SHADER] vitaShaRK initialized using %s: 0x%08X')
s=s.replace('static void init_vita_gl(void)', 'static void shader_compiler_log(const char *msg, shark_log_level level, int line)\n{\n    vita_log("[SHADER] compiler level=%d line=%d: %s", (int)level, line, msg ? msg : "");\n}\n\nstatic void init_vita_gl(void)')
s=s.replace('    vglSetSemanticBindingMode(VGL_MODE_GLOBAL);','    shark_install_log_cb(shader_compiler_log);\n    vglSetSemanticBindingMode(VGL_MODE_GLOBAL);')
p.write_text(s)
