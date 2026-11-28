#!/usr/bin/env python3
"""verify_memset.py - prove what the deployed binaries actually contain.

A. engine .so: which relocation type/GOT slot does __aeabi_memset4 use?
B. deployed eboot: does ndk_dynlib's __aeabi_memset4 entry point at our wrapper?
"""
import re, struct, subprocess, sys

ENGINE = "data/libminigore2.so"
EBOOT = "build/eboot.bin"

def sections(path):
    f = open(path, "rb").read()
    e_shoff, = struct.unpack_from("<I", f, 0x20)
    e_shentsize, e_shnum, e_shstrndx = struct.unpack_from("<HHH", f, 0x2e)
    secs = []
    for i in range(e_shnum):
        off = e_shoff + i * e_shentsize
        name, typ, flags, addr, offset, size, link, info, align, entsize = \
            struct.unpack_from("<IIIIIIIIII", f, off)
        secs.append(dict(nameoff=name, type=typ, addr=addr, off=offset,
                         size=size, link=link, entsize=entsize))
    shstr = secs[e_shstrndx]
    def nm(no):
        end = f.index(b"\0", shstr["off"] + no)
        return f[shstr["off"] + no:end].decode()
    for s in secs:
        s["name"] = nm(s["nameoff"])
    return f, secs

print("=" * 70)
print("A. ENGINE: __aeabi_memset4 import + relocation")
print("=" * 70)
f, secs = sections(ENGINE)
dynsym = next((s for s in secs if s["name"] == ".dynsym"), None)
dynstr = next((s for s in secs if s["name"] == ".dynstr"), None)
def sym_name(sym):
    no = sym & 0xFFFFFFFF
    end = f.index(b"\0", dynstr["off"] + no)
    return f[dynstr["off"] + no:end].decode("utf-8", "replace")
n_syms = dynsym["size"] // 16
syms = []
for i in range(n_syms):
    off = dynsym["off"] + i * 16
    st_name, st_value, st_size, st_info, st_other, st_shndx = struct.unpack_from("<IIIBBH", f, off)
    syms.append((st_name, st_value, st_size, st_info, st_other, st_shndx))

REL_TYPES = {2: "R_ARM_ABS32", 23: "R_ARM_GLOB_DAT", 21: "R_ARM_JUMP_SLOT",
             160: "R_ARM_IRELATIVE", 1: "R_ARM_COPY"}
for sname in (".rel.plt", ".rel.dyn"):
    s = next((x for x in secs if x["name"] == sname), None)
    if not s:
        continue
    n = s["size"] // 8
    for i in range(n):
        off = s["off"] + i * 8
        r_offset, r_info = struct.unpack_from("<II", f, off)
        sym_i = r_info >> 8
        rtype = r_info & 0xFF
        if sym_i < len(syms):
            nm_ = sym_name(syms[sym_i][0])
            if "memset" in nm_ or "memclr" in nm_:
                print("  %-8s [%3d] slot=0x%08X type=%-16s sym=%s" %
                      (sname, i, r_offset, REL_TYPES.get(rtype, rtype), nm_))

print("\n  undefined dynsym entries matching memset/memclr:")
for i, (st_name, v, sz, info, o, shndx) in enumerate(syms):
    if shndx == 0:
        nm_ = sym_name(st_name)
        if "memset" in nm_ or "memclr" in nm_:
            print("   [%d] %s" % (i, nm_))

print()
print("=" * 70)
print("B. DEPLOYED EBOOT: does the table point at our wrapper?")
print("=" * 70)
out = subprocess.run(["/home/fjisjigi/vitasdk/bin/arm-vita-eabi-nm",
                      "-C", "build/eboot.bin"], capture_output=True, text=True)
nm_out = out.stdout + out.stderr
wrapper = None
for line in nm_out.splitlines():
    m = re.match(r"^([0-9a-fA-F]+)\s+[TtWw]\s+(__aeabi_memset4)$", line.strip())
    if m:
        wrapper = int(m.group(1), 16)
        print("  eboot symbol %s @ 0x%08X" % (m.group(2), wrapper))
if wrapper is None:
    print("  __aeabi_memset4 NOT in eboot symbols -> our wrapper was NOT linked!")
    for line in nm_out.splitlines():
        if "aeabi" in line:
            print("   ", line)

ef, esecs = sections(EBOOT)
# locate the string
def find_str(hay, needle):
    i = hay.find(needle)
    while i >= 0:
        if hay[i + len(needle):i + len(needle) + 1] == b"\0":
            return i
        i = hay.find(needle, i + 1)
    return -1

soff = find_str(ef, b"__aeabi_memset4\x00")
if soff < 0:
    print("  string __aeabi_memset4 not found in eboot")
    sys.exit(0)
print("  string '__aeabi_memset4' at eboot file offset 0x%X" % soff)
# find the section containing it -> its vaddr
saddr = None
for s in esecs:
    if s["off"] <= soff < s["off"] + s["size"] and s["addr"]:
        saddr = s["addr"] + (soff - s["off"])
        print("  -> vaddr 0x%08X (section %s)" % (saddr, s["name"]))
# scan writable sections for a word == saddr (the table entry's name pointer)
if saddr:
    target = struct.pack("<I", saddr)
    found = False
    for s in esecs:
        if s["addr"] and s["type"] != 8:
            data = ef[s["off"]:s["off"] + s["size"]]
            i = data.find(target)
            while i >= 0:
                if i % 8 == 4 or True:
                    words = struct.unpack_from("<2I", data, i & ~3 if (i & 3) == 0 else i)
                    # table layout: {const char *symbol; uintptr_t func}
                    if (i & 3) == 0:
                        nameptr, func = struct.unpack_from("<2I", data, i)
                        if nameptr == saddr:
                            print("  table entry: name=0x%08X func=0x%08X" % (nameptr, func))
                            found = True
                i = data.find(target, i + 1)
    if not found:
        print("  no table entry referencing that string pointer (static table not found)")