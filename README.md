# Android Lifecycle Demo

Simple Android app in Kotlin that demonstrates the full `Activity` lifecycle, including destruction and recreation.

## Features

- Logs lifecycle callbacks to screen and Logcat:
  - `onCreate`
  - `onStart`
  - `onResume`
  - `onPause`
  - `onStop`
  - `onRestart`
  - `onDestroy`
  - `onSaveInstanceState`
  - `onRestoreInstanceState`
- Shows current `instanceId` to make recreation visible.
- Includes buttons to:
  - manually call `recreate()`
  - clear event log

## Requirements

- Android Studio Iguana or newer
- JDK 17
- Android SDK (compile/target 34)

## Run

1. Open project in Android Studio.
2. Let Gradle sync complete.
3. Run on emulator or device.

## How to test lifecycle

1. Launch app and observe `onCreate -> onStart -> onResume`.
2. Press Home and return to app to observe background/foreground flow.
3. Rotate device (or press **Recreate Activity**) to observe destroy/recreate flow and state restoration.

## Project structure

- `app/src/main/java/com/example/lifecycle/MainActivity.kt`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/AndroidManifest.xml`

