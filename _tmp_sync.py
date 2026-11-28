#!/usr/bin/env python3
"""_tmp_sync.py - 1) LF-normalize python/sh files, 2) sync build_all.sh heredocs
to the current on-disk versions (disk wins), 3) report."""
import re, sys

for f in ("ftp_upload.py", "preflight.py", "deploy.sh", "build_all.sh", "main.c",
          "ndk_shim.c", "CMakeLists.txt", "fetch_log.py", "analyze_run.py"):
    try:
        data = open(f, "rb").read()
    except FileNotFoundError:
        continue
    if b"\r\n" in data:
        open(f, "wb").write(data.replace(b"\r\n", b"\n"))
        print("LF-normalized", f)

TARGETS = ["main.c", "ndk_shim.c", "deploy.sh", "ftp_upload.py"]
ba = open("build_all.sh", encoding="utf-8", errors="replace").read()

changed = []
for name in TARGETS:
    try:
        disk = open(name, encoding="utf-8", errors="replace").read()
    except FileNotFoundError:
        print("skip (missing on disk):", name)
        continue
    pat = re.compile(r"(cat << 'EOF' > " + re.escape(name) + r"\n).*?(\nEOF\n)", re.S)
    m = pat.search(ba)
    if not m:
        print("heredoc not found for", name)
        continue
    heredoc_body = m.group(0)[len(m.group(1)):-len(m.group(2))]
    if heredoc_body == disk:
        print("in sync:", name)
        continue
    ba = ba[:m.start()] + m.group(1) + disk.rstrip("\n") + m.group(2) + ba[m.end():]
    changed.append(name)
    print("synced heredoc <- disk:", name)

if changed:
    open("build_all.sh", "w", encoding="utf-8", newline="\n").write(ba)
    print("build_all.sh updated:", changed)

# verify all four now match
print("\n=== final verification ===")
for name in TARGETS:
    try:
        disk = open(name, encoding="utf-8", errors="replace").read()
    except FileNotFoundError:
        continue
    m = re.search(r"cat << 'EOF' > " + re.escape(name) + r"\n(.*?)\nEOF\n",
                  open("build_all.sh", encoding="utf-8", errors="replace").read(), re.S)
    body = m.group(1) + "\n" if m else None
    print("  %-14s %s" % (name, "MATCH" if body == disk else "MISMATCH"))