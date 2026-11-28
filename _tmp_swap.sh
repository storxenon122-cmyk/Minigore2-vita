#!/usr/bin/env bash
set -eu
cd /mnt/c/Users/fjisjigi/Downloads/minigore2zombi || exit 1
LIVE=/mnt/c/Users/fjisjigi/Downloads/live

echo '=== 1. back up current assets, then delete old images ==='
mkdir -p _la_backup
cp -f sce_sys/icon0.png _la_backup/icon0.png
cp -f sce_sys/livearea/contents/bg0.png _la_backup/bg0.png
cp -f sce_sys/livearea/contents/startup.png _la_backup/startup.png
rm -f sce_sys/icon0.png sce_sys/livearea/contents/bg0.png sce_sys/livearea/contents/startup.png
# any stray pngs anywhere in sce_sys
find sce_sys -name '*.png' -o -name '*_2.png' | xargs -r rm -f
echo '  old images removed (backed up to _la_backup/)'

echo '=== 2. copy the verified live assets as-is ==='
cp -f "$LIVE/icon0.png" sce_sys/icon0.png
cp -f "$LIVE/bg0.png" sce_sys/livearea/contents/bg0.png
cp -f "$LIVE/startup.png" sce_sys/livearea/contents/startup.png
echo '  copied'

echo '=== 3. verify on disk (exact copies?) ==='
for f in icon0.png livearea/contents/bg0.png livearea/contents/startup.png; do
  a=$(md5sum "sce_sys/$f" | cut -d' ' -f1)
  b=$(md5sum "$LIVE/${f##*/}" | cut -d' ' -f1)
  echo "  sce_sys/$f  $([ "$a" = "$b" ] && echo IDENTICAL || echo DIFFERS)"
done
echo
echo '=== 4. final sce_sys tree ==='
find sce_sys -type f | sort