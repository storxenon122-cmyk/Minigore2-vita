# Known issues in v2.0

| What you may see | Current status |
|---|---|
| Loading screen at launch | Recent startup measurements are roughly 46–52 seconds to the first input-pumped loop. The menu can become usable at a different time. |
| Delay returning from the shop to gameplay | Reinitializing gameplay has taken about 5.6–7.1 seconds in recorded callbacks. |
| Movement stops while an achievement is displayed | Movement may be unavailable until the notification closes. |
| Frame-rate drops in heavy combat | Large waves and explosive effects can reduce rendering speed. The port targets up to 60 FPS. |

The first three issues are accepted for this release. Future work will measure shop reinitialization by subsystem, profile startup while preserving audio and graphics quality, and investigate the achievement state's input rules.

One earlier development build had an isolated input failure. Its cause is unresolved, and subsequent reported tests did not reproduce it. Coverage is for the tested Japanese PS Vita 1000 configuration. Stock clocks, Vita 2000 and PSTV have no equivalent release test here. Extreme sustained load can exceed the simulation catch-up limit; the final hardware reports did not identify a gameplay-speed defect.
