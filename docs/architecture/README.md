## 📜 Architecture Overview

Describe how the app is structured: the layers, modules, and how data flows
between them.

### Layers

> The app starts with presentation only. Add domain and data layers here as they appear.

Source packages live under `app/src/main/java/com/iqkv/appname/`:

```
com/iqkv/appname/
├── MainActivity.kt      # Activity entry point: edge-to-edge + AppNameTheme + AppNavHost
└── ui/
    ├── AppNavHost.kt    # NavHost with the "home" start destination
    ├── theme/           # Material 3 theme (Theme.kt)
    └── home/            # Home screen composable (HomeScreen.kt)
```

### Data flow

Describe how a user action travels through the app.

### Testing

Describe the testing strategy and where tests live.

### Extending

Add a screen as `ui/<feature>/<Feature>Screen.kt` with a `@Preview`, then register it in
`ui/AppNavHost.kt`. Shared helpers go in a `core/` package.
