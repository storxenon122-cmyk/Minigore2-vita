import sys
exec(open("_dd.py").read().split("for t,off,va,fs in segs:\n    if t!=4")[0])
for t,off,va,fs in segs:
    if t==1: print("%08X-%08X fileoff %X %s"%(va,va+fs,off,"TRUNC" if off+fs>len(raw) else ""))
