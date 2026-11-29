#!/usr/bin/env python3
"""Targeted duplicate-minigore2 check under ux0:data/ (skips SceIoTrash)."""
import ftplib
import sys

HOST = "192.168.1.189"
PORT = 1337
SKIP = {"sceiotrash"}
MAX_DEPTH = 3
MAX_LISTS = 120


class Vita:
    def __init__(self):
        self.connect()

    def connect(self):
        self.ftp = ftplib.FTP()
        self.ftp.connect(HOST, PORT, timeout=30)
        self.ftp.login()
        self.ftp.cwd("/ux0:/")

    def list_dir(self, path):
        for attempt in (1, 2):
            try:
                lines = []
                self.ftp.retrlines("LIST " + path, lines.append)
                out = []
                for l in lines:
                    if not l.strip():
                        continue
                    parts = l.split()
                    name = parts[-1]
                    if name in (".", ".."):
                        continue
                    out.append((l.startswith("d"), name))
                return out
            except Exception as e:
                if attempt == 2:
                    raise
                try:
                    self.ftp.close()
                except Exception:
                    pass
                self.connect()
        return []


def main():
    v = Vita()
    print("=== 1. canonical location: ux0:data/minigore2 ===")
    try:
        entries = v.list_dir("ux0:data/minigore2")
    except Exception as e:
        print("  LIST FAILED: %s" % e)
        entries = []
    if entries:
        names = [n for _, n in entries]
        print("  EXISTS, %d entries: %s" % (len(names), ", ".join(names[:10])))
        print("  libminigore2.so present: %s" % ("libminigore2.so" in names))
        print("  assets/ present: %s" % ("assets" in names))
        if "assets" in names:
            try:
                a = v.list_dir("ux0:data/minigore2/assets")
                print("  assets/ entries: %d" % len(a))
            except Exception as e:
                print("  assets/ unreadable: %s" % e)
        if "minigore2" in [n.lower() for n in names]:
            print("  !! NESTED minigore2/ inside (double drag)")
    else:
        print("  does NOT exist or is unreadable")

    print("\n=== 2. top level of ux0:data ===")
    try:
        top = v.list_dir("ux0:data")
        dirs = [n for d, n in top if d]
        files = [n for d, n in top if not d]
        print("  dirs : %s" % ", ".join(dirs))
        print("  files: %s" % ", ".join(files[:15]))
    except Exception as e:
        print("  LIST FAILED: %s" % e)
        sys.exit(1)

    print("\n=== 3. shallow sweep (depth <= %d, skipping SceIoTrash) ===" % MAX_DEPTH)
    found = []
    queue = [("ux0:data", 0)]
    lists = 0
    while queue and lists < MAX_LISTS:
        path, depth = queue.pop(0)
        if depth >= MAX_DEPTH:
            continue
        try:
            entries = v.list_dir(path)
        except Exception:
            print("  ! skipping unreadable %s" % path)
            continue
        lists += 1
        for is_dir, name in entries:
            if not is_dir:
                continue
            if name.lower() in SKIP:
                continue
            full = path.rstrip("/") + "/" + name
            if name.lower() == "minigore2":
                found.append(full)
                print("  FOUND %s" % full)
            queue.append((full, depth + 1))
    print("  (visited %d directories)" % lists)

    print("\n=== result ===")
    if not found:
        print("  No duplicate minigore2 folders under ux0:data/ (excluding SceIoTrash).")
        print("  The only real copy is ux0:data/minigore2/ itself.")
    else:
        for p in found:
            try:
                e = v.list_dir(p)
                names = [n for _, n in e]
                print("  %s -> %d entries: %s" % (p, len(names), ", ".join(names[:6])))
            except Exception as ex:
                print("  %s -> unreadable: %s" % (p, ex))
    v.ftp.quit()


if __name__ == "__main__":
    main()