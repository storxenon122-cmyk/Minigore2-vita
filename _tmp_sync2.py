#!/usr/bin/env python3
import re
name = "ftp_upload.py"
disk = open(name, encoding="utf-8", errors="replace").read()
ba = open("build_all.sh", encoding="utf-8", errors="replace").read()
pat = re.compile(r"(cat << 'PYEOF' > " + re.escape(name) + r"\n).*?(\nPYEOF\n)", re.S)
m = pat.search(ba)
if not m:
    print("PYEOF heredoc for ftp_upload.py NOT FOUND")
else:
    body = m.group(0)[len(m.group(1)):-len(m.group(2))]
    if body == disk:
        print("ftp_upload.py heredoc already in sync")
    else:
        ba = ba[:m.start()] + m.group(1) + disk.rstrip("\n") + m.group(2) + ba[m.end():]
        open("build_all.sh", "w", encoding="utf-8", newline="\n").write(ba)
        print("synced ftp_upload.py heredoc <- disk")

print("\n=== preflight critical fixes still present on disk? ===")
ndk = open("ndk_shim.c", encoding="utf-8", errors="replace").read()
main_ = open("main.c", encoding="utf-8", errors="replace").read()
checks = [
    ("ndk_shim.c", "__aeabi_memset4" in ndk and "memset(dest, c, n)" in ndk),
    ("ndk_shim.c", "PROBE __aeabi_memset4" in ndk),
    ("ndk_shim.c", "shim_memalign" in ndk and "hashtable" in ndk),
    ("main.c", "link_resolve" in main_),
    ("main.c", "run_init_array" in main_),
    ("main.c", "vita_log" in main_),
]
for where, ok in checks:
    print("  %-12s %s" % (where, "OK" if ok else "MISSING!"))

print("\n=== verify all four heredocs now ===")
for n in ("main.c", "ndk_shim.c", "deploy.sh", "ftp_upload.py"):
    try:
        disk = open(n, encoding="utf-8", errors="replace").read()
    except FileNotFoundError:
        continue
    marker = "PYEOF" if n == "ftp_upload.py" else "EOF"
    m = re.search(r"cat << '" + marker + r"' > " + re.escape(n) + r"\n(.*?)\n" + marker + r"\n",
                  open("build_all.sh", encoding="utf-8", errors="replace").read(), re.S)
    body = (m.group(1) + "\n") if m else None
    print("  %-14s %s" % (n, "MATCH" if body == disk else "MISMATCH"))