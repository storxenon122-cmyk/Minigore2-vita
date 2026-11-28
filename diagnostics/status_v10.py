from pathlib import Path
p=Path('PROJECT_STATUS.md');p.write_text(Path('diagnostics/v10-status-prefix.txt').read_text(encoding='utf-8-sig')+p.read_text())
