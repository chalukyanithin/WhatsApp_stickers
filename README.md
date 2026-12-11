# Sticker Studio (prototype)
Native Android Java app, API 30+, offline. This is uncompiled source, not a verified APK.

## Build without Android Studio
1. Create a new GitHub repository. Extract this ZIP and upload the contents (including the hidden `.github/workflows/build.yml` directory) to the repository root. A Git client is recommended so hidden files are included.
2. Open Actions > Build APK > Run workflow (or push a commit). Approve Actions if prompted.
3. Once the build succeeds, open the run, download StickerStudio-APK from Artifacts, unzip it and install app-debug.apk on your Android device.

Local alternative: install JDK 17, Android SDK 35 and Gradle 8.9; run `gradle :app:assembleDebug`.

## Use
Choose image or video. Drag media and pinch to crop; video start/end sliders trim up to 10 seconds. Add one outlined text overlay; choose size/color and toggle Move text to reposition it. Save; create at least three stickers of each type before adding its pack to WhatsApp. The app has two fixed packs with up to 30 stickers each.

## Limitations
No build or device test was possible in the authoring environment. Animated WebP muxing and WhatsApp import need device testing. Video preview uses sampled frames, not continuous playback. No thumbnail timeline, background removal, multiple text overlays, saved editable projects, custom packs, rotation or standalone WebP sharing. Uses native Java Views instead of Kotlin/Compose to minimize dependencies. Very long or complex clips may fail the size limit. The CI build produces a debug-signed APK, not a release-signed app.
