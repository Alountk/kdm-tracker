package io.kdmtracker.core.content

import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.LocationId
import io.kdmtracker.core.domain.QuarryDefinition
import io.kdmtracker.core.domain.SettlementLocation

/**
 * The Gorm expansion pack (`gorm`), requiring `core-1.6`.
 *
 * Replaces `White Lion` on [MonsterNode.NQ1] when selected.
 */
object GormContent {
    val pack: ContentPack =
        ContentPack(
            id = "gorm",
            version = "1.0",
            name = "Gorm",
            requires = listOf(Core16Content.pack.id),
            bundle =
                ContentBundle(
                    innovations = GormInnovationsAndEvents.innovations,
                    quarries = listOf("Gorm"),
                    locations =
                        listOf(
                            SettlementLocation(
                                id = LocationId("gormery"),
                                names = LocalizedText(es = "Gormery", en = "Gormery"),
                                recipes = GormGear.gormeryRecipes,
                            ),
                        ),
                    resources = GormResources.resources,
                    fightingArts = GormInnovationsAndEvents.fightingArts,
                    timeline = GormInnovationsAndEvents.timeline,
                    gear = GormGear.gear,
                    settlementEvents = GormInnovationsAndEvents.settlementEvents,
                    quarryDefinitions =
                        listOf(
                            QuarryDefinition(
                                name = "Gorm",
                                shortName = "Gorm",
                                monsterEventIndices = listOf(1, 2, 5, 9, 10),
                                beastHomeByLevel = mapOf(1 to 4, 2 to 7, 3 to 11),
                            ),
                        ),
                    nodeMonsters = listOf(NodeMonster("Gorm", MonsterNode.NQ1)),
                    huntEvents = GormHuntEvents.events,
                    monsterCards = GormMonsters.cards,
                ),
        )
}
