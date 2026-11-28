from pathlib import Path
import shutil
p=Path('diagnostics/v11-test');p.mkdir(exist_ok=True)
for n in ['minigore2','minigore2.velf','minigore2.self','minigore2.vpk','preflight.json']:shutil.copy2(Path('build')/n,p/n)
