<p align="center">
  <img src="baner.png" alt="Project Banner" width="100%">
</p>

# Hoverfly Guide

An offline educational Android app covering 88 Syrphidae genera with photos and morphological notes in English and Bulgarian.

## Key Highlights
- **88 species profiles** with embedded illustrations
- **Offline functionality** requiring no internet access
- **Dual-language UI** supporting English and Bulgarian
- **Splash screen** added in v1.2

## Language Support
The interface detects your phone's system language automatically upon first launch, using Bulgarian when active and English otherwise. You can also toggle languages inside the app menu if supported by your build.

## Setup
1. Visit the [Releases page](https://github.com) to grab the latest APK (v1.2).
2. Enable installation from unknown sources on your Android device and run the installer.
3. For automatic updates, paste `https://github.com` into [Obtainium](https://github.com).

## System Needs
- Android OS (check `minSdk` in `build.gradle` for the exact version)
- Permission to install from unknown sources (first installation only)

## Source & Build
Clone the code and compile locally using Gradle:
```bash
git clone https://github.com
cd sirfidi-net
./gradlew assembleDebug
```
Automated builds run via GitHub Actions whenever a new tag is pushed.

## Privacy & License
Review [PRIVACY.md](PRIVACY.md) for data practices.

[![License: CC BY-SA 4.0](https://shields.io)](https://creativecommons.org)

This project and its educational content are licensed under the **Creative Commons Attribution-ShareAlike 4.0 International License** — see the [LICENSE](LICENSE) file for details.
