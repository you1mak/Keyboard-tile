# Input Switcher

A minimal Android app that adds a Quick Settings tile to open Android's built-in input-method picker.

## Requirements
- Android 12 (API 31) or newer
- JDK 17
- Android SDK Platform 36

## Build
Open this folder in Android Studio and build the `app` debug variant.

## Add the tile
1. Install the app.
2. Open Quick Settings and enter Edit.
3. Find **Input method** under available tiles and drag it into the panel.
4. Tap the tile to open Android's input-method picker.

## Notes
- No launcher activity or launcher icon is included.
- No permissions beyond the system-protected Quick Settings tile binding permission are requested.
- No network, storage, accessibility, or root access is used.
- The tile uses the platform `InputMethodManager.showInputMethodPicker()` API.
