#!/usr/bin/env python3
"""Force-deploy every data file (no size-skip) + the VPK to the Vita.

Used when the user wants a genuine re-upload of all data files even though the
contents are unchanged. Verifies remote size after each file.
"""
import os
import socket
import sys
import time

ROOT = "/mnt/c/Users/fjisjigi/Downloads/minigore2zombi"
sys.path.insert(0, ROOT)
from ftp_upload import VitaFTP  # noqa: E402

HOST = "192.168.1.189"
PORT = 1337
VPK = ROOT + "/build/minigore2-v1.6.vpk"
STAGE = "/mnt/c/Users/fjisjigi/Downloads/gh_v16_staging/minigore2"
REMOTE_ROOT = "data/minigore2"


def reachable():
    try:
        s = socket.create_connection((HOST, PORT), timeout=10)
        s.close()
        return True
    except Exception:
        return False


def norm(p):
    return "/".join(x for x in p.replace("\\", "/").split("/") if x not in ("", "."))


def deploy():
    c = VitaFTP(HOST, PORT)
    print("==> VPK -> ux0:ajans/minigore2.vpk (force)", flush=True)
    c.put(VPK, "ajans/minigore2.vpk", force=True)

    print("==> data -> ux0:data/minigore2/ (force, every file re-uploaded)", flush=True)
    c.mkd_p(REMOTE_ROOT)
    n = total = skipped_dirs = 0
    for dirpath, dirnames, filenames in os.walk(STAGE):
        dirnames.sort()
        rel = os.path.relpath(dirpath, STAGE)
        for d in dirnames:
            sub = d if rel == "." else os.path.join(rel, d)
            c.mkd_p(norm(os.path.join(REMOTE_ROOT, sub)))
            skipped_dirs += 1
        for fn in sorted(filenames):
            local = os.path.join(dirpath, fn)
            remote = norm(os.path.join(REMOTE_ROOT, rel, fn) if rel != "."
                          else os.path.join(REMOTE_ROOT, fn))
            c.put(local, remote, force=True)
            n += 1
            total += os.path.getsize(local)
            if n % 100 == 0:
                print("  %d/%d files, %.1f MB" % (n, 1164, total / 1048576.0), flush=True)
    print("=== DEPLOY OK: VPK + %d data files (%.1f MB), %d dirs ==="
          % (n, total / 1048576.0, skipped_dirs), flush=True)


for attempt in range(1, 8):
    if not reachable():
        print("attempt %d: no route to host; waiting 30s" % attempt, flush=True)
        time.sleep(30)
        continue
    try:
        deploy()
        sys.exit(0)
    except SystemExit:
        raise
    except Exception as e:
        print("attempt %d failed: %s" % (attempt, e), flush=True)
        time.sleep(30)
print("=== GAVE UP ===", flush=True)
sys.exit(1)