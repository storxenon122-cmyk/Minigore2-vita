import sys,struct
exec(open("_dd.py").read().split("for t,off,va,fs in segs:\n    if t!=4")[0])
D=0x120000
def w(a):
    b=rd(a); return struct.unpack("<I",b)[0] if b else None
print("glsl_sema_mode",w(0x810e113c+D),"is_shark_online",w(0x8121ac4c+D),"vgl_error %X"%(w(0x810f6140+D) or 0))
for i in range(8):
    s=w(0x81281c50+D+4*i)
    if not s: continue
    prog=w(s+0x31c)
    print("shader[%d] @%08X type=%X +4..=%s prog=%08X"%(i,s,w(s),[ "%08X"%(w(s+o) or 0) for o in (4,8,0xc)], prog or 0), rd(prog,16) if prog else None)
