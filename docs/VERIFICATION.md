# Grand Hearth 1.1.0 verification

The signed 1.1.0/code 2 build compiled locally with the existing production certificate. Settings and installer host gates pass with their required 100% line and branch coverage. The shader also compiles in a macOS development renderer, which is separate from the native gate.

On the Google TV API 34 emulator, the signed package opens Settings and Preview. Two native captures show different flame states while Preview remains focused. Additional native captures show distinct Slim, Grand and None mantel widths, the brick firebox interior and the modern wide scene. A retest verifies the campfire with its original lake and mountain background sampled across the full frame. The refreshed [gallery](SCREENSHOTS.md) uses these captures. No physical device, long session, thermal or frame timing claim is made for this version.

## Earlier release evidence

# Grand Hearth 1.0.0 checks

| Device | Result |
| --- | --- |
| Physical Fire TV AFTDEC012E, API 30 | Preview rendered and exited. The original screensaver and timers remained in place. |
| Physical Fire TV AFTALMO, API 28 | Preview rendered and exited. The active screensaver and timers stayed unchanged. |
| Google TV API 34 emulator | Select opened Preview. Back returned to settings. Automatic idle started the dream and Select ended it. |

The physical display capture is 1920x1080. The thumbnail uses an earlier preview with the default settings. Eight short SurfaceFlinger samples on the two Fire TVs measured 29.76 to 30.24 frames per second. The signed build produced 603 frames over a 20-second recording on the AFTDEC012E. The central fire showed motion across 581 frames after filtering near duplicates. These samples do not establish sustained performance, thermal behavior or 4K output.

The [thumbnail source](../art/screenshots/preview-source-firetv.png) is an unedited Fire TV capture before packaging. The [gallery](CONFIGURATION.md) shows the signed release. Settings resolver and installer tests passed their full line and branch coverage gates.

Physical Fire OS automatic idle, reboot persistence and other models remain unverified. Volunteers with other devices can report the model, OS and observed behavior on [GitHub](https://github.com/jeremykenedy/grand-hearth/issues).
