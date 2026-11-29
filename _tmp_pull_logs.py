#!/usr/bin/env python3
"""Pull the newest game log + crash dumps from the Vita.

Path form that works on this device's ftpd: RELATIVE to cwd (/ux0:/), i.e.
'data/minigore2/log.txt' and 'data/psp2core-*' (the 'ux0:data/...' prefixed
form falls back to listing cwd on this server).
"""
import ftplib
import os
import re
import sys

HOST = "192.168.1.189"
PORT = 1337
OUT = "/mnt/c/Users/fjisjigi/Downloads"
LOG_REMOTE = "data/minigore2/log.txt"
LOG_LOCAL = os.path.join(OUT, "log_vita_new.txt")


def main():
    ftp = ftplib.FTP()
    ftp.connect(HOST, PORT, timeout=30)
    ftp.login()
    ftp.cwd("/ux0:/")
    print("connected, pwd:", ftp.pwd())

    # --- the game log ---
    try:
        with open(LOG_LOCAL, "wb") as f:
            ftp.retrbinary("RETR " + LOG_REMOTE, f.write)
        print("log  -> %s (%d bytes)" % (LOG_LOCAL, os.path.getsize(LOG_LOCAL)))
    except Exception as e:
        print("log fetch FAILED (%s): %s" % (LOG_REMOTE, e))

    # --- crash dumps: ux0:data/psp2core-* (LIST works, NLST 502s) ---
    lines = []
    ftp.retrlines("LIST data", lines.append)
    dumps = []
    for l in lines:
        parts = l.split()
        if not parts:
            continue
        name = parts[-1]
        m = re.match(r"psp2core-(\d+)$", name)
        if m:
            dumps.append((int(m.group(1)), name))
    dumps.sort()
    print("\ndumps in ux0:data/: %d found" % len(dumps))
    for _, name in dumps:
        print("  " + name)

    for _, name in dumps:
        local = os.path.join(OUT, name)
        try:
            with open(local, "wb") as f:
                ftp.retrbinary("RETR data/" + name, f.write)
            print("  fetched %s (%d bytes)" % (name, os.path.getsize(local)))
        except Exception as e:
            print("  fetch FAILED %s: %s" % (name, e))

    # --- also check a few other common dump locations ---
    for extra in ("data/dumps", "dumps"):
        try:
            l2 = []
            ftp.retrlines("LIST " + extra, l2.append)
            names = [x.split()[-1] for x in l2 if x.strip()]
            if names:
                print("\n%s/ contains: %s" % (extra, ", ".join(names[:10])))
        except Exception:
            pass

    ftp.quit()


if __name__ == "__main__":
    main()