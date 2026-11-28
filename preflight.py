#!/usr/bin/env python3
"""Check generated sources, C syntax, and the exact artifacts approved for FTP."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess

ROOT = Path(__file__).resolve().parent
GENERATED = ('CMakeLists.txt', 'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c', 'ftp_upload.py', 'deploy.sh')
INPUTS = GENERATED + ('build_all.sh', 'preflight.py', 'data/libminigore2.so', 'libshacccg.suprx', 'third_party/SLES/OpenSLES.h', 'third_party/SLES/OpenSLES_Platform.h')
ARTIFACTS = ('build/minigore2', 'build/minigore2.velf', 'build/minigore2.self', 'build/minigore2.vpk')


def check_sources():
    script = (ROOT / 'build_all.sh').read_text(encoding='utf-8')
    for name in GENERATED:
        pattern = r"cat << '([^']+)' > " + re.escape(name) + r'\n(.*?)\n\1\n'
        match = re.search(pattern, script, re.S)
        if not match or match[2] + '\n' != (ROOT / name).read_text(encoding='utf-8'):
            raise ValueError(f'{name}: heredoc differs from source; synchronize before building')
    for name in ('main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c'):
        source = (ROOT / name).read_text(encoding='utf-8')
        # Strip comments/literals before checking structural delimiters.
        code = re.sub(r'/\*.*?\*/|//[^\n]*|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'', '', source, flags=re.S)
        depth = 0
        for ch in code:
            depth += (ch == '{') - (ch == '}')
            if depth < 0:
                raise ValueError(f'{name}: unmatched closing brace')
        if depth:
            raise ValueError(f'{name}: unbalanced braces')
    subprocess.run(['bash', '-n', 'build_all.sh'], cwd=ROOT, check=True)
    subprocess.run(['bash', '-n', 'deploy.sh'], cwd=ROOT, check=True)
    print('Pre-flight: all source heredocs match, braces balanced, shell syntax OK', flush=True)


def compile_check():
    sdk = os.environ.get('VITASDK')
    if not sdk:
        raise ValueError('VITASDK must be set for compiler checks')
    cc = str(Path(sdk) / 'bin/arm-vita-eabi-gcc')
    subprocess.run([cc, '-std=gnu11', '-mcpu=cortex-a9', '-mfpu=neon', '-mfloat-abi=hard',
                    '-Wall', '-Werror', '-fsyntax-only', '-I.', 'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c'],
                   cwd=ROOT, check=True)
    print('Pre-flight: Vita compiler -Wall -Werror syntax checks passed', flush=True)


def fingerprint():
    return {name: hashlib.sha256((ROOT/name).read_bytes()).hexdigest()
            for name in INPUTS + ARTIFACTS}


def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('--compile', action='store_true')
    mode = ap.add_mutually_exclusive_group()
    mode.add_argument('--record-build', action='store_true')
    mode.add_argument('--verify-build', action='store_true')
    args = ap.parse_args()
    check_sources()
    if args.compile or args.record_build or args.verify_build:
        compile_check()
    stamp = ROOT / 'build/preflight.json'
    if args.record_build:
        stamp.write_text(json.dumps(fingerprint(), indent=2) + '\n', encoding='utf-8')
        print('Pre-flight: recorded source and artifact SHA-256 hashes')
    if args.verify_build:
        if not stamp.exists() or json.loads(stamp.read_text()) != fingerprint():
            raise ValueError('Build is missing or stale; run bash build_all.sh --no-deploy first')
        print('Pre-flight: deployment sources and artifacts match the checked build')


if __name__ == '__main__':
    main()
