# Redmi Buds Control

Android companion app prototype for Redmi Buds 8 Lite.

## Current milestone
- Kotlin + Jetpack Compose application shell.
- Jetpack Glance home-screen widget shell.
- Android Bluetooth permissions declared.
- Cloud GitHub Actions workflow builds a debug APK.

## Important
The current build is a UI/developer preview. Bluetooth transport, device authentication, protocol parsing, ANC writes, gesture writes, and live widget data are not implemented yet. Do not treat placeholder controls as operational.

## Build
GitHub Actions > Build Android APK > Run workflow. Download the RedmiBudsControl-debug artifact from the completed workflow run.

## Protocol research
The community protocol research identifies RFCOMM service UUID:
0000fd2d-0000-1000-8000-00805f9b34fb

All command framing and supported values must be verified against the actual Redmi Buds 8 Lite firmware before sending write commands.
