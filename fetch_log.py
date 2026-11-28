#!/usr/bin/env python3
"""fetch_log.py - pull ux0:data/minigore2/log.txt back from the Vita over FTP.

Usage:
  python3 fetch_log.py                     # -> ./log.txt
  python3 fetch_log.py -o out.txt          # custom output path
  python3 fetch_log.py --tail 200          # only the last 200 lines
"""

import argparse
import ftplib
import os


def main():
    ap = argparse.ArgumentParser(description="fetch the Minigore 2 boot log from the Vita")
    ap.add_argument("--host", default="192.168.1.189")
    ap.add_argument("--port", default=1337, type=int)
    ap.add_argument("--remote", default="ux0:data/minigore2/log.txt")
    ap.add_argument("-o", "--out", default="log.txt")
    ap.add_argument("--tail", type=int, default=0, help="print only the last N lines")
    args = ap.parse_args()

    ftp = ftplib.FTP()
    ftp.connect(args.host, args.port, timeout=30)
    ftp.login("anonymous", "")
    ftp.sendcmd("TYPE I")
    ftp.cwd("ux0:")

    remote = args.remote[len("ux0:"):] if args.remote.startswith("ux0:") else args.remote

    chunks = []

    def cb(data):
        chunks.append(data)

    try:
        ftp.retrbinary("RETR " + remote, cb)
    except ftplib.error_perm as e:
        raise SystemExit("could not fetch %s: %s" % (remote, e))
    ftp.quit()

    data = b"".join(chunks)
    with open(args.out, "wb") as f:
        f.write(data)
    print("fetched %d bytes -> %s" % (len(data), args.out))

    text = data.decode("utf-8", "replace").splitlines()
    if args.tail:
        text = text[-args.tail:]
    print("\n".join(text))


if __name__ == "__main__":
    main()
