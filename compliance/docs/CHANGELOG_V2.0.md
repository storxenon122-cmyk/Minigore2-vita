# Minigore 2: Zombies for PS Vita — v2.0

Changes since v1.7.

- Gameplay can reach 60 FPS at native 960×544 with 2× multisample antialiasing. Reduced unnecessary polling and improved frame pacing. When rendering slows in a busy fight, the game can catch up on simulation steps so movement and combat keep their intended pace.
- Startup reads assets more directly and avoids reading and checking the entire engine twice. Launch time still varies with storage and launch conditions.
- Restored music playback, corrected playback speed and pitch, and improved looping through menus, gameplay and shops. Audio queue and stream fixes address tapping, stuttering and instability when tracks change.
- Improved simultaneous dual-stick movement and shooting, physical touchscreen input, and switching between the two. Menu navigation and analog recovery after pausing are more reliable.
- Fixed a file-descriptor compatibility issue, reduced memory overhead on small allocations, and improved cleanup during audio and shop transitions. Save persistence after death and after exiting mid-fight was tested during development.
- Fixed a startup graphics warning caused by three unsupported OpenGL settings.

Tested on a Japanese PS Vita 1000 at 500 MHz CPU, 111 MHz GPU and 166 MHz XBAR. Heavy combat can still reduce frame rate.
