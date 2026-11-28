from pathlib import Path
p=Path('diagnostics/check_v10_hooks.py');s=p.read_text().replace('import re','import re\nfrom io import BytesIO').replace("with Path('data/libminigore2.so').open('rb') as f:","with BytesIO(Path('data/libminigore2.so').read_bytes()) as f:");p.write_text(s)
