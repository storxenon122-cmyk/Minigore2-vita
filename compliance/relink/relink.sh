#!/usr/bin/env bash
# relink.sh — portable Minigore 2: Zombies PS Vita Port relink helper
# (LICENSE-01B). Relinks the application object files against the libraries in
# the current VitaSDK, producing an executable you can convert and install.
#
# Usage:
#   ./relink.sh [-i INPUT_DIR] [-o OUTPUT_DIR] [-s SDK_DIR] [-m MODIFIED_LIB_DIR]
#
#   -i INPUT_DIR   directory holding the application objects under
#                  CMakeFiles/minigore2.dir/ (default: ./objects)
#   -o OUTPUT_DIR  where the relinked ELF is written (default: ./out)
#   -s SDK_DIR     VitaSDK location (default: $VITASDK or /home/<you>/vitasdk)
#   -m LIB_DIR     optional directory whose libvitaGL.a/libvitashark.a/
#                  libso_util.a replace the installed ones (put it BEFORE the
#                  SDK library path so your modified libraries win)
#
# The script never deploys, never modifies the SDK, never touches the
# production build directory and never downloads anything. All outputs stay in
# OUTPUT_DIR.
set -euo pipefail

INPUT_DIR=./objects
OUTPUT_DIR=./out
MODIFIED_DIR=""
SDK_DIR="${VITASDK:-}"

while [ $# -gt 0 ]; do
  case "$1" in
    -i) INPUT_DIR="$2"; shift 2 ;;
    -o) OUTPUT_DIR="$2"; shift 2 ;;
    -s) SDK_DIR="$2"; shift 2 ;;
    -m) MODIFIED_DIR="$2"; shift 2 ;;
    -h|--help) sed -n '2,26p' "$0"; exit 0 ;;
    *) echo "unknown option: $1" >&2; exit 2 ;;
  esac
done

if [ -z "$SDK_DIR" ]; then
  echo "error: no VitaSDK location; pass -s or set VITASDK" >&2
  exit 2
fi
CC="$SDK_DIR/bin/arm-vita-eabi-gcc"
[ -x "$CC" ] || { echo "error: $CC not executable" >&2; exit 2; }

OBJDIR="$INPUT_DIR/CMakeFiles/minigore2.dir"
OBJECTS="main.c.obj ndk_shim.c.obj bridge.c.obj opensl_audio.c.obj third_party/stb/stb_vorbis.c.obj"
MISSING=0
for o in $OBJECTS; do
  [ -f "$OBJDIR/$o" ] || { echo "error: missing object $OBJDIR/$o" >&2; MISSING=1; }
done
[ "$MISSING" = 0 ] || exit 3

# libraries in the exact order the production build used (link.txt)
LIBS="-lvitaGL -lvitashark -lSceGxm_stub -lSceKernelDmacMgr_stub -lSceShaccCg_stub -lSceShaccCgExt -ltaihen_stub_weak -lSceAppMgr_stub -lSceCommonDialog_stub -lSceDisplay_stub -lSceAudio_stub -lSceCtrl_stub -lSceTouch_stub -lSceLibKernel_stub -lSceKernelThreadMgr_stub -lSceSysmem_stub -lSceSysmodule_stub -lSceIofilemgr_stub -lmathneon -lso_util -lstdc++ -lsupc++ -lkubridge_stub -lm -lpthread"

mkdir -p "$OUTPUT_DIR"
OBJARGS=""
for o in $OBJECTS; do OBJARGS="$OBJARGS $OBJDIR/$o"; done

if [ -n "$MODIFIED_DIR" ]; then
  # your modified libraries come first, so the linker selects them
  set -x
  "$CC" -Wl,-q -Wl,-z,nocopyreloc $OBJARGS -o "$OUTPUT_DIR/minigore2-relinked.elf" \
      -L"$MODIFIED_DIR" $LIBS
  set +x
else
  set -x
  "$CC" -Wl,-q -Wl,-z,nocopyreloc $OBJARGS -o "$OUTPUT_DIR/minigore2.elf" $LIBS
  set +x
fi

echo
echo "relinked: $OUTPUT_DIR"
ls -l "$OUTPUT_DIR"
echo
echo "convert it to an installable executable:"
echo "  $SDK_DIR/bin/vita-elf-create $OUTPUT_DIR/minigore2*.elf out.velf"
echo "  $SDK_DIR/bin/vita-make-fself -c out.velf eboot.bin"
echo "then package with vita-pack-vpk (title id MINZ00001) and install it with"
echo "VitaShell. The application does not need to live at any particular path:"
echo "copy the VPK anywhere convenient on the memory card and install from there."