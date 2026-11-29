#!/usr/bin/env python3
"""Audio-path analysis of a Minigore 2 Vita log."""
import re
import sys
from collections import Counter

PATH = sys.argv[1] if len(sys.argv) > 1 else "/mnt/c/Users/fjisjigi/Downloads/log.txt"
lines = open(PATH, encoding="utf-8", errors="replace").read().splitlines()
print("total lines: %d" % len(lines))

def show(pattern, label, limit=40):
    hits = [(i, l) for i, l in enumerate(lines) if re.search(pattern, l)]
    print("\n--- %s: %d hits ---" % (label, len(hits)))
    for i, l in hits[:limit]:
        print("%6d  %s" % (i + 1, l))
    if len(hits) > limit:
        print("   ... (%d more)" % (len(hits) - limit))
    return hits

# every distinct message tag, for a quick map of the log's shape
tags = Counter()
for l in lines:
    m = re.search(r"\[([A-Z0-9 ]+)\]", l)
    if m:
        tags[m.group(1)] += 1
print("\n--- message tags ---")
for t, n in tags.most_common(30):
    print("  %-14s %d" % (t, n))

a = show(r"\[AUDIO\]", "[AUDIO] lines")
show(r"slCreateEngine|48 kHz|mixer started|port open", "engine/mixer start")
show(r"audio blocks|blocks=", "[PROGRESS] audio")
show(r"ASSET.*\.ogg", "ogg asset opens", 25)
show(r"PCM player", "PCM player creation")
show(r"unsupported source locator", "rejected SL sources")
show(r"CreateAudioPlayer rejected", "player rejections")
show(r"Enqueue|BUFFER_INSUFFICIENT|RESOURCE_ERROR", "enqueue/resource")

# where does the timeline sit at the end?
print("\n--- last 30 lines ---")
for i, l in enumerate(lines[-30:], start=len(lines) - 29):
    print("%6d  %s" % (i, l))