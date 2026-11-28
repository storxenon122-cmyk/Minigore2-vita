#!/usr/bin/env python3
"""analyze_run.py - one-shot triage for a Minigore 2 Vita run.

  1. fetches ux0:data/minigore2/log.txt
  2. finds + downloads the newest psp2core-*.psp2dmp from the Vita
  3. greps the log for the markers that decide pass/fail
  4. parses THREAD_REG_INFO from the dump and annotates every register
     that lands in the engine (0x91800000 base) or our eboot
  5. prints a verdict

Usage:  python3 analyze_run.py [--no-dump]
"""
import argparse, ftplib, gzip, os, re, struct, subprocess, sys

HOST, PORT = "192.168.1.189", 1337
LOG_REMOTE = "ux0:data/minigore2/log.txt"
ENGINE_BASE = 0x91800000
ENGINE_LINK_BASE = 0x81000000   # so_util link base -> runtime = link + 0x10800000
DUMP_DIRS = ["ux0:", "ux0:/data", "ux0:/download", "ux0:/ajans", "ux0:/ VitaShell"]
SO = "data/libminigore2.so"
NM = "/home/fjisjigi/vitasdk/bin/arm-vita-eabi-nm"

def ftp_connect():
    ftp = ftplib.FTP()
    ftp.connect(HOST, PORT, timeout=30)
    ftp.login("anonymous", "")
    ftp.sendcmd("TYPE I")
    return ftp

def fetch_log(out="log.txt"):
    ftp = ftp_connect(); ftp.cwd("ux0:")
    chunks = []
    ftp.retrbinary("RETR " + LOG_REMOTE[len("ux0:"):], chunks.append)
    ftp.quit()
    data = b"".join(chunks)
    open(out, "wb").write(data)
    return data

def find_newest_dump():
    # NOTE: this Vita's FTP server rejects NLST with 502 - use cwd + LIST.
    # Dumps live in ux0:data/.
    ftp = ftp_connect()
    best = None            # (sortkey, dir, name)
    for d in ["ux0:data", "ux0:"]:
        try:
            ftp.cwd(d)
        except Exception:
            continue
        try:
            lines = []
            ftp.retrlines("LIST", lines.append)
        except Exception:
            continue
        for l in lines:
            parts = l.split()
            if not parts or not parts[-1].lower().endswith(".psp2dmp"):
                continue
            m = re.search(r"(\d{9,})", parts[-1])
            key = int(m.group(1)) if m else 0
            if best is None or key > best[0]:
                best = (key, d, parts[-1])
    if not best:
        ftp.quit(); return None
    key, d, name = best
    chunks = []
    ftp.retrbinary("RETR " + name, chunks.append)
    ftp.quit()
    data = b"".join(chunks)
    open("latest.psp2dmp", "wb").write(data)
    return d, name, key, len(data)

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

def lookup(syms, addr):
    lo, hi = 0, len(syms) - 1, None
    best = None
    for a, n in syms:
        if a <= addr:
            best = (a, n)
        else:
            break
    if best:
        return best[1] + " +0x%X" % (addr - best[0])
    return None

def parse_dump(path):
    raw = gzip.open(path, "rb").read()
    e_phoff, = struct.unpack_from("<I", raw, 28)
    e_phentsize, e_phnum = struct.unpack_from("<HH", raw, 42)
    blobs = {}
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        p_type, p_offset = struct.unpack_from("<II", raw, off)[:2]
        p_filesz, = struct.unpack_from("<I", raw, off + 16)
        if p_type != 4:
            continue
        p, end = p_offset, p_offset + p_filesz
        while p + 12 <= end:
            namesz, descsz, ntype = struct.unpack_from("<III", raw, p)
            name = raw[p + 12: p + 12 + namesz].split(b"\0")[0].decode("utf-8", "replace")
            desc_off = p + 12 + ((namesz + 3) & ~3)
            blobs.setdefault(name, []).append(raw[desc_off: desc_off + descsz])
            p = desc_off + ((descsz + 3) & ~3)
    return raw, blobs

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--no-dump", action="store_true")
    args = ap.parse_args()

    print("=== fetching log.txt ===")
    log = fetch_log().decode("utf-8", "replace")
    lines = log.splitlines()
    print("log: %d lines" % len(lines))

    markers = {
        "HASHTABLE TRACKED":      r"HASHTABLE TRACKED",
        "HASHTABLE GUARD":        r"HASHTABLE GUARD",
        "init_array finished":    r"engine \.init_array finished",
        "ANativeActivity_onCreate": r"calling ANativeActivity_onCreate",
        "first ASSET line":       r"\[ASSET \]",
        "FATAL":                  r"\[FATAL\]",
        "MISSING SYMBOL":         r"\[MISSING SYMBOL\]",
        "DEFERRED OVERRUN":       r"DEFERRED OVERRUN",
        "OVERRUN":                r"OVERRUN: block",
    }
    print("\n=== log markers ===")
    for label, pat in markers.items():
        hits = [(i, l) for i, l in enumerate(lines) if re.search(pat, l)]
        if hits:
            print("  %-28s %d hit(s), first at line %d:" % (label, len(hits), hits[0][0] + 1))
            for i, l in hits[:4]:
                print("      %d: %s" % (i + 1, l))
            if len(hits) > 4:
                print("      ... (%d more)" % (len(hits) - 4))
        else:
            print("  %-28s none" % label)

    # init_array progress
    inits = [l for l in lines if ".init_array[" in l]
    if inits:
        last = inits[-1]
        m = re.search(r"\.init_array\[(\d+)/(\d+)\]", last)
        if m:
            print("\n  init_array progress: %s/%s (last: %s)" % (m.group(1), m.group(2), last.strip()))

    print("\n=== last 25 log lines ===")
    for l in lines[-25:]:
        print("  " + l)

    if args.no_dump:
        return

    print("\n=== finding crash dump ===")
    found = find_newest_dump()
    if not found:
        print("  no .psp2dmp found on device")
        return
    d, name, sz, got = found
    print("  %s/%s (%d bytes remote, %d fetched)" % (d, name, sz, got))

    raw, blobs = parse_dump("latest.psp2dmp")
    syms = load_symbols()
    print("  symbols loaded: %d" % len(syms))

    if "THREAD_REG_INFO" not in blobs:
        print("  no THREAD_REG_INFO in dump")
    else:
        for dtype in blobs["THREAD_REG_INFO"]:
            words = struct.unpack_from("<%dI" % (len(dtype) // 4), dtype, 0)
            print("\n=== THREAD_REG_INFO (%d words) ===" % len(words))
            for j in range(0, len(words), 4):
                chunk = words[j:j + 4]
                if len(chunk) < 4:
                    continue
                annotated = []
                for w in chunk:
                    note = ""
                    if ENGINE_BASE <= w < ENGINE_BASE + 0x1800000:
                        off = w - ENGINE_BASE
                        s = lookup(syms, off)
                        note = " <- engine+0x%X %s" % (off, s if s else "(?)")
                    elif 0x81000000 <= w < 0x82000000:
                        note = " <- eboot+0x%X" % (w - 0x81000000)
                    annotated.append("0x%08X%s" % (w, note))
                print("  %04x: %s" % (j * 4, "  ".join(annotated)))

    if "TTY_INFO2" in blobs:
        for dtype in blobs["TTY_INFO2"]:
            t = dtype.decode("utf-8", "replace")
            tl = [l for l in t.splitlines() if l.strip()]
            print("\n=== TTY_INFO2 (last 15) ===")
            for l in tl[-15:]:
                print("  " + l)

    past = "engine .init_array finished" in log
    crash_pc = None
    print("\n================ VERDICT ================")
    if past:
        print("  PASS: static init completed - engine reached ANativeActivity_onCreate")
    else:
        # find engine addrs in regs to name the crash site
        print("  CRASH DURING STATIC INIT - engine never finished .init_array")
    print("=========================================")

if __name__ == "__main__":
    main()