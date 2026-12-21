# Project Name

<!-- Replace the title above with your app name. Optionally add one quiet badge line:
[![License](https://img.shields.io/github/license/ORG/REPO?style=flat-square)](LICENSE) -->

Short description of what this app does and who it is for.

## About

<!-- Describe the problem this app solves and the value it delivers. Up to one short line per bullet. -->

- **Capability** — a short, concrete description.
- **Capability** — a short, concrete description.
- **Who it's for** — the user this app serves.

## Tech Stack

- Kotlin + Jetpack Compose (Material 3), built with Android Gradle plugin 9
- AndroidX Compose BOM, Core KTX, Lifecycle, and Navigation Compose
- Node.js & pnpm for repository tooling (git hooks, formatter, linter, release)

## Prerequisites

- Android Studio with Android SDK 37 and JDK 17+ (to build the app)
- Node.js >= 24.11.0 & pnpm (git hooks and tooling)
- Git

## Quick Start

```bash
# Clone the repository
git clone <repository-url> my-android-app
cd my-android-app

# Install git hooks and tooling
pnpm install

# Check formatting and linting
pnpm run formatter:check
pnpm run lint
```

Open the project in Android Studio and run the `app` configuration, or build from the command line with `./gradlew assembleDebug`.

## Build Variants

`app/build.gradle.kts` defines three build types. Each variant's API endpoint is emitted as a `BuildConfig` field, read via `BuildConfig.API_BASE_URL`.

| Variant   | Application ID             | `API_BASE_URL`                | Notes                                  |
| --------- | -------------------------- | ----------------------------- | -------------------------------------- |
| `debug`   | `com.iqkv.appname`         | `https://api.dev.example.com` | Development builds                     |
| `staging` | `com.iqkv.appname.staging` | `https://api.dev.example.com` | Debug copy with its own application ID |
| `release` | `com.iqkv.appname`         | `https://api.example.com`     | Minified and resource-shrunk           |

Build one explicitly, for example `./gradlew assembleStaging`.

## Project Structure

```
.
├── app/                # Jetpack Compose app module (Kotlin source + resources)
├── docs/               # API / architecture / deployment documentation stubs
├── gradle/             # Version catalog (libs.versions.toml) and wrapper
├── AGENTS.md           # Working agreement and quality gates
└── package.json        # Repository tooling and scripts
```

## Documentation

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)

## Contributing

Please read our [Contributing Guidelines](.github/CONTRIBUTING.md) and [Code of Conduct](.github/CODE_OF_CONDUCT.md).

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
