#!/usr/bin/env python3
"""ftp_upload.py - push the Minigore 2 payload to the Vita over FTP.

Replaces lftp (which cannot be installed on this host without a root
password) using only the Python standard library.

Usage:
  ftp_upload.py --host 192.168.1.189 --port 1337 \
                --mkdir  ux0:data/minigore2/ \
                --mkdir  ux0:ajans/ \
                --mirror ./data ux0:data/minigore2/ \
                --put    build/minigore2.vpk ux0:ajans/minigore2.vpk

All remote paths are resolved against the Vita's ux0: partition (VitaShell's
FTP server exposes the partitions as the entries of "/").
"""

import argparse
import ftplib
import os
import sys
import time

RETRIES = 3
BLOCK = 32768


def log(msg):
    print(msg, flush=True)


def rel_path(remote):
    """Normalise a remote path to one relative to the ux0: partition."""
    p = remote.replace("\\", "/")
    if p.startswith("/"):
        p = p[1:]
    if p == "ux0:":
        return ""
    if p.startswith("ux0:/") or p.startswith("ux0:"):
        p = p[4:]
    return p


class VitaFTP:
    def __init__(self, host, port, user="anonymous", password="", timeout=60):
        self.host = host
        self.port = int(port)
        self.ftp = ftplib.FTP()
        self.ftp.connect(self.host, self.port, timeout=timeout)
        self.ftp.login(user, password)
        self.ftp.sendcmd("TYPE I")          # binary
        self._cwd_base()

    def _cwd_base(self):
        """VitaShell's ftpd lists partitions in '/'; live in ux0: for the session."""
        last = None
        for base in ("ux0:", "/ux0:"):
            try:
                self.ftp.cwd(base)
                log("    cwd -> %s" % self.ftp.pwd())
                return
            except ftplib.error_perm as e:
                last = e
        raise SystemExit("could not enter ux0: on the Vita: %s" % last)

    # ------------------------------------------------------------ helpers
    def mkd_p(self, remote):
        """mkdir -p for a remote path relative to the current directory."""
        parts = [p for p in rel_path(remote).split("/") if p not in ("", ".")]
        if not parts:
            return
        cur = ""
        for p in parts:
            cur = (cur + "/" + p) if cur else p
            try:
                self.ftp.mkd(cur)
            except ftplib.error_perm:
                pass                       # already exists
            except ftplib.all_errors as e:
                log("    [WARN] mkd %s: %s" % (cur, e))

    def _retry(self, fn, what):
        for attempt in range(1, RETRIES + 1):
            try:
                return fn()
            except ftplib.all_errors as e:
                log("    [WARN] %s failed (attempt %d/%d): %s" % (what, attempt, RETRIES, e))
                if attempt == RETRIES:
                    raise
                try:
                    self.ftp.close()
                except Exception:
                    pass
                self.ftp = ftplib.FTP()
                self.ftp.connect(self.host, self.port, timeout=60)
                self.ftp.login("anonymous", "")
                self.ftp.sendcmd("TYPE I")
                self._cwd_base()
                time.sleep(1.0)

    def put(self, local, remote_rel, force=False):
        size = os.path.getsize(local)

        # skip files already on the device with the same size (fast re-deploys)
        try:
            remote_size = self.ftp.size(remote_rel)
        except Exception:
            remote_size = None
        if not force and remote_size == size:
            log("    [SKIP] %s already on device (%d bytes)" % (remote_rel, size))
            return

        sent = [0]

        def _cb(data):
            sent[0] += len(data)
            if sent[0] % (4 * 1024 * 1024) < BLOCK:
                log("        %6.1f%%  %s" % (100.0 * sent[0] / max(size, 1), remote_rel))

        def _do():
            with open(local, "rb") as f:
                self.ftp.storbinary("STOR " + remote_rel, f, BLOCK, _cb)

        self._retry(_do, "upload %s" % local)

        remote_size = None
        try:
            remote_size = self.ftp.size(remote_rel)
        except Exception:
            remote_size = None
        if remote_size is not None and remote_size != size:
            raise SystemExit("size mismatch for %s: local %d remote %d" % (remote_rel, size, remote_size))
        log("    [ OK ] %s  (%d bytes%s)" % (remote_rel, size,
                                             ", verified" if remote_size is not None else ""))

    def rmd(self, remote):
        """Remove a remote directory (ignored if missing or non-empty)."""
        parts = [p for p in rel_path(remote).split("/") if p not in ("", ".")]
        cur = ""
        for p in parts:
            cur = (cur + "/" + p) if cur else p
        try:
            self.ftp.rmd(cur)
            log("    [ OK ] removed %s" % remote)
        except ftplib.error_perm as e:
            log("    [INFO] rmd %s: %s" % (remote, e))

    def mirror(self, local_root, remote_root):
        """Recursively mirror local_root onto remote_root (remote_root relative)."""
        self.mkd_p(remote_root)
        remote_root = "/".join(p for p in rel_path(remote_root).split("/") if p not in ("", "."))
        n_files = n_bytes = 0
        for dirpath, dirnames, filenames in os.walk(local_root):
            dirnames.sort()
            rel = os.path.relpath(dirpath, local_root)
            for d in dirnames:
                sub = d if rel == "." else os.path.join(rel, d)
                self.mkd_p(os.path.join(remote_root, sub).replace("\\", "/"))
            for fn in sorted(filenames):
                local = os.path.join(dirpath, fn)
                remote_rel = (os.path.join(remote_root, rel, fn) if rel != "."
                              else os.path.join(remote_root, fn)).replace("\\", "/")
                remote_rel = "/".join(p for p in rel_path(remote_rel).split("/") if p not in ("", "."))
                self.put(local, remote_rel)
                n_files += 1
                n_bytes += os.path.getsize(local)
        log("    mirrored %d files, %.1f MB" % (n_files, n_bytes / 1048576.0))

    def quit(self):
        try:
            self.ftp.quit()
        except Exception:
            pass


def main():
    ap = argparse.ArgumentParser(description="Vita FTP uploader (lftp replacement)")
    ap.add_argument("--host", default="192.168.1.189")
    ap.add_argument("--port", default=1337, type=int)
    ap.add_argument("--user", default="anonymous")
    ap.add_argument("--password", default="")
    ap.add_argument("--mkdir", action="append", default=[], help="remote dir to mkdir -p")
    ap.add_argument("--rmdir", action="append", default=[],
                    help="remote dir to remove if it exists (stale leftovers)")
    ap.add_argument("--mirror", nargs=2, action="append", default=[],
                    metavar=("LOCAL_DIR", "REMOTE_DIR"), help="mirror a directory tree")
    ap.add_argument("--put", nargs=2, action="append", default=[],
                    metavar=("LOCAL_FILE", "REMOTE_FILE"), help="upload one file")
    args = ap.parse_args()

    if not (args.mkdir or args.rmdir or args.mirror or args.put):
        ap.error("nothing to do: pass --mkdir / --rmdir / --mirror / --put")

    log("==> connecting to %s:%d" % (args.host, args.port))
    client = VitaFTP(args.host, args.port, args.user, args.password)

    for d in args.mkdir:
        log("    mkdir -p %s" % d)
        client.mkd_p(d)

    for d in args.rmdir:
        log("==> rmdir %s" % d)
        client.rmd(d)

    for local, remote in args.mirror:
        log("==> mirror %s -> %s" % (local, remote))
        if not os.path.isdir(local):
            raise SystemExit("no such local directory: %s" % local)
        client.mirror(local, remote)

    for local, remote in args.put:
        log("==> put %s -> %s" % (local, remote))
        if not os.path.isfile(local):
            raise SystemExit("no such local file: %s" % local)
        # Equal size does not imply equal contents; always replace explicit
        # uploads (including the VPK) after the build pre-flight.
        client.put(local, "/".join(p for p in rel_path(remote).split("/") if p not in ("", ".")), force=True)

    client.quit()
    log("==> done")


if __name__ == "__main__":
    main()
