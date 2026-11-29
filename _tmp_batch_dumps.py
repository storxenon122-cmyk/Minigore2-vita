#!/usr/bin/env python3
"""Batch-analyze (possibly truncated) psp2core dumps without trusting the ELF layout.

Truncated dumps (VitaShell *.psp2dmp.tmp) have program headers pointing past EOF,
so the note-walk fails. Instead: scan every 4-byte word for engine/eboot addresses
(those are the stack frames holding return addresses) and regex out the TTY log.
"""
import glob
import gzip
import os
import re
import struct
import subprocess

ENGINE_BASE = 0x91800000
ENGINE_END = 0x91800000 + 0x1800000
NM = "/home/fjisjigi/vitasdk/bin/arm-vita-eabi-nm"
SO = "/mnt/c/Users/fjisjigi/Downloads/minigore2zombi/data/libminigore2.so"


def load_symbols():
    out = subprocess.run([NM, "-D", "--defined-only", SO],
                         capture_output=True, text=True).stdout
    syms = []
    for line in out.splitlines():
        parts = line.split()
        if len(parts) >= 2 and re.fullmatch(r"[0-9a-fA-F]+", parts[0]):
            syms.append((int(parts[0], 16), parts[-1]))
    syms.sort()
    return syms


SYMS = load_symbols()
print("engine symbols: %d\n" % len(SYMS))


def describe(addr):
    if ENGINE_BASE <= addr < ENGINE_END:
        off = addr - ENGINE_BASE
        best = None
        for a, n in SYMS:
            if a <= off:
                best = (a, n)
            else:
                break
        if best:
            return "engine+0x%X %s +0x%X" % (off, best[1], off - best[0])
        return "engine+0x%X" % off
    if 0x81000000 <= addr < 0x82000000:
        return "eboot+0x%X" % (addr - 0x81000000)
    return None


TS = re.compile(rb"\d\d:\d\d:\d\d \[[A-Z]")


def analyze(path):
    vita = os.path.basename(os.path.dirname(path)).replace("_Crash.Log.+.Core", "")
    name = os.path.basename(path)
    m = re.search(r"psp2core-(\d+)-0x([0-9a-f]+)-", name)
    dump_id, fault = m.group(1), int(m.group(2), 16)
    print("=== %s  %s ===" % (vita, name))
    print("   id=%s fault=0x%08X" % (dump_id, fault))

    raw = gzip.open(path, "rb").read()
    print("   decompressed: %d bytes" % len(raw))

    # word scan for mapped addresses
    counts = {}
    for off in range(0, len(raw) - 3, 4):
        w, = struct.unpack_from("<I", raw, off)
        d = describe(w)
        if d and d.startswith("engine"):
            counts[d] = counts.get(d, 0) + 1
    top = sorted(counts.items(), key=lambda kv: -kv[1])[:10]
    print("   top engine symbols in the dump:")
    for d, c in top:
        print("     %-55s x%d" % (d, c))

    # TTY lines
    text = raw.decode("utf-8", "replace")
    lines = [l.strip() for l in text.splitlines() if TS.match(l.strip().encode("utf-8", "replace")[:8])]
    core = [l for l in text.splitlines() if "coredump" in l or "start ID=" in l]
    print("   TTY tail:")
    for l in lines[-5:]:
        print("     " + l[:140])
    for l in core[:1]:
        print("     " + l.strip()[:140])
    print()


for p in sorted(glob.glob("/mnt/c/Users/fjisjigi/Downloads/vitacrashes/*/*.psp2dmp.tmp")):
    try:
        analyze(p)
    except Exception as e:
        print("   FAILED: %s\n" % e)