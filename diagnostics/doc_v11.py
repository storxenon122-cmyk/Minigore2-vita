from pathlib import Path
p=Path('PROJECT_STATUS.md');p.write_text('''# v11 platform input scale correction — November 27, 2026

Tag: v11-input-coordinate-scale. v10 hardware logs proved scale=(inf,inf)
and saturated INT_MAX coordinates at engine enqueue, processing and UI.
Vita input is already converted to 960x544 pixels; vitaGL uses that same fixed
framebuffer, and the window shim ignores Android buffer resizing requests.
Set the symbol-resolved native-to-buffer ratio to (1,1) on the engine thread
BEFORE returning each input event. This repairs the transform before the
Android handler multiplies and converts coordinates. Do not try to recover
coordinates after saturation. Log the previous ratio when corrected.

This is an explicit Vita platform mapping; the original Android dimension
initialization fault remains unexplained. No hardcoded symbol addresses.
Tests cover infinity, NaN, zero/stale ratios, exact sample pixel coordinates,
null binding, and normalization before event exposure. Input/looper regression
tests passed. Hardware confirmation of controls remains pending.

---

'''+p.read_text())
p=Path('PROJECT_HANDOFF.txt');p.write_text('''LATEST UPDATE: v11-input-coordinate-scale
Vita platform input transform explicitly normalized to (1,1) before events
reach the Android handler, matching the fixed 960x544 coordinate/framebuffer
spaces. Addresses resolved by symbol. test_input_scale.py covers the observed
infinite scale. Hardware verification pending. Historical v10 findings follow.

'''+p.read_text())
