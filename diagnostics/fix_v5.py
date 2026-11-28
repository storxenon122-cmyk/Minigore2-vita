from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text().replace('if (g_ev_head != g_ev_tail) {\n        return 0;', 'if (g_ev_head != g_ev_tail) {\n        g_ev_tail = (g_ev_tail + 1) % EVQ;').replace('static int       g_errno;\n','')
s='\n'.join(l for l in s.split('\n') if '"slCreateOutputMix"' not in l and '"slObjectDestroy"' not in l)
p.write_text(s)
