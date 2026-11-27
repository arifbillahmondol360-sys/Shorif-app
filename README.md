# Simple Calculator (Android)

A minimal, dark-themed Android calculator app built with Kotlin and Material Components.

## Features
- Basic arithmetic (`+`, `-`, `×`, `÷`)
- Percentage (`%`), decimal input (`.`), backspace (`⌫`), and clear (`C`)
- Division-by-zero protection

## Build APK
### Option 1: GitHub Actions
Push this repository to GitHub and run the **Build Android APK** workflow (`.github/workflows/build-apk.yml`) to download `SimpleCalculator-debug.apk`.

### Option 2: Android Studio / Gradle
Open the project in Android Studio and run **Build > Build Bundle(s) / APK(s) > Build APK(s)**, or run:
```bash
gradle assembleDebug
```
