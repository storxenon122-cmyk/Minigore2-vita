#!/usr/bin/env python3
"""Decode Vita dump threads/modules without assuming a fixed eboot load base.

Record layouts verified against bgK/vita-core-dump vc_core.c.
Use the ELF saved from the crashing build, not a subsequently rebuilt ELF.
"""
import argparse
import gzip
import os
from pathlib import Path
import shutil
import struct
import subprocess


def u32(data, offset):
    return struct.unpack_from('<I', data, offset)[0]


def segments(raw):
    if raw[:5] != b'\x7fELF\x01':
        raise ValueError('Expected ELF32')
    off = u32(raw, 28)
    size, count = struct.unpack_from('<HH', raw, 42)
    return [struct.unpack_from('<8I', raw, off + i * size) for i in range(count)]


def read_dump(path):
    raw = Path(path).read_bytes()
    if raw[:2] == b'\x1f\x8b':
        raw = gzip.decompress(raw)
    notes = {}
    segs = segments(raw)
    for kind, off, _, _, size, _, _, _ in segs:
        if kind != 4:
            continue
        if off + size > len(raw):
            print(f'WARNING: missing/truncated note segment at file offset 0x{off:X}')
        end = min(off + size, len(raw))
        while off + 12 <= end:
            ns, ds, _ = struct.unpack_from('<III', raw, off)
            name = raw[off+12:off+12+ns].rstrip(b'\0').decode()
            desc = off + 12 + ((ns + 3) & ~3)
            if desc + ds > end:
                print(f'WARNING: skipping truncated note {name!r}')
                break
            notes[name] = raw[desc:desc+ds]
            off = desc + ((ds + 3) & ~3)
    return raw, segs, notes


def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('dump')
    ap.add_argument('--elf', default='build/minigore2')
    ap.add_argument('--velf', help='Packaged VELF from the same build (defaults to ELF path + .velf)')
    ap.add_argument('--sdk', default=os.environ.get('VITASDK', ''))
    args = ap.parse_args()
    _, _, notes = read_dump(args.dump)
    modules = []
    d = notes['MODULE_INFO']
    p = 8
    for _ in range(u32(d, 4)):
        name = d[p+36:p+68].split(b'\0')[0].decode(errors='replace')
        n = u32(d, p+76)
        entries = [struct.unpack_from('<5I', d, p+80+i*20) for i in range(n)]
        modules.append((name, entries))
        print('MODULE', name, ' '.join(f'base=0x{s[2]:08X} size=0x{s[3]:X} attr=0x{s[1]:X}' for s in entries))
        p += 80 + n*20 + 16
    names = {}
    d = notes['THREAD_INFO']
    p = 8
    for _ in range(u32(d, 4)):
        names[u32(d, p+4)] = (d[p+8:p+40].split(b'\0')[0].decode(errors='replace'), u32(d, p+116))
        p += u32(d, p)
    elfsegs = [s for s in segments(Path(args.elf).read_bytes()) if s[0] == 1]
    velf = Path(args.velf or (args.elf + '.velf'))
    packaged = [s for s in segments(velf.read_bytes()) if s[0] == 1] if velf.exists() else None
    can_map = False
    for mod, entries in modules:
        if mod == Path(args.elf).name:
            # vita-elf-create appends metadata to text; compare with the VELF.
            can_map = packaged is not None and len(entries) == len(packaged) and all(s[3] == e[5] for s, e in zip(entries, packaged))
            if not can_map:
                print('WARNING: missing/mismatched packaged VELF; refusing symbol lookup against this ELF')
            else:
                print('VELF segment sizes match; matching build provenance is still required')
    mapper = str(Path(args.sdk)/'bin/arm-vita-eabi-addr2line') if args.sdk else shutil.which('arm-vita-eabi-addr2line')
    d = notes['THREAD_REG_INFO']
    p = 8
    for _ in range(u32(d, 4)):
        size, uid = struct.unpack_from('<II', d, p)
        regs = struct.unpack_from('<16I', d, p+8)
        name, reason = names.get(uid, ('?', 0))
        print(f'\nTHREAD {name} uid=0x{uid:X} stop=0x{reason:X}')
        for i in range(0, 16, 4):
            print(' '.join(f'{("sp" if j==13 else "lr" if j==14 else "pc" if j==15 else "r"+str(j))}=0x{regs[j]:08X}' for j in range(i, i+4)))
        if size >= 0x178:
            print('IFSR/IFAR/DFSR/DFAR:', ' '.join(f'0x{x:08X}' for x in struct.unpack_from('<4I', d, p+0x168)))
        for label, addr in [('PC', regs[15]), ('LR', regs[14])]:
            for mod, entries in modules:
                for index, s in enumerate(entries):
                    if s[2] <= (addr & ~1) < s[2]+s[3]:
                        print(f'{label}: {mod} segment {index}+0x{(addr & ~1)-s[2]:X}')
                        if mod == Path(args.elf).name and index < len(elfsegs):
                            link = (addr & ~1) - s[2] + elfsegs[index][2]
                            print(f'  ELF address 0x{link:08X} (requires matching build)')
                            if mapper and can_map:
                                subprocess.run([mapper, '-f', '-C', '-e', args.elf, hex(link)], check=True)
        p += size


if __name__ == '__main__':
    main()
