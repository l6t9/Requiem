# Requiem Android

A native Jetpack Compose Android app inside the Requiem fork. It is intentionally separate from the Rust/Skia desktop client at the repository root.

This is a UI-prototype shell, not a drop-in copy of Lampcord or Discord Phoenix:

- Requiem supplies the visual tokens and desktop component language.
- Lampcord supplies client/domain knowledge (gateway, REST shape, unread model) as a reference, not copied UI code.
- Discord Phoenix is used only as shipped-artifact evidence for component boundaries and Android integration patterns. See [docs/phoenix-android-notes.md](docs/phoenix-android-notes.md).

## Build

```sh
cd android
# local.properties is gitignored. Point it at your Android SDK:
printf 'sdk.dir=%s\n' "$ANDROID_HOME" > local.properties
./gradlew :app:assembleDebug
```

APK output: `android/app/build/outputs/apk/debug/app-debug.apk`.

## What is implemented

- Requiem dark theme tokens transcribed from `crates/requiem-core/src/ui/themes.css`.
- Guild rail with selection, unread, and mention indicators.
- Channel list with text/voice/category rows and user panel.
- Chat header, message list with grouped rows and reactions, and composer.
- Compact phone layout with back navigation and a mobile tab bar; wide layout shows all three panes.

## Deliberately out of scope for this first pass

- Authentication, Discord REST/gateway connection, persistence, push notifications.
- Voice, media, emoji/sticker pickers, and attachment handling.
- iOS (requires macOS/Xcode; not part of this pass).
