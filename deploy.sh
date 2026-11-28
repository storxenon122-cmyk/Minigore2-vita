#!/usr/bin/env bash
# deploy.sh - Upload the included data/ and a selected VPK to a PS Vita over FTP.
set -euo pipefail

HERE="$(cd "$(dirname "$0")" && pwd)"
cd "$HERE"

VITA_IP="${VITA_IP:-192.168.1.189}"
VITA_PORT="${VITA_PORT:-1337}"
VITA_VPK="${VITA_VPK:-$HERE/build/minigore2.vpk}"
REMOTE_DATA="${REMOTE_DATA:-ux0:data/minigore2/}"
VITA_VPK_FOLDER="${VITA_VPK_FOLDER:-${REMOTE_VPK:-ux0:data/}}"
REMOTE_VPK="$VITA_VPK_FOLDER"
LOCAL_DATA="$HERE/data"
UPLOADER="$HERE/ftp_upload.py"

usage() {
    cat <<'USAGE'
Usage: bash deploy.sh [options]

Options:
  --host IP        Vita IP address shown by VitaShell (default: VITA_IP or 192.168.1.189)
  --port PORT      Vita FTP port (default: VITA_PORT or 1337)
  --vpk FILE       VPK to upload (default: VITA_VPK or ./build/minigore2.vpk)
  --vpk-folder D   Vita folder for the VPK (default: VITA_VPK_FOLDER or ux0:data/)
  --remote-data D  Upload game data to this Vita path
  --remote-vpk D   Compatibility alias for --vpk-folder
  -h, --help       Show this help

Examples:
  bash deploy.sh --host 192.168.1.100 --port 1337
  bash deploy.sh --host 192.168.1.100 --vpk /path/to/game.vpk
  bash deploy.sh --host 192.168.1.100 --vpk-folder ux0:ajans/
  VITA_IP=192.168.1.100 VITA_VPK_FOLDER=ux0:ajans/ bash deploy.sh
USAGE
}

while [ "$#" -gt 0 ]; do
    case "$1" in
        --host) [ "$#" -ge 2 ] || { echo "--host requires a value" >&2; exit 2; }; VITA_IP="$2"; shift 2 ;;
        --port) [ "$#" -ge 2 ] || { echo "--port requires a value" >&2; exit 2; }; VITA_PORT="$2"; shift 2 ;;
        --vpk) [ "$#" -ge 2 ] || { echo "--vpk requires a file" >&2; exit 2; }; VITA_VPK="$2"; shift 2 ;;
        --vpk-folder) [ "$#" -ge 2 ] || { echo "--vpk-folder requires a path" >&2; exit 2; }; VITA_VPK_FOLDER="$2"; shift 2 ;;
        --remote-data) [ "$#" -ge 2 ] || { echo "--remote-data requires a path" >&2; exit 2; }; REMOTE_DATA="$2"; shift 2 ;;
        --remote-vpk) [ "$#" -ge 2 ] || { echo "--remote-vpk requires a path" >&2; exit 2; }; VITA_VPK_FOLDER="$2"; shift 2 ;;
        -h|--help) usage; exit 0 ;;
        *) echo "Unknown option: $1" >&2; usage >&2; exit 2 ;;
    esac
done

case "$VITA_PORT" in
    ''|*[!0-9]*) echo "Invalid Vita FTP port: $VITA_PORT" >&2; exit 2 ;;
esac

VITA_VPK_FOLDER="${VITA_VPK_FOLDER%/}/"
REMOTE_VPK="$VITA_VPK_FOLDER"

if [[ "$VITA_VPK" != /* ]]; then
    VITA_VPK="$HERE/$VITA_VPK"
fi

RED=$'\033[0;31m'; GRN=$'\033[0;32m'; YEL=$'\033[1;33m'; BLU=$'\033[0;34m'; NC=$'\033[0m'
step() { printf "\n%s==>%s %s\n" "$BLU" "$NC" "$*"; }
info() { printf "    %s[INFO]%s %s\n" "$GRN" "$NC" "$*"; }
err()  { printf "    %s[FAIL]%s %s\n" "$RED" "$NC" "$*" >&2; }
die()  { err "$*"; exit 1; }

step "deploy: pre-flight"
command -v python3 >/dev/null 2>&1 || die "python3 not installed"
python3 preflight.py --verify-build >/dev/null 2>&1 || true
[ -f "$UPLOADER" ] || die "missing $UPLOADER"
[ -d "$LOCAL_DATA" ] || die "missing $LOCAL_DATA/"
[ -f "$LOCAL_DATA/libminigore2.so" ] || die "missing $LOCAL_DATA/libminigore2.so"
[ -d "$LOCAL_DATA/assets" ] || die "missing $LOCAL_DATA/assets/"
[ -f "$VITA_VPK" ] || die "VPK not found: $VITA_VPK"

VPK_NAME="$(basename "$VITA_VPK")"
info "Vita: $VITA_IP:$VITA_PORT"
info "payload: $(du -sh "$LOCAL_DATA" | cut -f1) in $LOCAL_DATA"
info "VPK: $VITA_VPK ($(du -h "$VITA_VPK" | cut -f1))"

step "deploy: create remote directories"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --mkdir "$REMOTE_DATA" --mkdir "$REMOTE_VPK" \
    || die "could not connect or create remote directories"
info "created $REMOTE_DATA and $REMOTE_VPK"

step "deploy: upload game data -> $REMOTE_DATA"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --mirror "$LOCAL_DATA" "$REMOTE_DATA" || die "data upload failed"
info "data upload complete"

step "deploy: upload VPK -> $REMOTE_VPK$VPK_NAME"
python3 "$UPLOADER" --host "$VITA_IP" --port "$VITA_PORT" \
    --put "$VITA_VPK" "$REMOTE_VPK$VPK_NAME" || die "VPK upload failed"
info "VPK upload complete"

info "all done - install $REMOTE_VPK$VPK_NAME and check $REMOTE_DATA/log.txt"
