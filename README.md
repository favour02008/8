# Cast Two

Simple native Android casting app. Built by Favour.

## Features
- Automatically scans the local Wi-Fi network for compatible DLNA/UPnP TVs when the app opens.
- Scan TVs again at any time.
- Select a detected TV.
- Cast a video from the phone or enter a direct video URL.
- Play, pause and stop controls.
- Screen mirroring shortcut to Android's built-in wireless-display chooser.

## Screen mirroring limitation
Android controls Miracast / Wi-Fi Display discovery and pairing. Cast Two can open Android's wireless-display chooser, but Android does not provide a supported public API for a third-party app to silently connect to an arbitrary TV or bypass the system connection flow. Screen mirroring with sound depends on the phone supporting Miracast sender mode and the TV supporting the same protocol. The app does not use a TV browser for mirroring.

## Build
Use Java 17 and the included CodeMagic workflow (Mac mini M2). Build with `./gradlew clean assembleDebug`.
