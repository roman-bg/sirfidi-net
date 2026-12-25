<p align="center">
  <img src="baner.png" alt="Atlas of Hoverflies Banner" width="100%">
</p>

# Atlas of Hoverflies

**Atlas of Hoverflies** is an illustrated educational atlas of hoverfly genera (Diptera: Syrphidae) for Android. The app provides offline access to 88 embedded images and 88 genus information entries, with detailed morphological descriptions and a bilingual interface (English and Bulgarian).

## Features

- **88 embedded hoverfly images**
- **88 genus information entries**
- **Detailed morphological descriptions**
- **Offline access** — no internet connection required
- **Bilingual interface**: English and Bulgarian
- **Automatic language selection** based on the device language
- **Full-screen splash screen** (introduced in version 1.2)

## Multilingual Interface

The app ships with two complete interface languages: **English** and **Bulgarian**. On first launch, it automatically selects the language that matches your device's system language. If your device is set to Bulgarian, the interface appears in Bulgarian; otherwise it defaults to English.

The language can be changed manually at any time from the app's settings, so you can switch between English and Bulgarian regardless of your device language.

## Installation

### Option 1: Direct APK download

1. Open the releases page: **https://github.com/roman-bg/sirfidi-net/releases**
2. Download the latest `.apk` file (version 1.2).
3. On your device, allow installation from unknown sources and install the APK.

### Option 2: Automatic updates with Obtainium (recommended)

[Obtainium](https://github.com/ImranR98/Obtainium) tracks GitHub Releases and installs new versions automatically.

1. Install Obtainium (from its GitHub Releases or from F-Droid).
2. Open Obtainium → **Add App**.
3. Enter the repository URL:
   ```
   https://github.com/roman-bg/sirfidi-net
   ```
4. Tap **Add** — Obtainium will find the latest Release and offer to install it.

Future updates will be detected automatically. The APK signature must match the originally installed one for an update to install.

## Requirements

- Android *(fill in the minimum version from `build.gradle` → `minSdk`)*
- Permission to install from unknown sources (first installation only)

## Privacy

See [PRIVACY.md](PRIVACY.md) for details on data handling.

## Development and Building

The repository uses Gradle and GitHub Actions.

```bash
git clone https://github.com/roman-bg/sirfidi-net.git
cd sirfidi-net
./gradlew assembleDebug
```

Builds run automatically on tag push via `.github/workflows/build-apk.yml`, and the result is uploaded to GitHub Releases.

## Project Structure

| Path | Description |
|------|-------------|
| `app/` | Android app source code (Java) |
| `translations/` | Translation files |
| `.github/workflows/` | CI configuration for automatic APK builds |
| `build.gradle`, `settings.gradle`, `gradle.properties` | Gradle configuration |
| `PRIVACY.md` | Privacy policy |
| `README_BG.md` | Bulgarian description |

## Versions

| Version | Description |
|---------|-------------|
| **1.2** | Updated release: 88 images, 88 entries, detailed morphological descriptions, offline access, bilingual interface (EN/BG), automatic language selection, full-screen splash screen |
| **1.0** | First public release: 88 images, 88 entries, detailed morphological descriptions, offline access, English interface |

## Contributing

Contributions are welcome. For translations, see `translations/TRANSLATING.txt`. For code changes, open an issue or pull request.

## License

*(fill in the license — e.g. MIT, GPL-3.0; if there is no LICENSE file, add one)*

---

**Notes:**
- Fill in the minimum Android version from `build.gradle` (`minSdk`) and the license.
- The "Multilingual Interface" section describes the bilingual EN/BG interface, automatic language selection, and manual switching. If manual switching is not actually implemented in the app, remove that sentence.
