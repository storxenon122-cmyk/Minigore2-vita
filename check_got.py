#!/usr/bin/env python3
"""check_got.py - read the engine's memset4 PLT veneer + its GOT slot from the
crash dump's memory image, and compare with what link_resolve should have
written (0x810027fc = our __aeabi_memset4 wrapper)."""
import gzip, struct, sys

raw = gzip.open("latest.psp2dmp", "rb").read()
e_phoff, = struct.unpack_from("<I", raw, 28)
e_phentsize, e_phnum = struct.unpack_from("<HH", raw, 42)
segs = []
for i in range(e_phnum):
    off = e_phoff + i * e_phentsize
    p_type, p_offset, p_vaddr = struct.unpack_from("<III", raw, off)[:3]
    p_filesz, = struct.unpack_from("<I", raw, off + 16)
    if p_type == 1:
        segs.append((p_vaddr, p_filesz, p_offset))

def read(addr, n):
    for v, fs, fo in segs:
        if v <= addr < v + fs:
            return raw[fo + (addr - v): fo + (addr - v) + n]
    return None

def disasm_veneer(addr, name):
    data = read(addr, 16)
    if data is None:
        print("  veneer %s @ 0x%08X: NOT IN DUMP" % (name, addr))
        return
    print("  veneer %s @ 0x%08X:" % (name, addr))
    print("    bytes: %s" % data.hex())
    # decode: add ip,pc,#imm ; add ip,ip,#imm ; ldr pc,[ip] (+ optional nop)
    w = struct.unpack_from("<4I", data, 0)
    print("    words: %s" % " ".join("0x%08X" % x for x in w))
    # add ip, pc, #imm  -> 0xE28FC000 | imm12
    ip = (addr + 8) + (w[0] & 0xFFF)
    # add ip, ip, #imm (modified immediate, common #0xE0000 via rotate)
    w1 = w[1]
    imm12 = w1 & 0xFF
    rot = ((w1 >> 8) & 0xF) * 2
    imm = (imm12 >> rot) | (imm12 << (32 - rot)) if rot else imm12
    ip += imm
    print("    -> ip = 0x%08X" % ip)
    got = read(ip, 4)
    if got is None:
        # maybe the target page isn't dumped; try the .rel.plt slot we know
        print("    GOT @ 0x%08X: page not in dump" % ip)
    else:
        val, = struct.unpack_from("<I", got, 0)
        print("    GOT @ 0x%08X contains 0x%08X %s" % (
            ip, val,
            "<-- OUR WRAPPER (good)" if val == 0x810027FC else
            "<-- PLAIN memset (BUG!)" if val == 0x8107ACA0 else ""))

ENGINE = 0x91800000
print("=== engine veneers from the dump's memory image ===")
disasm_veneer(ENGINE + 0x82630, "__aeabi_memset4@plt")
print()
disasm_veneer(ENGINE + 0x822E8, "MemoryManager::allocMemory@plt")
print()
# also check the .rel.plt slot addresses directly if the pages are present
for slot in (0x262DEC, 0x262BF8):
    a = ENGINE + slot
    d = read(a, 4)
    if d:
        v, = struct.unpack_from("<I", d, 0)
        print("known rel.plt slot engine+0x%X (0x%08X) = 0x%08X" % (slot, a, v))
    else:
        print("known rel.plt slot engine+0x%X (0x%08X): page not in dump" % (slot, a))