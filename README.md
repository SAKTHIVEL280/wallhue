<div align="center">

# Wallhue

**Material You wallpaper colors for Google apps on Samsung One UI**

[![Download APK](https://img.shields.io/github/v/release/SAKTHIVEL280/wallhue?label=Download%20APK&style=for-the-badge&color=2e7d6b)](https://github.com/SAKTHIVEL280/wallhue/releases/latest)
![Android 14+](https://img.shields.io/badge/Android-14%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![No root](https://img.shields.io/badge/No-root-555?style=for-the-badge)
![License MIT](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

![Wallhue](docs/banner.png)

</div>


**Pick a wallpaper for its colors, then apply colors alone or change the wallpaper too. Google / stock Android apps follow its Material You colors.**
No root. Nothing running in the background. Works on Samsung Galaxy phones with One UI (Android 14+).

Wallhue is a free, open-source alternative to always-on color tools: it extracts the best seed colors from your chosen image and hands them to Android's Material You (Monet) engine only when you tap Apply. Changing your wallpaper is optional.

## Screenshots

| Pick a wallpaper | Choose a color | See the palette | Applied |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/1-home.png" width="200"> | <img src="docs/screenshots/2-picked.png" width="200"> | <img src="docs/screenshots/4-teal.png" width="200"> | <img src="docs/screenshots/6-applied.png" width="200"> |

| Expressive loading | One-time setup info | Safe reset |
|:---:|:---:|:---:|
| <img src="docs/screenshots/5-applying.png" width="200"> | <img src="docs/screenshots/7-info.png" width="200"> | <img src="docs/screenshots/8-reset.png" width="200"> |

## Features
- 🎨 **Wallpaper-based Material You colors** for Google apps (Messages, Phone, Clock, Photos, Gboard…)
- 🎨 Apply **colors only**, keeping both current wallpapers unchanged
- 🖼️ Set the wallpaper on **home, lock, or both** from the same screen
- 🎯 Choose from up to **4 seed colors** extracted from your wallpaper (Material Color Utilities)
- ↩️ **One-tap reset** restores your original system colors exactly
- 🔋 **Zero background usage**: no service, no listener, no battery drain
- ✨ Built with **Material 3 Expressive**: expressive motion, shape morphing, loading indicator
- 🔓 **No root**: one-time permission grant via [Shizuku](https://shizuku.rikka.app/) or adb, and it survives reboots

## Install
1. Download the latest APK from [Releases](https://github.com/SAKTHIVEL280/wallhue/releases).
2. Open Wallhue and tap **Setup needed**, then grant the permission once:
   - **With Shizuku:** start Shizuku, then tap *Grant with Shizuku*, or
   - **With a computer:** `adb shell pm grant dev.fl3xy.wallhue android.permission.WRITE_SECURE_SETTINGS`
3. Pick a wallpaper as the color source, choose a seed color, and select **Colors only** to keep your current wallpapers, or **Wallpaper & colors** and a Home/Lock/Both target. Tap the corresponding Apply button.

## How it works
Wallhue quantizes the wallpaper (Celebi quantizer + Score from Material Color Utilities), and writes the chosen
seed to Android's `theme_customization_overlay_packages` setting. The system's own Monet engine then generates
the full tonal palette. That's the same mechanism the stock wallpaper picker uses. Reset restores the previous value.

## Requirements
- Android 14 or newer (tested on Samsung Galaxy S25, One UI on Android 17)
- Shizuku **or** adb, once

## Build
```
./gradlew assembleRelease
```

## License
MIT

---
Keywords: Material You, Monet, dynamic color, wallpaper colors, One UI, Samsung, Pixel colors, Android 17, no root, Shizuku, ColorBlendr alternative, theming
