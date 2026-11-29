#!/usr/bin/env python3
"""Structural analysis of the three crasher logs: runs, rejects, error markers, endings."""
import glob
import os
import re

for log in sorted(glob.glob("/mnt/c/Users/fjisjigi/Downloads/vitacrashes/*/log.txt")):
    lines = open(log, encoding="utf-8", errors="replace").read().splitlines()
    vita = os.path.basename(os.path.dirname(log)).replace("_Crash.Log.+.Core", "")
    print("=== %s (%d lines) ===" % (vita, len(lines)))
    boots = [i for i, l in enumerate(lines) if "BOOT] Minigore" in l]
    segs = []
    for k, start in enumerate(boots):
        end = boots[k + 1] if k + 1 < len(boots) else len(lines)
        segs.append((start, end))
    for k, (s, e) in enumerate(segs):
        seg = lines[s:e]
        rej = [l for l in seg if "rejected" in l]
        fdl = [l for l in seg if "openFileDescriptor" in l]
        pcm = [l for l in seg if "PCM player" in l and "destroyed" not in l]
        destr = [l for l in seg if "destroyed" in l]
        fatal = [l for l in seg if "FATAL" in l or "MISSING SYMBOL" in l or "shader compile" in l.lower() or "shader link" in l.lower()]
        frames = [l for l in seg if "[FRAME]" in l]
        errs = {}
        for l in seg:
            m = re.search(r"\[([A-Z ]+)\]", l)
            if m:
                errs[m.group(1)] = errs.get(m.group(1), 0) + 1
        print("  run %d (%d lines): players=%d destroyed=%d rejects=%d frames=%d" %
              (k + 1, len(seg), len(pcm), len(destr), len(rej), len(frames)))
        for r in rej[:4]:
            print("     reject: " + r.split("] ", 1)[1][:110])
        if fatal:
            print("     FATAL-ish lines: %d" % len(fatal))
            for f in fatal[:3]:
                print("       " + f[:130])
        print("     last line: " + seg[-1][:130])
    print()