#!/usr/bin/env python3
"""Map .so runtime addresses back to symbol names (for [INIT] log lines)."""
import os
import subprocess
import sys

os.environ["PATH"] = "/home/fjisjigi/vitasdk/bin:" + os.environ.get("PATH", "")
SO = "data/libminigore2.so"
BASE = 0x91800000

# collect defined symbols (name -> vaddr)
syms = []
out = subprocess.run(["arm-vita-eabi-readelf", "-sW", SO],
                     capture_output=True, text=True).stdout
for line in out.splitlines():
    p = line.split()
    if len(p) >= 8 and p[6] != "UND":
        try:
            v = int(p[1], 16)
        except ValueError:
            continue
        if v:
            syms.append((v, p[7].split("@")[0], p[3] if len(p) > 3 else "FUNC"))

syms.sort()
print("%d defined symbols loaded" % len(syms))


def lookup(addr):
    if addr >= BASE:
        off = addr - BASE
    else:
        off = addr
    best = None
    for v, name, kind in syms:
        if v <= off:
            best = (v, name, kind)
        else:
            break
    if best is None:
        return "0x%08X: <before first symbol>" % addr
    return "0x%08X -> .so+0x%06X  %s %s + 0x%X" % (
        addr, off, best[2], best[1], off - best[0])


for a in sys.argv[1:]:
    try:
        addr = int(a, 0)
    except ValueError:
        print("bad address: %s" % a)
        continue
    print(lookup(addr))
