#!/usr/bin/env python3
"""verify2.py - (1) engine dynsym entry for __aeabi_memset4: st_shndx?
(2) the BUILT ndk_dynlib table entry in build/minigore2 -> func value."""
import struct, subprocess

def parse(path):
    f = open(path, "rb").read()
    e_shoff, = struct.unpack_from("<I", f, 0x20)
    e_shentsize, e_shnum, e_shstrndx = struct.unpack_from("<HHH", f, 0x2e)
    secs = []
    for i in range(e_shnum):
        off = e_shoff + i * e_shentsize
        name, typ, flags, addr, offset, size, link, info, align, entsize = \
            struct.unpack_from("<IIIIIIIIII", f, off)
        secs.append(dict(nameoff=name, type=typ, addr=addr, off=offset,
                         size=size, link=link, entsize=entsize, info=info))
    shstr = secs[e_shstrndx]
    def nm(no):
        end = f.index(b"\0", shstr["off"] + no)
        return f[shstr["off"] + no:end].decode()
    for s in secs:
        s["name"] = nm(s["nameoff"])
    return f, secs

print("=== (1) engine dynsym entry for __aeabi_memset4 ===")
f, secs = parse("data/libminigore2.so")
dynsym = next(s for s in secs if s["name"] == ".dynsym")
dynstr = next(s for s in secs if s["name"] == ".dynstr")
n = dynsym["size"] // 16
for i in range(n):
    off = dynsym["off"] + i * 16
    st_name, st_value, st_size, st_info, st_other, st_shndx = struct.unpack_from("<IIIBBH", f, off)
    if st_shndx == 0 and st_name:
        end = f.index(b"\0", dynstr["off"] + st_name)
        nm_ = f[dynstr["off"] + st_name:end].decode()
        if nm_ in ("__aeabi_memset4", "memset", "__aeabi_memset", "__aeabi_memset8"):
            print("  UND [%d] %-20s value=0x%X size=%d shndx=%d info=0x%02X" %
                  (i, nm_, st_value, st_size, st_shndx, st_info))

print()
print("=== (2) built ndk_dynlib table in build/minigore2 ===")
ef, esecs = parse("build/minigore2")
def sec_of(esecs, name):
    return next((s for s in esecs if s["name"] == name), None)

# find the string in the eboot
target = b"__aeabi_memset4\x00"
soff = ef.find(target)
print("  string '__aeabi_memset4' at file offset 0x%X" % soff)
saddr = None
for s in esecs:
    if s["addr"] and s["off"] <= soff < s["off"] + s["size"]:
        saddr = s["addr"] + (soff - s["off"])
        print("  -> vaddr 0x%08X in %s" % (saddr, s["name"]))
# scan all sections with addresses for the pointer
if saddr:
    needle = struct.pack("<I", saddr)
    for s in esecs:
        if not s["addr"] or s["type"] == 8:
            continue
        data = ef[s["off"]:s["off"] + s["size"]]
        i = data.find(needle)
        while i >= 0:
            if i % 4 == 0:
                # candidate {name, func} pair: check the PRECEDING word is the str ptr? no:
                # layout: {const char *symbol; uintptr_t func} - the name ptr IS the match
                func_off = i + 4
                if func_off + 4 <= len(data):
                    func, = struct.unpack_from("<I", data, func_off)
                    # sanity: the func should be in an executable range
                    fsec = None
                    for t in esecs:
                        if t["addr"] and t["addr"] <= func < t["addr"] + t["size"]:
                            fsec = t["name"]
                    print("  table entry @ file 0x%X: name=0x%08X func=0x%08X (section %s)" %
                          (s["off"] + i, saddr, func, fsec))
            i = data.find(needle, i + 1)