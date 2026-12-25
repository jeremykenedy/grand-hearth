<p align="center">
  <a href="https://github.com/jeremykenedy/grand-hearth#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.31573ff00efd.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.6944d0aaa071.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.fd0b5fa78bac.svg"><img src="art/banner-light.902323c7132e.svg#gh-light-mode-only" alt="Grand Hearth" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/grand-hearth#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.4b122ad6cc2c.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.f5dde40f77a5.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.ffcbd5cd65e2.svg"><img src="art/banner-dark.e0d225e9e1f2.svg#gh-dark-mode-only" alt="Grand Hearth" width="800"></picture></a>
</p>

<p align="center">Five fireside scenes.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/grand-hearth/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/grand-hearth/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/grand-hearth/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/grand-hearth?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Grand Hearth 1.0.0](https://github.com/jeremykenedy/grand-hearth/releases/tag/v1.0.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Five fireside scenes on Fire TV](art/screenshots/preview-firetv.png)](docs/CONFIGURATION.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Scenes | Switch between Gothic, Castle, Marble, Linear and Campfire. | [Gallery](docs/CONFIGURATION.md) |
| Mantel | Choose one of five thicknesses for the four indoor scenes. | [Surrounds](docs/CONFIGURATION.md) |
| Fire | Set flame size, color, speed and room lighting. | [Controls](docs/CONFIGURATION.md) |
| Sound | Keep it silent or add quiet or full crackle. | [Settings](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/grand-hearth/releases/tag/v1.0.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Grand Hearth** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Grand Hearth active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `grand-hearth`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=grand-hearth --yes
firetv-set-screensaver --set=grand-hearth --yes
firetv-screensavers --uninstall=grand-hearth --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Grand Hearth, use the standalone installer above.

## Documentation

- [Controls and screenshots](docs/CONFIGURATION.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.0.0.md)

## License

The app uses the [Apache License 2.0](LICENSE). Fire footage by free video library is adapted under [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/). See [sources and changes](NOTICE).
