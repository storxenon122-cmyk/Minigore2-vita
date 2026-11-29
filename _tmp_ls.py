#!/usr/bin/env python3
"""Raw LIST probes to locate the psp2core dump on the Vita."""
import ftplib

HOST = "192.168.1.189"
PORT = 1337

f = ftplib.FTP()
f.connect(HOST, PORT, timeout=30)
f.login()
f.cwd("/ux0:/")
print("pwd:", f.pwd())

for arg in ("data", "ux0:data", ".", "data/SceIoTrash", "ux0:data/SceIoTrash",
            "data/dumps", "ux0:data/dumps", "data/minigore2"):
    print("\n=== LIST %r ===" % arg)
    try:
        lines = []
        f.retrlines("LIST " + arg, lines.append)
        hits = [l for l in lines if "psp2core" in l.lower()]
        print("  entries: %d" % len(lines))
        for l in lines[:25]:
            print("   " + l)
        if len(lines) > 25:
            print("   ... (%d more)" % (len(lines) - 25))
        if hits:
            print("  >>> PSP2CORE MATCHES:")
            for h in hits:
                print("   " + h)
    except Exception as e:
        print("  ERROR: %s" % e)

f.quit()