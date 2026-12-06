#!/usr/bin/env python3
"""Offline regression tests for deployfr selection, quoting, and failure handling."""
import json
import os
from pathlib import Path
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parent
SCRIPT = ROOT / 'deployfr.sh'


def main():
    with tempfile.TemporaryDirectory(prefix='deploy-offline-', dir=ROOT / 'artifacts') as temp:
        base = Path(temp)
        fakebin = base / 'bin'
        fakebin.mkdir()
        calls = base / 'calls.jsonl'
        state = base / 'state'
        wrapper = fakebin / 'python3'
        wrapper.write_text('''#!/usr/bin/env bash
if [[ "$1" != "-u" || "$2" != *"ftp_upload.py" ]]; then
  exec /usr/bin/python3 "$@"
fi
shift 2
printf '%s\\n' "$(/usr/bin/python3 -c 'import json,sys; print(json.dumps(sys.argv[1:]))' "$@")" >> "$MOCK_CALLS"
case "${MOCK_FAILURE:-}" in
  connection) [[ " $* " != *" --ping "* ]] || exit 1 ;;
  mkdir) [[ " $* " != *" --mkdir "* ]] || exit 1 ;;
  verify) [[ " $* " != *" --verify-tree "* && " $* " != *" --check "* ]] || exit 1 ;;
esac
exit 0
''')
        wrapper.chmod(0o755)
        build = base / 'build'
        (build / 'backup').mkdir(parents=True)
        active = build / 'minigore2.vpk'
        active.write_bytes(b'active-current-vpk')
        stale = build / 'backup' / 'minigore2.vpk'
        stale.write_bytes(b'stale-backup-vpk')
        os.utime(stale, (active.stat().st_mtime + 60, active.stat().st_mtime + 60))
        local = base / 'data'
        assets = local / 'assets' / 'folder with spaces'
        assets.mkdir(parents=True)
        (assets / 'file.bin').write_bytes(b'asset')
        (local / 'libminigore2.so').write_bytes(b'engine')

        def invoke(failure='', arguments=(), data_path=local):
            calls.write_text('')
            env = os.environ.copy()
            env.update({
                'PATH': str(fakebin) + os.pathsep + env['PATH'],
                'MOCK_CALLS': str(calls),
                'MOCK_FAILURE': failure,
                'BUILD_DIR': str(build),
                'LOCAL_DATA': str(data_path),
                'VITA_HOST': 'offline.invalid',
            })
            return subprocess.run(['bash', str(SCRIPT), *arguments], cwd=base, env=env,
                                  text=True, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)

        result = invoke()
        assert result.returncode == 0, result.stdout
        records = [json.loads(line) for line in calls.read_text().splitlines()]
        all_args = [arg for record in records for arg in record]
        assert any('ux0:ajans/minigore2.vpk' in record for record in records)
        assert not any(str(stale) in record for record in records)
        assert not any('ux0:data/data/' in arg for arg in all_args)
        assert any(str(active) in record for record in records), records
        assert any('folder with spaces' in arg for arg in all_args), all_args
        forced = invoke(arguments=('--force',))
        assert forced.returncode == 0, forced.stdout
        assert any('--force' in record for record in map(json.loads, calls.read_text().splitlines()))
        vpk_only = invoke(arguments=('--vpk-only', '--vpk', str(active)), data_path=base / 'missing-data')
        assert vpk_only.returncode == 0, vpk_only.stdout
        vpk_records = [json.loads(line) for line in calls.read_text().splitlines()]
        assert any(str(active) in record for record in vpk_records)
        assert not any('--mirror' in record for record in vpk_records)
        for failure in ('connection', 'mkdir', 'verify'):
            failed = invoke(failure)
            assert failed.returncode != 0, (failure, failed.stdout)
        print('PASS: offline deploy selects active/explicit VPK (not nested backup), quotes spaced paths, avoids data/data, supports VPK-only/force-data, and propagates connection/mkdir/size-verification failures')


if __name__ == '__main__':
    main()
