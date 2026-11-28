from pathlib import Path
import shutil
p=Path('PROJECT_STATUS.md');s=p.read_text();s=s.replace('Full clean -Wall -Werror build and pre-flight\nare required before FTP. Hardware validation of gameplay/menu remains pending.', '''Clean -Wall -Werror build completed with zero warnings. Heredoc matching,
braces, Bash syntax and source/artifact fingerprints passed. All existing
shim/audio/IO/pipe/sync/RNG tests passed, plus the expanded input/looper tests.
All four hook functions and unique PLT relocations were verified from the ELF.

Uploaded to ux0:ajans/minigore2.vpk and read back over FTP using LIST.
Size: 2,373,556 bytes. SHA-256:
fa4b7e01296c4e3a7ea7bb6b804d10e51b9fd52d4d0ed31ec5576f08d7dc295d
Matching ELF/VELF/SELF/VPK and preflight hashes: diagnostics/v10-test/.
Hardware validation of gameplay/menu remains pending; install the VPK first.''');p.write_text(s)
p=Path('package_sources.py');s=p.read_text().replace("'diagnostics/v10-build.log',", "'diagnostics/v10-build.log', 'diagnostics/check_v10_hooks.py',");p.write_text(s)
dest=Path('diagnostics/v10-test');dest.mkdir(exist_ok=True)
for name in ['minigore2','minigore2.velf','minigore2.self','minigore2.vpk','preflight.json']:
 shutil.copy2(Path('build')/name,dest/name)
