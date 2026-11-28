import sys,struct
exec(open("_dd.py").read().split("for t,off,va,fs in segs:\n    if t!=4")[0])
def w(a):
    b=rd(a); return struct.unpack("<I",b)[0] if b else None
for s in (0x81515930,0x81515F08):
    print("shader %08X type %X"%(s,w(s)), "names:", rd(s+8,64).split(b"\0")[0], rd(s+8+64,64).split(b"\0")[0])
    for o,n in ((0x314,"ref/pad"),(0x318,"id"),(0x31c,"prog"),(0x320,"size"),(0x324,"unif"),(0x328,"source"),(0x32c,"mat"),(0x330,"blk"),(0x334,"log?")):
        v=w(s+o); print("  %-7s %s"%(n, "%08X"%v if v is not None else None))
    src=w(s+0x328)
    if src:
        b=b""
        for a in range(src,src+3000,4):
            x=rd(a)
            if not x: break
            b+=x
        print(b.split(b"\0")[0].decode(errors="replace"))
