#!/usr/bin/env python3
"""Explicitly update the builder heredocs after editing their source files."""
from pathlib import Path
import re
from preflight import GENERATED, ROOT, check_sources

path = ROOT / 'build_all.sh'
script = path.read_text(encoding='utf-8')
for name in GENERATED:
    pattern = r"(cat << '([^']+)' > " + re.escape(name) + r'\n)(.*?)(\n\2\n)'
    body = (ROOT / name).read_text(encoding='utf-8').rstrip('\n')
    script, count = re.subn(pattern, lambda m: m[1] + body + m[4], script, flags=re.S)
    if count != 1:
        raise ValueError(f'Expected exactly one heredoc for {name}, found {count}')
path.write_text(script, encoding='utf-8', newline='\n')
check_sources()
