# Recording Space — Android starter project

A minimal English-language Android Studio project (Kotlin, minSdk 26, targetSdk 34).

## Current starter features
- Simple home screen
- APK document picker
- Imported APK filename list
- Remove imported filename from the list
- Minimal launcher icon

## Important scope
This is a **starter UI/import project**, not a working Android virtualisation/container engine.
It does not install or execute imported APKs inside the app. Android does not provide a
public API that lets an ordinary app host arbitrary APKs as isolated guest applications.
A real container requires a maintained virtualisation framework and extensive Android-version
compatibility work.

This project intentionally does not remove `FLAG_SECURE`, spoof MediaDrm security levels,
alter secure MediaCodec output, or expose protected video to recording. Such behavior would
bypass content-protection controls.

## Build
1. Open this folder in Android Studio (Hedgehog or newer).
2. Use JDK 17.
3. Allow Gradle sync to complete.
4. Select the `app` run configuration and build a debug APK.

Command line:
```bash
./gradlew assembleDebug
```

The APK is normally created at:
`app/build/outputs/apk/debug/app-debug.apk`

## Test checklist
- [ ] Project opens and Gradle sync completes.
- [ ] App launches on Android 8.0+.
- [ ] Home screen labels are English.
- [ ] Add APK opens Android's document picker.
- [ ] Selecting an APK adds its filename to the list.
- [ ] Remove deletes the selected list entry.
- [ ] App does not claim that imported APKs are installed or running.
- [ ] Normal Android screen capture behavior remains unchanged.

## Next safe development stage
Add a MediaProjection-based recorder for ordinary, non-protected app content, with the
required foreground-service lifecycle and Android-version-specific permission handling.
Internal audio capture is subject to Android playback-capture policy and the source app's
allowance; it cannot be guaranteed for every app.


## GitHub Actions build
The included `.github/workflows/build.yml` builds the debug APK on push or manual
workflow dispatch and uploads it as a workflow artifact. It uses Gradle 8.9 and JDK 17,
so a Gradle wrapper is not required for this CI workflow.

## Compatibility code supplied separately
The Pine snippets that clear `FLAG_SECURE` and force MediaDrm/MediaCodec to a
non-secure path are intentionally not included or compiled. They alter third-party
apps' security protections and can expose protected content. The project remains
limited to ordinary APK selection UI; it is not yet a functioning BlackBox guest
runtime.
