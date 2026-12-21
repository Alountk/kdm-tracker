# kdm-tracker

**Campaign and settlement tracker for Kingdom Death: Monster. An Android app that works offline.**

[Español](README.md) · [English](README.en.md)

[![CI](https://github.com/Alountk/kdm-tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/Alountk/kdm-tracker/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/Alountk/kdm-tracker)](https://github.com/Alountk/kdm-tracker/releases/latest)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

<table>
  <tr>
    <td><img src="docs/img/app-settlement.png" width="220" alt="Settlement phase"></td>
    <td><img src="docs/img/app-survivors.png" width="220" alt="Survivor sheet"></td>
    <td><img src="docs/img/app-hunt.png" width="220" alt="Hunt board"></td>
    <td><img src="docs/img/app-showdown.png" width="220" alt="Showdown setup"></td>
  </tr>
  <tr align="center">
    <td>Settlement</td>
    <td>Survivors</td>
    <td>Hunt</td>
    <td>Showdown</td>
  </tr>
</table>

The app's interface is in Spanish.

## What it is

A phone app for running a Kingdom Death: Monster campaign through the whole **lantern year**: the
settlement phase (its 11 steps), each survivor's sheet, the hunt on its board and the showdown with
the monster.

- **Offline first.** Everything is stored on the device; you do not need a server to play.
- **Optional sync.** With a server of your own you can share a campaign with other players through
  an invite code.
- **Rules are data.** Game content lives in content packs, not in code, so editions and expansions
  can be added without touching the rules engine.

## Status

**v0.4.0** released (with ongoing polish on `main`). Includes the 1.5/1.6 core seed, all 100
d100 Hunt Table events, the complete **Gorm** (`NQ1`) expansion pilot, illustrated section header
banners, and accessibility-aware animations (`LocalReducedMotion`). See the
[roadmap](docs/roadmap.md) and [changelog](CHANGELOG.md) for details.

## Install

Download the APK from the [latest release](https://github.com/Alountk/kdm-tracker/releases/latest)
and install it on Android 7.0 or newer (you have to allow installs from unknown sources). No account
or server is needed.

## Develop

```bash
git clone https://github.com/Alountk/kdm-tracker.git && cd kdm-tracker
./gradlew :app-android:assembleDebug     # APK in app-android/build/outputs/apk/debug/
./gradlew spotlessCheck :core:jvmTest :data:jvmTest :server:test :app-android:testDebugUnitTest
```

You need JDK 21 and the **Android SDK, even for tasks that are not Android**. How to install it, run
the server, use Docker and publish a release: [development guide](docs/development.md).

## How it is built

| Module | Contents |
| --- | --- |
| `core` | Domain and rules in pure multiplatform Kotlin: lantern year, content, sync engine |
| `data` | Local persistence with SQLDelight (SQLite) |
| `app-android` | Compose Multiplatform + Material 3 app |
| `server` | Spring Boot server: sync hub and web dashboard |

Layer rules and the code-comment convention are in [ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Evolution

<table>
  <tr align="center">
    <td colspan="4"><img src="docs/img/evolution-1-web.png" width="420" alt="First web dashboard"><br>3 Oct · web dashboard</td>
  </tr>
  <tr align="center" valign="top">
    <td><img src="docs/img/evolution-2-skeleton.png" width="170" alt="First Android app, default Material"><br>5 Oct · first app</td>
    <td><img src="docs/img/evolution-3-material.png" width="170" alt="Settlement step 1 with real data"><br>9 Oct · working step 1</td>
    <td><img src="docs/img/evolution-4-shell.png" width="170" alt="Same step with the Atramentum theme and tabs"><br>10 Oct · Atramentum theme</td>
    <td><img src="docs/img/evolution-5-now.png" width="170" alt="The same step in the current version"><br>today</td>
  </tr>
</table>

| Date | Milestone |
| --- | --- |
| 3 Oct 2026 | First settlement manager: web dashboard with survivors, resources, innovations and a log |
| 5 Oct 2026 | Android app skeleton on top of the `core` rules engine |
| 6 Oct 2026 | Sync hub: authentication, incremental changes and data migration |
| 7 Oct 2026 | 1.5 edition cards turned into content packs |
| 9 Oct 2026 | Showdown phase: setup, AI deck and aftermath |
| 10 Oct 2026 | "Atramentum" visual theme and a four-tab app shell |
| 18 Oct 2026 | Paged survivor sheet and the hunt screen |
| 23 Oct 2026 | Hunt board steps and a per-space roll |
| 27 Oct 2026 | Continuous integration and the first signed release (`v0.3.0`) |
| 17 Dec 2026 | Full game-flow test suite, **Gorm** expansion pilot, and release SHA-256 checksums (`v0.4.0`) |
| 21 Dec 2026 | 100 d100 Hunt Table events, nominal survivor deaths, Stitch section banners, and microinteractions |

## App Flows & Expansion Integration

The `core` rules engine drives the full **Lantern Year** loop with automatic tab switching on phase
transitions, while `ContentPack`s inject expansion data and rules per **Monster Node** (`NQ1`–`NQ4`,
`NN1`–`NN3`, `Co`, `Fi`). See [expansions-study.md](docs/expansions-study.md) for details.

```mermaid
flowchart LR
    Home["Home / New Campaign"] -->|"Prologue (Year 0)"| Showdown0["Showdown: White Lion"]
    Showdown0 -->|"Victory / Defeat + deaths"| Settlement["Settlement (Steps 1–11)"]
    Settlement -->|"Step 8: Depart"| Hunt["Hunt Board (0–12 + d100)"]
    Hunt -->|"Quarry reached"| Showdown["Showdown"]
    Showdown -->|"Victory / Defeat"| Settlement
    Settlement -.->|"Steps 4–6 / Milestones"| Survivors["Survivors (Sheet + 3x3 Gear)"]
```

```mermaid
flowchart TD
    Pack["ContentPack (Core + Expansions)"] --> Composer["ContentCatalogComposer"]
    Composer -->|"Node replacement (NQ1..4, NN1..3)"| Timeline["Timeline & Quarries / Nemeses"]
    Composer -->|"Locations, recipes & innovations"| Dev["Settlement: Step 7 Develop"]
    Composer -->|"Custom board (MONSTER_E)"| Board["Hunt: 13-Space Board"]
    Composer -->|"AI / HL decks + rewards"| Fight["Showdown: Victory & climate/events"]
```

## Documentation

These documents are written in English.

| Document | Contents |
| --- | --- |
| [Changelog](CHANGELOG.md) | Release history and recent changes |
| [Handoff](docs/handoff.md) | Maintainer orientation, build/test commands, and next steps |
| [Expansions study](docs/expansions-study.md) | Official monster nodes and how expansions plug into app flows |
| [Development guide](docs/development.md) | Requirements, running, tests, environment variables and releases |
| [Project structure](docs/project-structure.md) | Repository tree |
| [Architecture](docs/ARCHITECTURE.md) | Layers and comment convention |
| [Persistence and sync](docs/sync.md) | Local store, sync engine and shared campaigns |
| [Server](docs/server.md) | Hub API, conflict model and migration |
| [Content packs](docs/content-packs.md) | Content as data and how it is imported from the cards |
| [Settlement steps](docs/settlement-steps.md) | How the settlement phase steps are implemented |
| [Roadmap](docs/roadmap.md) · [Backlog](docs/backlog.md) | What is left |

## Disclaimer and license

A personal hobby project, not affiliated with Kingdom Death or Poots Games. Kingdom Death: Monster
and its content belong to their owners.

Code under the MIT license: see [LICENSE](LICENSE).
