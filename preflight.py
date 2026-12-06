#!/usr/bin/env python3
"""Validate checked-in build sources and fingerprint the resulting Vita package."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess

ROOT = Path(__file__).resolve().parent
SOURCES = (
    'CMakeLists.txt', 'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c',
    'build_all.sh', 'preflight.py', 'sync_build_sources.py', 'deploy.sh',
    'deployfr.sh', 'ftp_upload.py', 'test_deploy_offline.py', 'test_input.py',
    'test_io_regressions.py', 'test_shim_regressions.py',
)
BUILD_INPUTS = (
    'CMakeLists.txt', 'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c',
    'build_all.sh', 'preflight.py', 'sync_build_sources.py', 'deploy.sh',
    'deployfr.sh', 'ftp_upload.py', 'test_input.py', 'test_io_regressions.py',
    'test_shim_regressions.py', 'data/libminigore2.so',
)
# Decoder, timing header and all regression harnesses are part of candidate identity.
EXTRA_INPUTS = ('mem02_policy.h', 'mem01_sample.h', 'trans01_trace.h', 'input03_policy.h', 'input03_engine.h', 'fps60_policy.h', 'timing_tool.h', 'boot01_policy.h',
                'gl01_compat.h',
                'third_party/stb/stb_vorbis.c', 'third_party/stb/stb_vorbis.h')
EXTRA_INPUTS += ('boot02_assets.h','boot02_engine.h')
EXTRA_INPUTS = tuple(p for p in EXTRA_INPUTS if (ROOT / p).is_file())
TEST_INPUTS = tuple(p.name for p in sorted(ROOT.glob('test_*.py')))
SOURCES = tuple(dict.fromkeys(SOURCES + EXTRA_INPUTS + TEST_INPUTS))
BUILD_INPUTS = tuple(dict.fromkeys(BUILD_INPUTS + EXTRA_INPUTS + TEST_INPUTS))
REQUIRED_HEADERS = (
    'third_party/SLES/OpenSLES.h',
    'third_party/SLES/OpenSLES_Android.h',
    'third_party/SLES/OpenSLES_Platform.h',
)
def run(args):
    subprocess.run(args, cwd=ROOT, check=True)


def check_sources():
    missing = [name for name in SOURCES + REQUIRED_HEADERS if not (ROOT / name).is_file()]
    if missing:
        raise ValueError('required source/header missing: ' + ', '.join(missing))
    builder = (ROOT / 'build_all.sh').read_text(encoding='utf-8')
    if re.search(r"cat\s+<<\s*['\"]?\w+['\"]?\s*>\s*(?:CMakeLists\.txt|main\.c|ndk_shim\.c|bridge\.c|opensl_audio\.c|ftp_upload\.py|deploy\.sh)", builder):
        raise ValueError('build_all.sh must not regenerate checked-in sources from embedded heredocs')
    cmake = (ROOT / 'CMakeLists.txt').read_text(encoding='utf-8')
    for name in ('main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c'):
        if not re.search(r'add_executable\s*\([^)]*\b' + re.escape(name) + r'\b', cmake, re.S):
            raise ValueError(f'CMakeLists.txt does not compile {name}')
    for name in ('main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c'):
        source = (ROOT / name).read_text(encoding='utf-8')
        code = re.sub(r'/\*.*?\*/|//[^\n]*|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'', '', source, flags=re.S)
        depth = 0
        for ch in code:
            depth += (ch == '{') - (ch == '}')
            if depth < 0:
                raise ValueError(f'{name}: unmatched closing brace')
        if depth:
            raise ValueError(f'{name}: unbalanced braces')
    for script in ('build_all.sh', 'deploy.sh', 'deployfr.sh'):
        run(['bash', '-n', script])
    for script in ('preflight.py', 'sync_build_sources.py', 'ftp_upload.py'):
        run([os.environ.get('PYTHON', 'python3'), '-m', 'py_compile', script])
    print('Pre-flight: source identity, required OpenSL headers, braces and shell/Python syntax OK', flush=True)


def compile_check():
    sdk = os.environ.get('VITASDK')
    if not sdk:
        raise ValueError('VITASDK must be set for compiler checks')
    cc = str(Path(sdk) / 'bin/arm-vita-eabi-gcc')
    if not Path(cc).is_file():
        raise ValueError(f'Vita compiler missing: {cc}')
    common = [cc, '-std=gnu11', '-mcpu=cortex-a9', '-mfpu=neon', '-mfloat-abi=hard',
              '-Wall', '-Werror', '-fsyntax-only', '-I.']
    sources = ['main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c']
    for verbose in ('0', '1'):
        for profile in ('0', '1'):
            for msaa in ('0', '1'):
                defs = [f'-DMINIGORE2_VERBOSE_DIAGNOSTICS={verbose}',
                        f'-DMINIGORE2_PROFILE_DIAGNOSTICS={profile}',
                        f'-DMINIGORE2_MSAA_2X={msaa}']
                run(common + defs + sources)
    run(common + ['-DMINIGORE2_EXPERIMENTAL_60FPS=1'] + sources)
    for verbose in ('0', '1'):
        run(common + ['-DMINIGORE2_ASTRA_SFX_DIAG=1',
                      f'-DMINIGORE2_VERBOSE_DIAGNOSTICS={verbose}'] + sources)
    print('Pre-flight: Vita compiler -Wall -Werror passed (all diagnostics/MSAA option combinations)', flush=True)


def fingerprint(build_dir, vpk_name):
    outputs = tuple(str(build_dir / name) for name in
                    ('minigore2', 'minigore2.velf', 'minigore2.self', vpk_name, 'CMakeCache.txt'))
    paths = SOURCES + REQUIRED_HEADERS + ('data/libminigore2.so',) + outputs
    return {name: hashlib.sha256((ROOT / name).read_bytes()).hexdigest()
            for name in paths if (ROOT / name).is_file()}


def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('--compile', action='store_true')
    ap.add_argument('--build-dir', default='build', help='build directory to fingerprint (inside workspace)')
    ap.add_argument('--vpk-name', default='minigore2.vpk', help='expected VPK name inside build directory')
    mode = ap.add_mutually_exclusive_group()
    mode.add_argument('--record-build', action='store_true')
    mode.add_argument('--verify-build', action='store_true')
    args = ap.parse_args()
    check_sources()
    if args.compile or args.record_build or args.verify_build:
        compile_check()
    build_dir = Path(args.build_dir)
    if not build_dir.is_absolute():
        build_dir = ROOT / build_dir
    build_dir = build_dir.resolve()
    if ROOT.resolve() not in build_dir.parents:
        raise ValueError('build directory must remain inside the workspace')
    relative_build_dir = build_dir.relative_to(ROOT.resolve())
    expected_outputs = tuple(str(relative_build_dir / name) for name in
                             ('minigore2', 'minigore2.velf', 'minigore2.self', args.vpk_name, 'CMakeCache.txt'))
    required = BUILD_INPUTS + REQUIRED_HEADERS + expected_outputs
    stamp = build_dir / 'preflight.json'
    if args.record_build:
        stamp.write_text(json.dumps(fingerprint(relative_build_dir, args.vpk_name), indent=2) + '\n', encoding='utf-8')
        print('Pre-flight: recorded source, configuration and artifact SHA-256 hashes')
    if args.verify_build:
        current = fingerprint(relative_build_dir, args.vpk_name)
        recorded = json.loads(stamp.read_text(encoding='utf-8')) if stamp.exists() else {}
        if any(name not in recorded or recorded[name] != current.get(name) for name in required):
            raise ValueError('Build is missing, stale, or incomplete; run the matching non-deploy build command first')
        print('Pre-flight: build sources, configuration and artifacts match recorded SHA-256 hashes')


if __name__ == '__main__':
    main()
