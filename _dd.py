import gzip,struct,sys,re,subprocess,zlib
raw=open(sys.argv[1],"rb").read()
try: raw=gzip.decompress(raw)
except Exception:
    d=zlib.decompressobj(31); raw=d.decompress(raw)
print("size",len(raw))
e_phoff,=struct.unpack_from("<I",raw,0x1C); phnum,=struct.unpack_from("<H",raw,0x2C)
segs=[]
for i in range(phnum):
    t,off,va,pa,fs,ms,fl,al=struct.unpack_from("<8I",raw,e_phoff+32*i)
    segs.append((t,off,va,fs))
def rd(va,n=4):
    for t,off,v,fs in segs:
        if t==1 and v<=va<v+fs and off+va-v+n<=len(raw): return raw[off+va-v:off+va-v+n]
    return None
for t,off,va,fs in segs:
    if t!=4 or off>=len(raw): continue
    p=off
    while p+12<=min(off+fs,len(raw)):
        nsz,dsz,ty=struct.unpack_from("<III",raw,p)
        name=raw[p+12:p+12+nsz].rstrip(b"\0").decode(errors="replace")
        dp=p+12+((nsz+3)&~3); desc=raw[dp:dp+dsz]
        print("NOTE",name,ty,dsz)
        if name in("THREAD_INFO","THREAD_REG_INFO","MODULE_INFO") or "TTY" in name:
            open("_note_%s.bin"%name,"wb").write(desc)
        p=dp+((dsz+3)&~3)
import subprocess
sp=int(sys.argv[2],16); top=int(sys.argv[3],16)
addrs=[]
for a in range(sp,top,4):
    b=rd(a)
    if not b: print("no mem at %08X"%a); break
    v,=struct.unpack("<I",b)
    if (0x81000000<=v<0x810DC000) or (0x91800000<=v<0x91A5A470): addrs.append((a,v))
eb=[v-1 for a,v in addrs if v<0x90000000]
out=subprocess.run(["/home/fjisjigi/vitasdk/bin/arm-vita-eabi-addr2line","-f","-C","-e","build/minigore2"]+["%x"%x for x in eb],capture_output=True,text=True).stdout.split("\n")[0::2]
i=0
for a,v in addrs:
    if v<0x90000000: print("%08X: %08X eboot %s"%(a,v,out[i])); i+=1
    else: print("%08X: %08X engine+%X"%(a,v,v-0x91800000))
