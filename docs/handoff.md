# Maintainer Handoff

Quick orientation for picking up `kdm-tracker` without reconstructing git history.

## Current State (`main`)

- **Latest release tag**: `v0.4.0` (with post-0.4.0 UI/flow polish merged through PR #119).
- **Core game loop**: Complete 11-step Settlement phase, paged Survivor sheet, Hunt board (with 100 d100 Hunt Table events), and Showdown phase (with nominal survivor deaths and automatic phase/tab transitions).
- **Design & motion**: *Atramentum Lantern* theme with illustrated `SectionHeaderBanner` headers (`Settlement`, `Survivors`, `Hunt`, `Showdown`), `LocalReducedMotion`-aware `Crossfade` / `AnimatedContent` / `AnimatedNumericText` / `pressScale`, and `48.dp` / `heading` accessibility semantics.
- **Expansions**: Gorm (`NQ1`) pilot is complete (`core` data + rules + `GormRulesFlowTest`), validating the `ContentPack` seam.

## Verification & Build Commands

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21
./gradlew spotlessCheck :core:jvmTest :data:jvmTest :app-android:testDebugUnitTest
./gradlew :app-android:assembleDebug
```

- Always run `:app-android:spotlessApply` before committing Kotlin/Gradle edits.
- CI (`ci/verify`) runs on every PR; releases trigger on `v*` tags and attach the signed APK + `.sha256` checksum.

## What Is Next

1. **Expansion ingestion & rules** — see [expansions-study.md](expansions-study.md) and the checklist in [content-packs.md](content-packs.md) (decide data source for `NQ2`–`NQ4` / `NN1`–`NN3` candidates like Spidicules, Flower Knight, DBK, Manhunter, Slenderman).
2. **Remaining backlog items** — see [backlog.md](backlog.md) (e.g., translating `HuntSetup` to Spanish, spend-by-material resource counting, language selector).
3. **Device / emulator checks** — Robolectric unit tests cover Compose UI semantics and flows; run real-device API 34+ checks when validating TalkBack or `AccessibilityValidator`.
