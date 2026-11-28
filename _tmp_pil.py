import subprocess, sys
r = subprocess.run([sys.executable, "-m", "pip", "install", "pillow", "--quiet"],
                   capture_output=True, text=True)
print("pip rc:", r.returncode)
if r.stderr:
    print(r.stderr[-500:])
import PIL
from PIL import features
print("PIL", PIL.__version__, "| webp:", features.check("webp"))