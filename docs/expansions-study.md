# KDM Expansions Study & App Flow Integration

Analysis of Kingdom Death: Monster expansions, their official monster-node taxonomy, and how each expansion category plugs into `kdm-tracker`'s existing architecture.

> Source cross-references: [nodes-official.md](../external-assets/expansiones/nodes-official.md) (official Monster Nodes), [compatibility.md](../external-assets/expansiones/compatibility.md) (community synergy matrix), and [content-packs.md](content-packs.md) (pack architecture).

## 1. Expansion Taxonomy by Node

In KDM, expansions attach to **Monster Nodes** (`NQ1`–`NQ4` quarries, `NN1`–`NN3` nemeses, `Co` core foe, `Fi` finale) or act as **Campaign / Modifier** packs. Same-node monsters replace each other on the timeline and quarry/nemesis lists (unless a pack specifies coexistence).

| Node | Core Monster | Official Expansion Candidates | App Integration Impact |
| :--- | :--- | :--- | :--- |
| **`NQ1`** | White Lion | **Gorm** *(implemented)*, Frogdog, Crimson Crocodile (`GC`) | Early-game quarry: custom hunt board, early gear/locations, climate/settlement events. |
| **`NQ2`** | Screaming Antelope | **Spidicules**, **Flower Knight**, Smog Singers (`GC`) | Mid-game quarry: custom hunt board, specialized resources, unique victory rewards. |
| **`NQ3`** | Phoenix | **Dragon King**, **Sunstalker** | Late-game quarry **or** full alternate 30-LY campaign (*People of the Stars* / *People of the Sun*). |
| **`NQ4`** | *(none in Core)* | **Dung Beetle Knight**, **Lion God**, **Screaming God**, The King (`GC`) | End-game optional quarry: high-tier crafting locations, severe injuries/rewards. |
| **`NN1`** | Butcher | **Manhunter**, **Pariah** | Early/mid nemesis: injects story event (e.g., LY 5 *Hanged Man*) + special showdown years. |
| **`NN2`** | King's Man | **Lion Knight**, **Slenderman**, **Red Witches**, Atnas (`GC`) | Mid-game nemesis: injects story event (LY 6) + replaces/modifies `NN2` timeline entries. |
| **`NN3`** | The Hand | **Black Knight** | Late-game nemesis (or 3–5 LY mini-campaign). |
| **`Co` / `Fi`** | Watcher / GSK | Dragon King (`Co`), Sunstalker (`Co`), Screaming God (`Fi`), Gambler's Chest | Replaces finale boss & end-of-campaign timeline. |
| **Modifiers** | — | **Green Knight Armour** (`GK`), **Lonely Tree** (`LT`), **Campaigns of Death** (`COD`) | Cross-pack gear recipes (`GK` requires `GO`+`DBK`+`FK`+`LK`+`MH`+`SP`), random hunt/showdown events (`LT`). |

## 2. How Expansions Interact with Current App Flows

The `ContentPack` + `ContentCatalogComposer` seam already separates data from rules. Each expansion touches four concrete points in the app:

1. **Campaign Setup (`NewCampaignFactory` / `PackCatalogs`)**
   - Player selects enabled expansion packs alongside `core-1.6` / `core-1.5`.
   - `ContentCatalogComposer` validates `requires` dependencies and applies **node replacement** (`NQ*` / `NN*` overrides) to `quarries`, `nemeses`, and `timeline`.
2. **Settlement Phase (`SettlementScreen`)**
   - **Step 4–6 (Events & Timeline)**: Expansion timeline entries (e.g., *Gorm Climate*, *Hanged Man*, *An Uninvited Guest*) surface in the year's story/settlement events.
   - **Step 7 (Develop — Innovate / Build / Craft)**: Expansion `SettlementLocation`s (e.g., *Gormery*), `Gear` recipes, `Innovation`s, and `ResourceDefinition`s appear automatically in the catalog and crafting sheets.
3. **Hunt Phase (`HuntScreen` / `HuntBoard`)**
   - Selecting an expansion quarry loads its `QuarryDefinition` (13-space hunt board with custom `MONSTER_E` positions) and quarry-specific hunt events alongside the 100 d100 Hunt Table.
4. **Showdown Phase (`ShowdownScreen` / `ApplyShowdownVictoryRewards`)**
   - Loads the monster's AI and Hit Location decks (`MonsterCard`).
   - On `Victoria`, `ApplyShowdownVictoryRewards` awards expansion-specific post-battle resources or triggers expansion rules (as verified in `GormRulesFlowTest`).

## 3. Recommended Next Candidates (Post-Gorm)

| Priority | Expansion | Node | Why Next |
| :---: | :--- | :--- | :--- |
| 1 | **Flower Knight** | `NQ2` | Clean standalone quarry, compact card set, introduces `NQ2` replacement without campaign-wide overrides. |
| 2 | **Spidicules** | `NQ2` | Alternative `NQ2` quarry; tests multi-quarry choice on the same node (`FK` vs `SP` vs `Antelope`). |
| 3 | **Manhunter** | `NN1` | First nemesis expansion (`NN1`); exercises timeline injection (LY 5) and non-quarry showdown rewards. |
| 4 | **Dung Beetle Knight** | `NQ4` | Adds an extra `NQ4` slot (no core monster replaced) and high-tier gear crafting. |

*Data sourcing for ingestion (`tools/content-ingest/`) will be defined in a dedicated follow-up.*
