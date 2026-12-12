# Android App Project Layout 🚀

GitHub template for bootstrapping Android app repositories on the iQ Key Value platform. Provides the standard repository layout — docs skeleton, GitHub community health files, CI workflows, git hooks, and a dev container — with no app source, so you can drop in your Android Studio project and start building.

## About

This template gives you a production-ready starting point for a new Android repository:

- **Documentation skeleton** — `docs/api`, `docs/architecture`, and `docs/deployment` stubs to fill in as the app grows
- **GitHub community health files** — code of conduct, contributing, security, support, issue templates, PR template, CODEOWNERS, and issue labels
- **CI workflows** — commit-message and PR-title checks, plus a Node.js build pipeline for the repository tooling
- **Git hooks** — Husky + lint-staged run the formatter and linter on every commit, and commitlint enforces Conventional Commits
- **Dev container** — a ready `.devcontainer` for a consistent development environment
- **Release tooling** — `release-it` with the conventional-changelog plugin
- **Agent guidance** — `AGENTS.md` describing the working agreement and quality gates

The template intentionally ships **no Android source** — add your Android Studio project, then wire the build workflow to it.

## Template Usage

1. Click **[Use this template](https://github.com/IQKV/foundation-android-project-layout/generate)** to create your repository
2. Run through [scaffolding.md](scaffolding.md) to replace the `foundation-android-project-layout` / `@iqkv/foundation-android-project-layout` tokens
3. Add your Android Studio project and wire up the build configuration
4. Rewrite this `README.md` — use [README.template.md](README.template.md) as the target structure
5. Delete `scaffolding.md` when you are done

## Quick Links

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)
- [Scaffolding Guide](scaffolding.md)

## Tech Stack

- Kotlin / Android Studio (app source — bring your own)
- Node.js >= 22.13.0 & pnpm (repository tooling: git hooks, formatter, linter, release)
- Husky + lint-staged for git hooks
- Commitlint (Conventional Commits) + Commitizen
- oxfmt + Stylelint for formatting and linting
- release-it + conventional-changelog for releases
- GitHub Actions for CI

## Prerequisites

- Android Studio with an Android SDK / JDK (to build a Kotlin app)
- Node.js >= 22.13.0 & pnpm (git hooks and tooling)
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

## Project Structure

```
.
├── .devcontainer/      # Dev container definition
├── .github/            # Workflows, community health files, issue/PR templates
├── .husky/             # Git hooks
├── docs/               # API / architecture / deployment documentation stubs
├── AGENTS.md           # Working agreement and quality gates
├── scaffolding.md      # Token map for instantiating the template
└── package.json        # Repository tooling and scripts
```

## 📜 License

Apache License 2.0 — see [LICENSE](LICENSE).

## Contributing

Please read our [Contributing Guidelines](.github/CONTRIBUTING.md) and [Code of Conduct](.github/CODE_OF_CONDUCT.md).
