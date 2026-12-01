# This is my Turmite. There are many like it, but this one is mine.

This version of Langton's Ant runs multiple ant variants (turmites) at different speeds in a shared universe. 
Designed as a graphical toy for Linux, ported to Android (TV, Tablet, Phone) as a functional screensaver, and ESP32 as a thing you would hang on the wall.
Some HTML tools are included to facilitate creating/testing new turmites. 

# Turmite Universe

An academic art piece exploring cellular automata, multithreading, and mutation. 
Concurrent turmites draw on a shared six-color canvas. The implementation combines weighted scheduling, optional collision-driven rule mutation (`--collision-mutation`), batched execution, and constant-time collision lookup. Simulation runs independently of display refresh.

## Run

Requires a C17 compiler, make, pkg-config, pthreads, SDL2, and libpng development files.

```sh
make
./turmite
./turmite --fullscreen-all
./turmite --help
```

Default: one 1200 × 800 window on display 0, HUD hidden. **Esc** closes a window.

| Option | Function |
| --- | --- |
| `-W`, `-F`, `-A` | Windowed, selected-display fullscreen, all-display fullscreen |
| `-p N` | Select display for single-window modes |
| `-u` | Show HUD |
| `-c N`, `--cell-size N` | Pixels per cell (1–10); preserves window dimensions |
| `--ants N`, `--workers N` | Population per universe; process-wide workers |
| `--quantum N`, `--min-service N` | Execution batch limits |
| `-v N` | Token refill divisor |
| `--minutes N` | Universe restart interval |

[Options and controls](docs/RUNNING.md) · [Technical documentation](docs/README.md) · [Rule lab](rule-lab.html) ([guide](docs/RULE_LAB.md))
[Video Example](https://www.youtube.com/watch?v=GZKU-f88IsI)
