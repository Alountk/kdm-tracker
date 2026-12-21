# Changelog

All notable changes to `kdm-tracker` are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- **Tactile microinteractions (Demo B)**: `Modifier.pressScale` (`0.96f` spring) on `KdmActionButton` and `StoneButton`, `AnimatedContent` transition on AI card draw (`AiCardSection`), `AnimatedVisibility` on hit-location deck reveal (`HitLocationsSection`), and animated active/selected borders in `HuntBoard` (#119).
- **Illustrated Stitch section banners & 1:1 sheet polish**: `SectionHeaderBanner` with bespoke *Atramentum Lantern* WebP banners across `Settlement`, `Survivors`, `Hunt`, and `Showdown`, plus 2-column `Supervivencia` / `Locura (Cerebro)` layout, Age milestone dots on `PipTrack`, and `AttributeStat` modifier baseline (#118).
- **Motion foundation & accessibility (Demo A)**: `LocalReducedMotion` (respecting `Settings.Global.ANIMATOR_DURATION_SCALE`), `AnimatedNumericText` for wounds/deaths/resource counters, `animateContentSize` and `heading()` semantics on `SheetPanel`, and `48.dp` touch targets + `contentDescription` on showdown steppers (#117).
- **Nominal survivor deaths & automatic phase transitions**: `RecordDeaths` supports selecting specific survivors via `FilterChip` in `OutcomeSection`; `Victoria` / `Derrota` auto-apply pending deaths and auto-switch tabs on phase change (#114, #116).
- **100 d100 Hunt Table events**: `HuntTableEvent` model, `RollHuntTable` use case, and full 1–100 d100 hunt table ingested into `core-1.5` (#111, #112).
- **Screen & step transitions**: `Crossfade` between top-level screens/tabs and directional `AnimatedContent` between settlement steps (#113).

## [0.4.0] - 2026-12-17

### Added
- **Gorm expansion pilot (Track 4 E1–E6)**: pack selection in `NewCampaignFactory`, official node replacement (`NQ1`), Gorm gear, Gormery recipes, innovations, fighting arts, settlement event (*Gorm Climate*), timeline, and `ApplyShowdownVictoryRewards` + `GormRulesFlowTest` (#101–#109).
- **Release checksums**: signed release workflow generates and attaches `.sha256` alongside the APK (#108).
- **Full game-flow test suite**: domain + Compose UI tests covering Settlement steps 1–11, Hunt, Showdown, Survivor sheet, Develop/Principles, Milestones, and full Lantern Year loops (#66–#100).

## [0.3.0] - 2026-10-27

### Added
- **First signed Android release** with CI verification (`spotlessCheck`, JVM & Robolectric UI tests, debug APK).
- **Atramentum Lantern UI**: 1:1 rebuild of `SettlementScreen` (11 steps + Develop/Innovate/Craft flows), paged `SurvivorsScreen`, `HuntScreen` (13-space board + 2d10 roll), and `ShowdownScreen`.
- **Content-pack architecture**: `core-1.5` ingested from Spanish card PDFs (`tools/content-ingest/`) and `ContentCatalogComposer`.
- **Offline-first SQLDelight storage + optional Spring Boot sync hub** with invite-code campaign sharing.
