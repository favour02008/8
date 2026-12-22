# Cast Two — Native Android project

This repository now contains a native Android Studio / Codemagic project (not the web preview).

## Build
- Android Gradle Plugin 8.7.3
- JDK 17
- compileSdk 35
- minSdk 23
- Application ID: com.favour.casttwo

## Current native features
- Native Android casting-settings launcher for wireless display / Miracast where the device exposes it.
- Media file picker and Android share-sheet handoff to compatible TV receiver apps.
- Dark Cast Two interface.

## Important compatibility note
Live mirroring with sound is delegated to Android's system casting implementation. It only works when the phone exposes a compatible wireless-display feature and the TV supports the same protocol. This project does not implement a proprietary Miracast sender or DLNA media renderer itself, and cannot guarantee that every Android device can mirror to an LG TV. Test on the target phone and 2016 LG TV before treating this as complete.

## Codemagic
Use a standard Android Gradle workflow with JDK 17 and build `:app:assembleDebug` (or `:app:assembleRelease` for a signed release).
