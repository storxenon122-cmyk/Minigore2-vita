from pathlib import Path
p=Path('package_sources.py');s=p.read_text().replace("'test_shim_regressions.py', 'test_audio.py', 'test_input.py', 'package_sources.py',", "'test_shim_regressions.py', 'test_audio.py', 'test_input.py', 'test_io_regressions.py',\n    'test_pipes.py', 'test_sync.py', 'package_sources.py',")
s=s.replace("'diagnostics/v5-build.log'", "'diagnostics/v6-build.log'").replace('artifacts/minigore2-v5-boot-sources.zip','artifacts/minigore2-v6-audited-sources.zip');p.write_text(s)
