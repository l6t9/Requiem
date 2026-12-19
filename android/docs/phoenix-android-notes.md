# Phoenix Android artifact notes

These notes come from REA inspection of `/tmp/opencode/phoenix.apk` (SHA-256 `f5b222e8d5a9535fa68a9df2ad3a9cd04cf5902078706a10a7a98fdc693c5af2`), obtained through the DiscordPhoenixPatcher script. The APK was not executed. JADX was configured with the verified `jadx-headless-mcp` 0.8.0 JAR.

Evidence IDs from the session:

- Package summary: `ev_27813867e713b9f38b31136912427d5e16a242249a17a83524201025cfc2e8c7`
- Class search example: `ev_2a604cc6e8571634b8686aeb9296ac45ffd8992d698d370f2c0139b4f3ba4759`

## Observations

- Package `com.discord.phoenix`, version `360.8 - Alpha` (code `360208`), min SDK 24, target SDK 36.
- 19,060 classes and 11,827 resources.
- The app is a React Native shell: `com.facebook.react.bridge.ReactContext`, `com.swmansion.rnscreens.*`, and generated native module specs are present. Only two classes contain `Compose` in their names, and they belong to Rive semantics, not the app UI.
- Native views are used for high-cost chat surfaces:
  - `com.discord.chat.presentation.message.MessageView` binds a message plus message context/event callbacks, exposes swipe-to-reply/edit, reply preview, and spine origin view.
  - `com.discord.chat.presentation.message.view.MessageContentView` handles rich text spans and Drawee-backed images.
  - `com.discord.channel_spine.ChannelSpineView` has custom `onMeasure`/`onDraw` behavior.
- Theme state lives in a native bridge module:
  - `com.discord.theme.ThemeModule.updateTheme(String)` maps a theme name to a palette and applies it on the UI thread.
  - `setVisualRefreshEnabled(boolean)` clears a cached map.
  - This supports a centralized, observable token design rather than scattering raw colors through views.

## How this shaped the Compose app

- Reuse the *component boundaries*: guild rail, channel list, header, message rows, composer, user panel, and mobile tab bar are separate composables.
- Keep tokens centralized in `RequiemTheme.Colors`, matching Requiem's CSS token names and exact dark values.
- Keep message rows cheap: keyed `LazyColumn` items, no broad recomposition scopes.
- Do not copy Phoenix source. The implementation here is original Compose code written from the observed architecture and Requiem's own token definitions.

## Limitations

Static decompilation does not prove runtime behavior. The APK was not launched, and no account or network flow was exercised. Theme token names and values should be rechecked against current Requiem sources before a release.
