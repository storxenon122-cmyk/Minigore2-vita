#!/usr/bin/env python3
"""hunt_dump.py - walk the Vita's ux0: tree over FTP and download the newest
psp2core-*.psp2dmp."""
import ftplib, re, sys

HOST, PORT = "192.168.1.189", 1337

def walk(ftp, root="ux0:", depth=0, out=None, seen=None):
    if out is None:
        out = []
    if seen is None:
        seen = set()
    if depth > 4 or root in seen:
        return out
    seen.add(root)
    try:
        ftp.cwd(root)
    except Exception:
        return out
    try:
        names = ftp.nlst()
    except Exception:
        return out
    for n in names:
        if not n or n in (".", ".."):
            continue
        low = n.lower()
        if low.endswith(".psp2dmp"):
            try:
                sz = ftp.size(n)
            except Exception:
                sz = -1
            out.append((root, n, sz))
            continue
        # try to descend if it looks like a directory
        sub = root.rstrip("/") + "/" + n if not root.endswith("/") else root + n
        try:
            ftp.cwd(sub)
            walk(ftp, sub, depth + 1, out, seen)
            ftp.cwd(root)
        except Exception:
            pass
    return out

def main():
    ftp = ftplib.FTP()
    ftp.connect(HOST, PORT, timeout=30)
    ftp.login("anonymous", "")
    ftp.sendcmd("TYPE I")
    found = walk(ftp)
    ftp.quit()
    if not found:
        print("no .psp2dmp anywhere under ux0:")
        return
    print("found %d dump(s):" % len(found))
    for root, name, sz in found:
        print("  %s/%s  (%d bytes)" % (root, name, sz))
    def key(e):
        m = re.search(r"(\d{9,})", e[1])
        return int(m.group(1)) if m else 0
    newest = max(found, key=key)
    root, name, sz = newest
    print("\ndownloading newest: %s/%s" % (root, name))
    ftp = ftplib.FTP()
    ftp.connect(HOST, PORT, timeout=60)
    ftp.login("anonymous", "")
    ftp.sendcmd("TYPE I")
    chunks = []
    ftp.retrbinary("RETR " + name, chunks.append)
    ftp.quit()
    data = b"".join(chunks)
    with open("latest.psp2dmp", "wb") as f:
        f.write(data)
    print("saved %d bytes -> latest.psp2dmp" % len(data))

if __name__ == "__main__":
    main()