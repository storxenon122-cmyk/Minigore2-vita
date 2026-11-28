#!/usr/bin/env python3
"""dump_mem.py - mine the .psp2dmp for the actual corrupted heap bytes.

1. decompress + collect every note blob
2. find which blob is a MEMORY IMAGE (contains our heap addresses)
3. print memory around the tracked blocks (0x81722CB0 / 0x81742DA0 / 0x81732CE0)
4. scan the whole dump for runs of 0x10101010 and 0xFFFFFFxx patterns
"""
import gzip, re, struct, sys, collections

PATH = sys.argv[1] if len(sys.argv) > 1 else "latest.psp2dmp"
BLOCKS = [0x81722CB0, 0x81742DA0, 0x81732CE0, 0x81752DD0, 0x81762E20, 0x817D3200]
ENGINE = 0x91800000

raw = gzip.open(PATH, "rb").read()
print("decompressed: %d bytes" % len(raw))

e_phoff, = struct.unpack_from("<I", raw, 28)
e_phentsize, e_phnum = struct.unpack_from("<HH", raw, 42)
blobs = []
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
        blobs.append((name, raw[desc_off: desc_off + descsz]))
        p = desc_off + ((descsz + 3) & ~3)

print("blobs: %d" % len(blobs))
big = [(n, b) for n, b in blobs if len(b) > 100000]
print("big blobs:", [(n, len(b)) for n, b in big])

# which blob looks like a memory image? look for the heap addresses packed in it
for name, b in blobs:
    if len(b) < 4096:
        continue
    hits = 0
    for blk in BLOCKS[:3]:
        if struct.pack("<I", blk) in b:
            hits += 1
    if hits:
        print("blob %-16s len=%-8d contains %d/3 heap block addresses" % (name, len(b), hits))

# global scan for 0x10101010 runs
print("\n=== runs of 0x10101010 (len>=4 words) in the whole dump ===")
target = struct.pack("<I", 0x10101010)
i = 0
runs = []
while True:
    j = raw.find(target, i)
    if j < 0:
        break
    k = j
    while raw[k:k+4] == target:
        k += 4
    if (k - j) // 4 >= 4:
        runs.append((j, (k - j) // 4))
    i = k
print("long runs:", [(hex(o), n) for o, n in runs[:20]], "total", len(runs))
short = raw.count(target)
print("total 0x10101010 word occurrences: %d" % short)

# context around the first few occurrences
for off, n in runs[:4]:
    s = max(0, off - 48)
    ctx = raw[s:off + n*4 + 48]
    words = struct.unpack("<%dI" % (len(ctx)//4), ctx[:len(ctx)//4*4])
    print("\ncontext @ dump+0x%X (run of %d words):" % (off, n))
    for k in range(0, len(words), 4):
        print("  +0x%03X: %s" % (s + k*4 - s, "  ".join("0x%08X" % w for w in words[k:k+4])))