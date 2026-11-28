#!/usr/bin/env python3
"""parse_dump.py - decode a PS Vita .psp2dmp and map registers to symbols.

THREAD_REG_INFO register blob layout (as observed): words from offset 0x10
are r0..r12/sp/lr/pc/... — we annotate every word that lands in the engine
image (0x91800000 base) or the eboot (0x81000000 base).
"""
import gzip, re, struct, subprocess, sys

ENGINE_BASE = 0x91800000
NM = "/home/fjisjigi/vitasdk/bin/arm-vita-eabi-nm"
SO = "data/libminigore2.so"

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
    best = None
    for a, n in syms:
        if a <= addr:
            best = (a, n)
        else:
            break
    if best:
        return "%s +0x%X" % (best[1], addr - best[0])
    return None

def main(path="latest.psp2dmp"):
    raw = gzip.open(path, "rb").read()
    print("gzip -> %d bytes" % len(raw))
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
    print("notes:", {k: [len(b) for b in v] for k, v in blobs.items()})

    syms = load_symbols()
    print("symbols: %d\n" % len(syms))

    if "THREAD_REG_INFO" in blobs:
        for dtype in blobs["THREAD_REG_INFO"]:
            n = len(dtype) // 4
            words = struct.unpack_from("<%dI" % n, dtype, 0)
            print("=== THREAD_REG_INFO (%d words) ===" % n)
            for j in range(0, n, 4):
                chunk = words[j:j + 4]
                if len(chunk) < 4:
                    continue
                ann = []
                for w in chunk:
                    note = ""
                    if ENGINE_BASE <= w < ENGINE_BASE + 0x1800000:
                        off = w - ENGINE_BASE
                        s = lookup(syms, off)
                        note = " <- engine+0x%X %s" % (off, s or "(?)")
                    elif 0x81000000 <= w < 0x82000000:
                        note = " <- eboot+0x%X" % (w - 0x81000000)
                    ann.append("0x%08X%s" % (w, note))
                print("  %04x: %s" % (j * 4, "  ".join(ann)))
            print()
    if "TTY_INFO2" in blobs:
        for dtype in blobs["TTY_INFO2"]:
            t = dtype.decode("utf-8", "replace")
            tl = [l for l in t.splitlines() if l.strip()]
            print("=== TTY_INFO2 (last 20) ===")
            for l in tl[-20:]:
                print("  " + l)
    elif "TTY_INFO" in blobs:
        for dtype in blobs["TTY_INFO"]:
            t = dtype.decode("utf-8", "replace")
            tl = [l for l in t.splitlines() if l.strip()]
            print("=== TTY_INFO (last 20) ===")
            for l in tl[-20:]:
                print("  " + l)

if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else "latest.psp2dmp")