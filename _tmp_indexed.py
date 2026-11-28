#!/usr/bin/env python3
"""_tmp_indexed.py - convert RGBA PNGs to 8-bit INDEXED (colortype 3) PNGs.
The PS Vita package installer requires indexed palette PNGs for sce_sys art.
"""
import struct, sys, zlib, os
from collections import Counter

def read_png(path):
    data = open(path, "rb").read()
    assert data[:8] == b"\x89PNG\r\n\x1a\n", "not a png"
    pos, idat = 8, bytearray()
    w = h = depth = ctype = None
    while pos + 8 <= len(data):
        ln, = struct.unpack(">I", data[pos:pos + 4])
        typ = data[pos + 4:pos + 8]
        chunk = data[pos + 8:pos + 8 + ln]
        if typ == b"IHDR":
            w, h, depth, ctype, _, _, inter = struct.unpack(">IIBBBBB", chunk)
            assert inter == 0, "interlaced not supported"
        elif typ == b"IDAT":
            idat += chunk
        elif typ == b"IEND":
            break
        pos += 12 + ln
    assert depth == 8 and ctype in (2, 6), "need 8-bit RGB/RGBA source"
    raw = zlib.decompress(bytes(idat))
    ch = 3 if ctype == 2 else 4
    stride = w * ch
    rows = []
    prev = bytearray(stride)
    p = 0
    for _ in range(h):
        f = raw[p]; p += 1
        line = bytearray(raw[p:p + stride]); p += stride
        if f == 1:
            for i in range(ch, stride):
                line[i] = (line[i] + line[i - ch]) & 255
        elif f == 2:
            for i in range(stride):
                line[i] = (line[i] + prev[i]) & 255
        elif f == 3:
            for i in range(stride):
                a = line[i - ch] if i >= ch else 0
                line[i] = (line[i] + ((a + prev[i]) >> 1)) & 255
        elif f == 4:
            for i in range(stride):
                a = line[i - ch] if i >= ch else 0
                b = prev[i]
                c = prev[i - ch] if i >= ch else 0
                pp = a + b - c
                pa, pb, pc = abs(pp - a), abs(pp - b), abs(pp - c)
                pr = a if (pa <= pb and pa <= pc) else (b if pb <= pc else c)
                line[i] = (line[i] + pr) & 255
        rows.append(bytes(line))
        prev = line
    return w, h, ch, rows

def median_cut(colors, limit):
    boxes = [list(colors.keys())]
    while len(boxes) < limit:
        bi, best = -1, -1
        for i, bx in enumerate(boxes):
            if len(bx) < 2:
                continue
            rs = [c[0] for c in bx]; gs = [c[1] for c in bx]; bs = [c[2] for c in bx]
            rng = (max(rs) - min(rs)) + (max(gs) - min(gs)) + (max(bs) - min(bs))
            if rng > best:
                best, bi = rng, i
        if bi < 0:
            break
        bx = boxes[bi]
        rs = [c[0] for c in bx]; gs = [c[1] for c in bx]; bs = [c[2] for c in bx]
        ch = 0 if (max(rs) - min(rs)) >= max(max(gs) - min(gs), max(bs) - min(bs)) else \
             (1 if (max(gs) - min(gs)) >= (max(bs) - min(bs)) else 2)
        bx.sort(key=lambda c: c[ch])
        mid = len(bx) // 2
        boxes[bi] = bx[:mid]
        boxes.append(bx[mid:])
        boxes = [b for b in boxes if b]
    pal = []
    for bx in boxes:
        n = len(bx)
        pal.append((sum(c[0] for c in bx) // n, sum(c[1] for c in bx) // n, sum(c[2] for c in bx) // n))
    return pal

def chunk(typ, data):
    return struct.pack(">I", len(data)) + typ + data + \
           struct.pack(">I", zlib.crc32(typ + data) & 0xFFFFFFFF)

def convert(src, dst):
    w, h, ch, rows = read_png(src)
    print("  read: %dx%d ch=%d" % (w, h, ch))
    step = max(1, (w * h) // 120000)
    cnt = Counter()
    alpha_of = {}
    for y in range(0, h, step):
        row = rows[y]
        for x in range(w):
            px = row[x * ch:x * ch + ch]
            key = bytes(px[:3])
            cnt[key] += 1
            if ch == 4:
                a = px[3]
                alpha_of[key] = min(alpha_of.get(key, 255), a)
    print("  sampled: %d unique colors" % len(cnt))
    pal = median_cut(cnt, 255)
    lut = {}
    for i, c in enumerate(pal):
        lut[c] = i
    alpha_map = {}
    for i, (r, g, b) in enumerate(pal):
        a = alpha_of.get(bytes((r, g, b)), 255)
        if a < 255:
            alpha_map[i] = a
    print("  palette: %d colors, %d transparent" % (len(pal), len(alpha_map)))
    # pixel pass with lazy nearest-colour cache
    raw = bytearray()
    for y in range(h):
        row = rows[y]
        raw.append(0)                       # filter type 0
        for x in range(w):
            px = bytes(row[x * ch:x * ch + 3])
            i = lut.get(px)
            if i is None:
                r0, g0, b0 = px
                bi, bd = 0, 1 << 30
                for j, (r, g, b) in enumerate(pal):
                    d = (r - r0) ** 2 + (g - g0) ** 2 + (b - b0) ** 2
                    if d < bd:
                        bd, bi = d, j
                lut[px] = bi
                i = bi
            raw.append(i)
    ihdr = struct.pack(">IIBBBBB", w, h, 8, 3, 0, 0, 0)
    plte = bytearray()
    for (r, g, b) in pal:
        plte += bytes((r, g, b))
    out = bytearray(b"\x89PNG\r\n\x1a\n")
    out += chunk(b"IHDR", ihdr)
    out += chunk(b"PLTE", bytes(plte))
    if alpha_map:
        trns = bytearray()
        for i in range(len(pal)):
            trns.append(alpha_map.get(i, 255))
        out += chunk(b"tRNS", bytes(trns))
    out += chunk(b"IDAT", zlib.compress(bytes(raw), 9))
    out += chunk(b"IEND", b"")
    open(dst, "wb").write(bytes(out))
    print("  wrote %s (%d bytes, colortype 3)" % (dst, os.path.getsize(dst)))

targets = [
    ("sce_sys/livearea/contents/bg0.png", "sce_sys/livearea/contents/bg0.png"),
    ("sce_sys/livearea/contents/bg1.png", "sce_sys/livearea/contents/bg1.png"),
    ("sce_sys/livearea/contents/startup.png", "sce_sys/livearea/contents/startup.png"),
]
for src, dst in targets:
    tmp = dst + ".rgba.png"
    os.replace(src, tmp)
    convert(tmp, dst)
    os.remove(tmp)
print("done")