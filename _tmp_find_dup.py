#!/usr/bin/env python3
"""Find every `minigore2` folder on the Vita's ux0: partition over FTP.

VitaShell's ftpd: LIST works, NLST returns 502. Paths look like ux0:data/...
after cwd("/ux0:/").
"""
import ftplib
import sys

HOST = "192.168.1.189"
PORT = 1337
MAX_DEPTH = 6


def parse(lines):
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


def list_dir(ftp, path):
    lines = []
    arg = path if path else ""
    ftp.retrlines("LIST " + arg, lines.append)
    return parse(lines)


def walk(ftp, path, depth):
    found = []
    try:
        entries = list_dir(ftp, path)
    except Exception as e:
        print("  ! LIST failed for %r: %s" % (path, e))
        return found
    for is_dir, name in entries:
        full = (path.rstrip("/") + "/" + name) if path else name
        if not is_dir:
            continue
        if name.lower() == "minigore2":
            found.append(full)
        if depth < MAX_DEPTH:
            found += walk(ftp, full, depth + 1)
    return found


def summarize(ftp, path):
    """Report what a minigore2 folder actually contains."""
    try:
        entries = list_dir(ftp, path)
    except Exception as e:
        return "  inaccessible: %s" % e
    names = [n for _, n in entries]
    head = names[:8]
    more = "" if len(names) <= 8 else " (+%d more)" % (len(names) - 8)
    has_so = "libminigore2.so" in names
    # looks one level deeper?
    nested = [n for n in names if n.lower() == "minigore2"]
    if has_so:
        kind = "COMPLETE (libminigore2.so + %d entries)" % len(names)
    elif "assets" in names:
        kind = "PARTIAL (assets but no libminigore2.so)"
    else:
        kind = "EMPTY/wrong"
    if nested:
        kind += "  !! contains another minigore2/ inside"
    return "  %s: %s %s%s" % (path, kind, ", ".join(head), more)


def main():
    root = sys.argv[1] if len(sys.argv) > 1 else "ux0:"
    ftp = ftplib.FTP()
    ftp.connect(HOST, PORT, timeout=30)
    ftp.login()
    ftp.cwd("/ux0:/")
    print("connected; walking %s (depth <= %d)" % (root, MAX_DEPTH))
    found = walk(ftp, root, 0)

    print("\n=== minigore2 folders found: %d ===" % len(found))
    if not found:
        print("  NONE - no folder named minigore2 anywhere under ux0:")
        sys.exit(0)
    for p in found:
        print(summarize(ftp, p))

    # canonical location check
    canon = "ux0:data/minigore2"
    print("\n=== canonical location %s ===" % canon)
    if canon in found:
        try:
            entries = list_dir(ftp, canon + "/assets")
            print("  assets/ entries: %d (sample: %s)" % (len(entries), ", ".join(n for _, n in entries[:5])))
        except Exception as e:
            print("  assets/ unreadable: %s" % e)
    else:
        print("  MISSING - the port reads ux0:data/minigore2/ and it is not there")
    ftp.quit()


if __name__ == "__main__":
    main()