#!/usr/bin/env python3
"""_tmp_ajans.py - also put the VPK in the custom ux0:ajans/ folder, and stage
release assets (vpk + data zip) under build/."""
import ftplib, os, shutil

VPK = "build/minigore2.vpk"

print("=== 1. FTP the VPK to ux0:ajans/ (the custom folder) ===")
ftp = ftplib.FTP()
ftp.connect("192.168.1.189", 1337, timeout=120)
ftp.login("anonymous", "")
ftp.sendcmd("TYPE I")
ftp.cwd("ux0:")
data = open(VPK, "rb").read()
ftp.storbinary("STOR ajans/minigore2.vpk", __import__("io").BytesIO(data))
size = ftp.size("ajans/minigore2.vpk")
print("  uploaded ux0:ajans/minigore2.vpk ->", size, "bytes (local %d)" % len(data))
ftp.quit()

print("\n=== 2. stage release assets ===")
shutil.copy(VPK, "build/minigore2-v1.2.vpk")
print("  build/minigore2-v1.2.vpk (%d bytes)" % os.path.getsize("build/minigore2-v1.2.vpk"))
z = "build/minigore2-data-v1.2.zip"
if os.path.exists(z):
    print("  %s (%d bytes) - already staged" % (z, os.path.getsize(z)))
else:
    print("  data zip MISSING - regenerating")