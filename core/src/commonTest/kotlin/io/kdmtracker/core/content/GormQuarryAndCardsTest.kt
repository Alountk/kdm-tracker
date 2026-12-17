package io.kdmtracker.core.content

import io.kdmtracker.core.domain.HuntSpaceKind
import io.kdmtracker.core.domain.HybridLogicalClock
import io.kdmtracker.core.domain.MonsterCardKind
import io.kdmtracker.core.domain.Settlement
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.SettlementRecord
import io.kdmtracker.core.domain.SyncMeta
import io.kdmtracker.core.domain.Ulid
import io.kdmtracker.core.rules.StepResult
import io.kdmtracker.core.usecase.SetUpHunt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull

class GormQuarryAndCardsTest {
    private fun composeWithGorm(): ContentCatalog {
        val selection = PackRegistry.shipped.select(listOf(GormContent.pack.id))
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)
        return result.catalog
    }

    private fun record(): SettlementRecord =
        SettlementRecord(
            settlement =
                Settlement(
                    id = Ulid.generate(1L) { 0 },
                    campaignId = Ulid.generate(2L) { 0 },
                    name = "Test",
                    lanternYear = 1,
                    phase = SettlementPhase.HUNT,
                    currentStep = 1,
                    endeavors = 0,
                    population = 4,
                    settlementEvent = null,
                    sync = SyncMeta(HybridLogicalClock(0, 0)),
                ),
        )

    @Test
    fun gormContestsNq1AgainstWhiteLionWithGormAsDefault() {
        val contests =
            PackRegistry.shipped.contests(
                current = PackRegistry.shipped.baseIds,
                wanted = PackRegistry.shipped.baseIds + GormContent.pack.id,
            )
        assertEquals(
            listOf(NodeContest(MonsterNode.NQ1, listOf("White Lion", "Gorm"), "Gorm")),
            contests,
        )
    }

    @Test
    fun gormPackComposesWithCoreAndExposesQuarryAndMonsterCards() {
        val catalog = composeWithGorm()

        val def = assertNotNull(catalog.quarryDefinitionFor("Gorm"))
        assertEquals(listOf(1, 2, 5, 9, 10), def.monsterEventIndices)
        assertEquals(mapOf(1 to 4, 2 to 7, 3 to 11), def.beastHomeByLevel)

        val cards = catalog.monsterCardsFor("Gorm")
        assertEquals(46, cards.size)
        assertEquals(1, cards.count { it.kind == MonsterCardKind.BASIC_ACTION })
        assertEquals(20, cards.count { it.kind == MonsterCardKind.HIT_LOCATION })
        val ai = cards.filter { it.kind == MonsterCardKind.AI }
        assertEquals(10, ai.count { it.rank == "B" })
        assertEquals(8, ai.count { it.rank == "A" })
        assertEquals(3, ai.count { it.rank == "L" })
        assertEquals(4, ai.count { it.rank == "S" })
    }

    @Test
    fun setUpHuntUsesGormDefinitionForBeastSpaceAndMonsterEvents() {
        val catalog = composeWithGorm()
        val def = checkNotNull(catalog.quarryDefinitionFor("Gorm"))

        val result =
            SetUpHunt.run(
                record = record(),
                quarry = "Gorm",
                level = 2,
                players = 4,
                definition = def,
            )
        val ok = assertIs<StepResult.Ok<SettlementRecord>>(result)
        val hunt = ok.value.state.hunt

        assertEquals(7, hunt.monsterPosition)
        val monsterSpaces =
            hunt.spaces
                .mapIndexedNotNull { idx, space -> if (space.kind == HuntSpaceKind.MONSTER_E) idx else null }
        assertEquals(listOf(1, 2, 5, 9, 10), monsterSpaces)
    }
}
