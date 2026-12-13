## 📜 Architecture Overview

Describe how the app is structured: the layers, modules, and how data flows
between them.

### Layers

> The app starts with presentation only. Add domain and data layers here as they appear.

Source packages live under `app/src/main/java/com/iqkv/appname/`:

```
com/iqkv/appname/
├── AppNameApplication.kt  # Application subclass, Android process entry point
├── MainActivity.kt        # Activity entry point: edge-to-edge + AppNameTheme + AppNavHost
└── ui/
    ├── AppNavHost.kt      # NavHost with the "home" start destination
    ├── theme/             # Material 3 theme (Theme.kt)
    └── home/              # Home screen composable (HomeScreen.kt)
```

### Configuration

Build types are declared in `app/build.gradle.kts`:

- `debug` — development, `API_BASE_URL` = `https://api.dev.example.com`
- `staging` — `initWith(debug)` plus the `.staging` application ID suffix
- `release` — minified and resource-shrunk, `API_BASE_URL` = `https://api.example.com`

Per-variant values go through `buildConfigField` (`buildConfig = true` in
`buildFeatures`) and are read as `BuildConfig.API_BASE_URL`.

### Data flow

Describe how a user action travels through the app.

### Testing

Describe the testing strategy and where tests live.

### Extending

Add a screen as `ui/<feature>/<Feature>Screen.kt` with a `@Preview`, then register it in
`ui/AppNavHost.kt`. Shared helpers go in a `core/` package.
