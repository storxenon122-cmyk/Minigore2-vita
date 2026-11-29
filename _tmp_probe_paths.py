#!/usr/bin/env python3
"""Disambiguate VitaShell-ftpd path resolution, then find minigore2 folders.

Hypothesis: from cwd /ux0:/, arguments like "ux0:data/minigore2" do NOT resolve
(the ftpd falls back to listing cwd), while plain relative paths ("data",
"data/minigore2") do.  Probe first, then sweep using the form that works.
"""
import ftplib
import sys

HOST = "192.168.1.189"
PORT = 1337
MAX_DEPTH = 4
MAX_LISTS = 200


class Vita:
    def __init__(self):
        self.ftp = ftplib.FTP()
        self.ftp.connect(HOST, PORT, timeout=30)
        self.ftp.login()
        self.ftp.cwd("/ux0:/")

    def list_dir(self, path):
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


def show(tag, entries):
    dirs = [n for d, n in entries if d]
    files = [n for d, n in entries if not d]
    print("  %-22s entries=%3d dirs=%d files=%d" % (tag, len(entries), len(dirs), len(files)))
    print("      dirs : %s" % ", ".join(dirs[:14]))
    if files:
        print("      files: %s" % ", ".join(files[:14]))


def main():
    v = Vita()
    print("pwd: %s" % v.ftp.pwd())

    print("\n=== probe: which path spellings actually resolve ===")
    probes = ["/", ".", "ux0:", "ux0:data", "ux0:data/", "data", "data/",
              "ux0:data/minigore2", "data/minigore2", "ux0:ajans", "ajans"]
    results = {}
    for p in probes:
        try:
            e = v.list_dir(p)
            results[p] = e
            show("LIST %s" % p, e)
        except Exception as ex:
            print("  %-22s ERROR: %s" % ("LIST " + p, ex))

    root = results.get(".", [])
    same_as_root = [p for p, e in results.items() if e == root]
    print("\n  listings identical to cwd (fallback!): %s" % (", ".join(same_as_root) or "none"))

    # Pick the working root form for ux0:data
    data_form = None
    for cand in ("data", "data/", "ux0:data/"):
        e = results.get(cand)
        if e and e != root:
            data_form = cand
            break
    if data_form is None:
        print("\n!! could not resolve ux0:data/ - aborting sweep")
        sys.exit(1)
    print("\n  working form for ux0:data/: %r" % data_form)

    print("\n=== targeted: ux0:data/minigore2 ===")
    mg_form = data_form + "/minigore2"
    try:
        e = v.list_dir(mg_form)
        show("LIST " + mg_form, e)
        names = [n for _, n in e]
        print("  libminigore2.so: %s   assets/: %s" % ("libminigore2.so" in names, "assets" in names))
        if "assets" in names:
            a = v.list_dir(mg_form + "/assets")
            print("  assets/ entries: %d" % len(a))
    except Exception as ex:
        print("  LIST %s ERROR: %s" % (mg_form, ex))

    print("\n=== sweep under ux0:data/ using %r (skip SceIoTrash) ===" % data_form)
    found = []
    queue = [(data_form, 0)]
    lists = 0
    while queue and lists < MAX_LISTS:
        path, depth = queue.pop(0)
        if depth >= MAX_DEPTH:
            continue
        try:
            entries = v.list_dir(path)
        except Exception:
            print("  ! unreadable: %s" % path)
            continue
        lists += 1
        for is_dir, name in entries:
            if not is_dir or name.lower() == "sceiotrash":
                continue
            full = path.rstrip("/") + "/" + name
            if name.lower() == "minigore2":
                found.append(full)
                print("  FOUND %s" % full)
            queue.append((full, depth + 1))
    print("  (listed %d directories)" % lists)

    print("\n=== result ===")
    if not found:
        print("  No minigore2 folder under ux0:data/ at depth <= %d (excl. SceIoTrash)." % MAX_DEPTH)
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