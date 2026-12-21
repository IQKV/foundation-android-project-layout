# Android App Project Layout

[![License](https://img.shields.io/github/license/IQKV/foundation-android-project-layout?style=flat-square)](LICENSE)

GitHub template for bootstrapping Android app repositories on the iQ Key Value platform. Provides the standard repository layout — docs skeleton, GitHub community health files, CI workflows, git hooks, and a dev container — plus a minimal, fully native Kotlin/Jetpack Compose app module to build on.

## About

This template gives you a production-ready starting point for a new Android repository:

- **Documentation skeleton** — `docs/api`, `docs/architecture`, and `docs/deployment` stubs to fill in as the app grows
- **GitHub community health files** — code of conduct, contributing, security, support, issue templates, PR template, CODEOWNERS, and issue labels
- **CI workflows** — commit-message and PR-title checks, an Android build pipeline (ktlint, Android lint, unit tests, `assembleDebug`), plus a Node.js pipeline for the repository tooling
- **Git hooks** — Husky + lint-staged run the formatter and linter on every commit, and commitlint enforces Conventional Commits
- **Dev container** — a ready `.devcontainer` for a consistent development environment
- **Release tooling** — `release-it` with the conventional-changelog plugin
- **Agent guidance** — `AGENTS.md` describing the working agreement and quality gates

The template ships a **minimal Jetpack Compose app** (`app/`) — an `AppNameApplication` process entry point and a `MainActivity` that hosts a thin `AppNavHost` navigation graph (`ui/`) with a `ui/home` screen, Material 3 theming (`ui/theme`) with dynamic color, and an edge-to-edge layout — as the starting point to build on.

## Template Usage

1. Click **[Use this template](https://github.com/IQKV/foundation-android-project-layout/generate)** to create your repository
2. Run through [scaffolding.md](scaffolding.md) to replace the `foundation-android-project-layout` / `@iqkv/foundation-android-project-layout` tokens
3. Rename the `com.iqkv.appname` namespace/application ID and the `AppName` theme
4. Rewrite this `README.md` — use [README.template.md](README.template.md) as the target structure
5. Delete `scaffolding.md` when you are done

## Tech Stack

- Kotlin + Jetpack Compose (Material 3), built with Android Gradle plugin 9
- AndroidX Compose BOM, Core KTX, Lifecycle, and Navigation Compose
- Node.js >= 24.11.0 & pnpm (repository tooling: git hooks, formatter, linter, release)
- Husky + lint-staged for git hooks
- Commitlint (Conventional Commits) + Commitizen
- oxfmt + Stylelint for formatting and linting
- release-it + conventional-changelog for releases
- GitHub Actions for CI

## Prerequisites

- Android Studio with Android SDK 37 and JDK 17+ (to build the app)
- Node.js >= 24.11.0 & pnpm (git hooks and tooling)
- Git

## Quick Start

```bash
# Clone the repository (or create one from the template)
git clone https://github.com/IQKV/foundation-android-project-layout.git my-android-app
cd my-android-app

# Install git hooks and tooling
pnpm install

# Check formatting and linting
pnpm run formatter:check
pnpm run lint
```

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
├── .devcontainer/      # Dev container definition
├── .github/            # Workflows, community health files, issue/PR templates
├── .husky/             # Git hooks
├── app/                # Jetpack Compose app module (Kotlin source + resources)
├── docs/               # API / architecture / deployment documentation stubs
├── gradle/             # Version catalog (libs.versions.toml) and wrapper
├── AGENTS.md           # Working agreement and quality gates
├── scaffolding.md      # Token map for instantiating the template
└── package.json        # Repository tooling and scripts
```

## Documentation

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)

## Branch Strategy

> **Template note:** This is the default strategy shipped with the template. Replace it with whatever model fits your team (Gitflow, GitHub Flow, environment branches, etc.) — update branch names, CI triggers, and protection rules to match.

This template uses **scaled trunk-based development**:

- `dev` is the trunk — always stable and deployable
- Short-lived feature/bugfix branches merge into `dev` via pull request
- Releases are cut from `dev` as annotated tags (`v1.2.0`) — no separate release branch

```
dev  ← trunk
├── feature/*
├── bugfix/*
├── improvement/*
├── hotfix/*
└── rfc/*
```

## Contributing

Please read our [Contributing Guidelines](.github/CONTRIBUTING.md) and [Code of Conduct](.github/CODE_OF_CONDUCT.md).

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
