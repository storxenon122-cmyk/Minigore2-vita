import sys,struct,subprocess
exec(open("_dd.py").read().split("for t,off,va,fs in segs:\n    if t!=4")[0])
sp=int(sys.argv[2],16); top=int(sys.argv[3],16)
T0,T1=0x81061000,0x81061000+0xca9f8
for a in range(sp,top,4):
    b=rd(a)
    if not b: break
    v,=struct.unpack("<I",b)
    if T0<=v<T1 and v&1:
        o=subprocess.run(["/home/fjisjigi/vitasdk/bin/arm-vita-eabi-addr2line","-f","-e","build/minigore2","%x"%(v-1-0x61000)],capture_output=True,text=True).stdout.split("\n")[0]
        print("%08X: %08X eboot %s"%(a,v,o))
    elif 0x91800000<=v<0x91A5A470 and v&1: print("%08X: %08X engine+%X"%(a,v,v-0x91800000))
