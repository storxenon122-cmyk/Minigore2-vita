#!/usr/bin/env python3
"""memseg.py - parse PT_LOAD memory images from the .psp2dmp and inspect the
exact heap blocks + engine .bss objects involved in the rehash crash."""
import gzip, struct, sys

PATH = sys.argv[1] if len(sys.argv) > 1 else "latest.psp2dmp"
raw = gzip.open(PATH, "rb").read()

e_phoff, = struct.unpack_from("<I", raw, 28)
e_phentsize, e_phnum = struct.unpack_from("<HH", raw, 42)
segs = []
for i in range(e_phnum):
    off = e_phoff + i * e_phentsize
    p_type, p_offset, p_vaddr, p_paddr, p_filesz, p_memsz = struct.unpack_from("<IIIIII", raw, off)
    if p_type == 1:  # PT_LOAD
        segs.append((p_vaddr, p_filesz, p_offset, p_memsz))
print("PT_LOAD segments:")
for v, fs, fo, ms in segs:
    print("  vaddr=0x%08X filesz=0x%X memsz=0x%X fileoff=0x%X" % (v, fs, ms, fo))

def read(addr, length):
    for v, fs, fo, ms in segs:
        if v <= addr < v + fs:
            start = fo + (addr - v)
            return raw[start:start + length]
    return None

def dump(addr, length, label):
    data = read(addr, length)
    if data is None:
        print("  [%s] 0x%08X: NOT IN DUMP" % (label, addr))
        return
    print("  [%s] @ 0x%08X:" % (label, addr))
    for k in range(0, min(len(data), length), 16):
        chunk = data[k:k+16]
        if len(chunk) < 16:
            chunk = chunk + b"\0" * (16 - len(chunk))
        ws = struct.unpack("<4I", chunk)
        asc = "".join(chr(c) if 32 <= c < 127 else "." for c in chunk)
        print("    +0x%03X: %08X %08X %08X %08X  |%s|" % (k, ws[0], ws[1], ws[2], ws[3], asc))

# the blocks from the log, in allocation order
print("\n=== block A: memalign(0x10) @ 0x81722CB0 (+256 bytes = the 'overrun' region) ===")
dump(0x81722CB0, 288, "A 0x10 block")
print("\n=== block B: memalign(0xA0) @ 0x81732CE0 (entry pool, guard-tracked) ===")
dump(0x81732CE0, 192, "B 0xA0 pool")
print("\n=== block C: memalign(0x10) @ 0x81742DA0 ===")
dump(0x81742DA0, 288, "C 0x10 block")
print("\n=== last block: memalign(0x80) @ 0x817D3200 (32-bucket array of the crashing rehash) ===")
dump(0x817D3200, 160, "last 0x80")
print("\n=== ReflectTypeDB object (r10 = 0x91AEB514, .bss) — 96 bytes around ===")
dump(0x91AEB514 - 32, 160, "DB")

print("\n=== find where 0x10101010 lives in mapped memory ===")
for v, fs, fo, ms in segs:
    seg = raw[fo:fo+fs]
    i = 0
    while True:
        j = seg.find(struct.pack("<I", 0x10101010), i)
        if j < 0:
            break
        va = v + j
        if not (0x91800000 <= va < 0x91B00000 or 0x81700000 <= va < 0x81800000):
            i = j + 4
            continue
        print("  0x10101010 at vaddr 0x%08X (segment base 0x%08X + 0x%X)" % (va, v, j))
        i = j + 4