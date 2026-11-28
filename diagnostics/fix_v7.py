from pathlib import Path
p=Path('ndk_shim.c');s=p.read_text().replace('_Atomic unsigned diag_polls,diag_input_get,diag_input_finish;\n','');s=s.replace('int ALooper_pollAll(int timeout_ms,','static _Atomic unsigned diag_polls,diag_input_get,diag_input_finish;\nint ALooper_pollAll(int timeout_ms,',1);p.write_text(s)
