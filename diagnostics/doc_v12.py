from pathlib import Path
p=Path('PROJECT_STATUS.md');p.write_text('''# v12 fixed joystick geometry — November 27, 2026

User confirms v11 controls work; backward movement is biased/near-neutral.
Latest pull: diagnostics/v6-live-20261127-215408, scale=1 and finite engine/UI
coordinates. Newest global dump is still unrelated infinity_blade_probe.

Disassembly of StateGame::updateControls calls getTouchAsPad (fixed pads), not
getTouchAsDynamicPad. Env centers use virtualStickSize/2 from the bottom edge.
The shim's guessed centers (240,400)/(720,400) were therefore incorrect.
v12 resolves getVirtualStickSize by symbol, using its Android base AAPCS float
return ABI. On the engine thread before exposing events, map synthetic IDs 0/1
around the real centers: x=int(radius) or int(960-radius), y=543-int(radius).
Radius is half the engine's current virtual stick size, including UI scaling.
Normalize negative/positive travel by 128/127, remove the radial dead zone,
and cap diagonal travel to the radius. Physical touch coordinates are unchanged.
The producer still stores raw synthetic coordinates; only consumed events map.

Tests cover both centers, all four full directions, partial backward speed,
diagonal radius and untouched physical input; input/scale regressions pass.
Build tag v12-stick-centers. Hardware verification remains pending.

---

'''+p.read_text())
p=Path('PROJECT_HANDOFF.txt');p.write_text('''LATEST: v12-stick-centers uses the engine virtual-stick size and fixed pad
centers instead of guessed synthetic centers. v11 input-scale repair confirmed
working by user; v12 backward/analog movement needs hardware confirmation.

'''+p.read_text())
