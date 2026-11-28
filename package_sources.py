#!/usr/bin/env python3
"""Create a verified source-only ZIP that extracts directly over this project."""
import hashlib
from pathlib import Path
import zipfile
from preflight import ROOT, check_sources

FILES = (
    'main.c', 'ndk_shim.c', 'bridge.c', 'opensl_audio.c', 'build_all.sh', 'CMakeLists.txt',
    'PROJECT_STATUS.md', 'deploy.sh', 'ftp_upload.py', 'preflight.py',
    'sync_build_sources.py', 'inspect_crash.py', 'map_dump_pcs.py',
    'test_shim_regressions.py', 'test_audio.py', 'test_input.py', 'test_io_regressions.py',
    'test_pipes.py', 'test_sync.py', 'test_looper.py', 'test_rng.py', 'test_input_scale.py', 'test_stick_mapping.py', 'package_sources.py',
    'third_party/SLES/OpenSLES.h', 'third_party/SLES/OpenSLES_Platform.h',
    'diagnostics/v12-build.log', 'diagnostics/check_v10_hooks.py', 'diagnostics/v4-live-log.txt', 'diagnostics/v3-before/latest-analysis.txt',
    'diagnostics/v3-before/run3-analysis.txt', 'diagnostics/v3-before/SHA256SUMS',
)


def main():
    check_sources()
    out = ROOT / 'artifacts/minigore2-v12-stick-sources.zip'
    out.parent.mkdir(exist_ok=True)
    payload = {name: (ROOT/name).read_bytes().replace(b'\r\n', b'\n') for name in FILES}
    payload['SOURCE_SHA256SUMS.txt'] = ''.join(
        f'{hashlib.sha256(data).hexdigest()}  {name}\n' for name, data in payload.items()
    ).encode()
    with zipfile.ZipFile(out, 'w', zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for name, data in payload.items():
            info = zipfile.ZipInfo(name)
            info.create_system = 3
            info.external_attr = (0o100755 if name.endswith(('.sh', '.py')) else 0o100644) << 16
            info.compress_type = zipfile.ZIP_DEFLATED
            z.writestr(info, data)
    with zipfile.ZipFile(out) as z:
        assert z.testzip() is None
        assert set(z.namelist()) == set(payload)
        for name, data in payload.items():
            assert z.read(name) == data, name
    digest = hashlib.sha256(out.read_bytes()).hexdigest()
    out.with_suffix('.zip.sha256').write_text(f'{digest}  {out.name}\n')
    print(f'{out}\n{out.stat().st_size} bytes, {len(payload)} verified entries\nSHA256 {digest}')


if __name__ == '__main__':
    main()
