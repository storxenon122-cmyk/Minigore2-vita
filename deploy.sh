#!/usr/bin/env bash
# deploy.sh - push data/ + VPK to the Vita over FTP
# uses python3 + ftplib (ftp_upload.py); lftp is not available on this host
set -euo pipefail

HERE="$(cd "$(dirname "$0")" && pwd)"
cd "$HERE"

VITA_IP="192.168.1.189"
VITA_PORT="1337"
REMOTE_DATA="ux0:data/minigore2/"
REMOTE_VPK="ux0:ajans/"
LOCAL_DATA="./data"
BUILD_DIR="./build"
VPK_NAME="minigore2.vpk"
UPLOADER="./ftp_upload.py"

RED=$'\033[0;31m'; GRN=$'\033[0;32m'; YEL=$'\033[1;33m'; BLU=$'\033[0;34m'; NC=$'\033[0m'
step() { printf "\n%s==>%s %s\n" "$BLU" "$NC" "$*"; }
info() { printf "    %s[INFO]%s %s\n" "$GRN" "$NC" "$*"; }
warn() { printf "    %s[WARN]%s %s\n" "$YEL" "$NC" "$*"; }
err()  { printf "    %s[FAIL]%s %s\n" "$RED" "$NC" "$*" >&2; }
die()  { err "$*"; exit 1; }

step "deploy: pre-flight"
command -v python3 >/dev/null 2>&1 || die "python3 not installed"
python3 preflight.py --verify-build || die "build pre-flight failed; rebuild before deployment"
[ -f "$UPLOADER" ]                     || die "missing $UPLOADER"
[ -d  "$LOCAL_DATA" ]                  || die "missing $LOCAL_DATA/"
[ -f "$LOCAL_DATA/libminigore2.so" ]   || die "missing $LOCAL_DATA/libminigore2.so"
[ -d "$LOCAL_DATA/assets" ]            || die "missing $LOCAL_DATA/assets/"
[ -f "$BUILD_DIR/$VPK_NAME" ]          || die "missing $BUILD_DIR/$VPK_NAME - build first"
info "payload: $(du -sh "$LOCAL_DATA" | cut -f1) in $LOCAL_DATA"
info "vpk    : $(du -h "$BUILD_DIR/$VPK_NAME" | cut -f1)"

step "deploy: create remote directories"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --rmdir "$REMOTE_DATA"log.txt \
    --mkdir "$REMOTE_DATA" --mkdir "$REMOTE_VPK" \
    || die "could not create $REMOTE_DATA / $REMOTE_VPK"
info "created $REMOTE_DATA and $REMOTE_VPK"

step "deploy: upload game data -> $REMOTE_DATA (1163 files, this takes a while)"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --mirror "$LOCAL_DATA" "$REMOTE_DATA" || die "data upload failed"
info "data upload complete"

step "deploy: upload VPK -> $REMOTE_VPK"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --put "$BUILD_DIR/$VPK_NAME" "$REMOTE_VPK$VPK_NAME" || die "vpk upload failed"
info "vpk upload complete"

info "all done - install ux0:ajans/minigore2.vpk and check ux0:data/minigore2/log.txt"
