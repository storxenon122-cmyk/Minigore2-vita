#!/usr/bin/env python3
"""Find + fetch the psp2core dump.

This Vita's ftpd ignores the LIST *argument* (always lists cwd), so navigate
with CWD and then LIST with no argument to see the real directory contents.
"""
import ftplib
import os
import re

HOST = "192.168.1.189"
PORT = 1337
OUT = "/mnt/c/Users/fjisjigi/Downloads"

f = ftplib.FTP()
f.connect(HOST, PORT, timeout=30)
f.login()
f.cwd("/ux0:/")
print("start pwd:", f.pwd())

# --- navigate into ux0:data and really look ---
f.cwd("data")
print("after cwd('data'):", f.pwd())
lines = []
f.retrlines("LIST", lines.append)
print("real ux0:data/ contents (%d entries):" % len(lines))
dumps = []
for l in lines:
    print("   " + l)
    name = l.split()[-1]
    if re.match(r"psp2core-", name):
        dumps.append(name)
print("\npsp2core dumps: %s" % (dumps or "NONE"))

# --- fetch each dump + the game log ---
f.cwd("/ux0:/")
for name in dumps:
    local = os.path.join(OUT, name)
    with open(local, "wb") as fh:
        f.retrbinary("RETR data/" + name, fh.write)
    print("fetched %s (%d bytes)" % (name, os.path.getsize(local)))

local = os.path.join(OUT, "log_vita_new.txt")
with open(local, "wb") as fh:
    f.retrbinary("RETR data/minigore2/log.txt", fh.write)
print("log -> log_vita_new.txt (%d bytes)" % os.path.getsize(local))
f.quit()