#!/usr/bin/env python3
"""find_pat.py - locate every 0x10101010 (and other suspects) in the dump with
full context, plus byte-pattern statistics."""
import gzip, struct, sys, collections

PATH = sys.argv[1] if len(sys.argv) > 1 else "latest.psp2dmp"
raw = gzip.open(PATH, "rb").read()

e_phoff, = struct.unpack_from("<I", raw, 28)
e_phentsize, e_phnum = struct.unpack_from("<HH", raw, 42)
notes = []          # (start, end, name)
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
        notes.append((desc_off, desc_off + descsz, name))
        p = desc_off + ((descsz + 3) & ~3)

def which_note(off):
    for s, e, n in notes:
        if s <= off < e:
            return n
    return "(outside notes)"

def hexdump(off, length=96):
    s = max(0, off - 32)
    e = min(len(raw), off + length)
    data = raw[s:e]
    for k in range(0, len(data), 16):
        chunk = data[k:k+16]
        ws = struct.unpack("<%dI" % (len(chunk)//4), chunk[:len(chunk)//4*4])
        asc = "".join(chr(c) if 32 <= c < 127 else "." for c in chunk)
        print("    +0x%04X: %-47s |%s|" % (s + k - s, " ".join("%08X" % w for w in ws), asc))

print("=== all 0x10101010 occurrences ===")
i = 0
n = 0
while True:
    j = raw.find(struct.pack("<I", 0x10101010), i)
    if j < 0:
        break
    n += 1
    print("  #%d @ dump+0x%X  (note: %s)" % (n, j, which_note(j)))
    hexdump(j)
    i = j + 4

print("\n=== other suspects ===")
for pat, label in [(0xFFFFFFFF, "0xFFFFFFFF"), (0x00000010, "0x10"), (0x70707070, "0x70707070")]:
    c = raw.count(struct.pack("<I", pat))
    print("  %-12s occurrences: %d" % (label, c))

# histogram of the most common 4-byte words in the whole dump
cnt = collections.Counter()
for k in range(0, len(raw) - 3, 4):
    cnt[raw[k:k+4]] += 1
print("\n=== top 12 repeated words in dump ===")
for w, c in cnt.most_common(12):
    print("  %s  x%d" % (w.hex(), c))