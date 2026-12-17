package io.kdmtracker.app

import io.kdmtracker.core.content.GormContent
import io.kdmtracker.core.content.MonsterNode
import io.kdmtracker.core.domain.HuntSpaceKind
import io.kdmtracker.core.domain.HuntStatus
import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.LocationId
import io.kdmtracker.core.domain.MonsterCardKind
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.ShowdownStatus
import io.kdmtracker.core.domain.TimelineEntry
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Plays a full Hunt → Showdown → Victory flow with Gorm enabled through the real
 * [LanternYearController] (Track 4 E5 & E6), verifying quarry replacement, hunt board setup,
 * monster cards, first-victory unlocks (`Gormery`, `Gormchymist`, `Nigredo`), and the
 * `Canto de los Valientes` + `Clima Gorm` timeline interaction.
 */
class GormRulesFlowTest {
    private fun createControllerWithGorm(): Pair<SettlementRepository, LanternYearController> {
        val repository = SettlementRepository(InMemoryCampaignStore())
        val controller = LanternYearController(repository)
        val wanted = repository.campaign.enabledPacks + GormContent.pack.id
        repository.changePacks(wanted, mapOf(MonsterNode.NQ1 to "Gorm"))
        return repository to controller
    }

    @Test
    fun fullHuntAndShowdownWithGormUnlocksLocationsAndNigredoOnFirstVictory() {
        val (repository, controller) = createControllerWithGorm()
        val catalog = repository.catalog

        // NQ1 replaced White Lion with Gorm; LY1 timeline includes Se Acerca la Tormenta.
        val quarries = catalog.quarriesForYear(1)
        assertTrue("Gorm" in quarries)
        assertFalse("White Lion" in quarries)
        assertTrue(TimelineEntry(1, "Se Acerca la Tormenta") in catalog.timeline)

        // Advance settlement to departing step, pick party, and enter Hunt.
        while (controller.state.value.currentStep < 11) controller.flow.advance()
        controller.chooseTheDepartingParty()
        controller.flow.advance()
        assertEquals(SettlementPhase.HUNT, controller.state.value.phase)

        // Set up Gorm Level 1 Hunt.
        controller.hunt.setUpHunt(quarry = "Gorm", level = 1, players = 4)
        val hunt = repository.record.state.hunt
        assertEquals(4, hunt.monsterPosition)
        val monsterSpaces =
            hunt.spaces.mapIndexedNotNull { idx, space -> if (space.kind == HuntSpaceKind.MONSTER_E) idx else null }
        assertEquals(listOf(1, 2, 5, 9, 10), monsterSpaces)
        assertTrue(catalog.huntEventsFor("Gorm").any { it.name == "Campos de Apareamiento" })

        // Reach Showdown and set up Gorm AI deck from catalog.
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        assertEquals(SettlementPhase.SHOWDOWN, controller.state.value.phase)

        val gormAi =
            catalog
                .monsterCardsFor("Gorm")
                .filter { it.kind == MonsterCardKind.AI && it.rank == "B" }
                .take(8)
                .map { it.name }
        controller.showdown.setUpShowdown(monster = "Gorm", level = 1, deck = gormAi)
        controller.showdown.drawShowdownCard()
        controller.showdown.woundMonster()

        // Defeat Gorm: first victory unlocks Gormery, Gormchymist, and Nigredo.
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
        assertEquals(SettlementPhase.SETTLEMENT, controller.state.value.phase)
        val built = repository.record.state.locations.built
        assertTrue(LocationId("gormery") in built)
        assertTrue(LocationId("gormchymist") in built)
        val unlockedIds =
            repository.record.state.innovations.innovations
                .map { it.id }
        assertTrue(InnovationId("gorm.nigredo") in unlockedIds)
    }

    @Test
    fun defeatingGormWithCantoDeLosValientesRemovesClimaGormFromNextYear() {
        val (repository, controller) = createControllerWithGorm()
        val catalog = repository.catalog
        val song = catalog.innovationDefinitions.first { it.id == InnovationId("canto_de_los_valientes") }
        while (controller.state.value.currentStep < 11) controller.flow.advance()
        val nextYear = repository.settlement.lanternYear + 1
        repository.update(
            repository.record.copy(
                state =
                    repository.record.state.copy(
                        innovations =
                            repository.record.state.innovations
                                .with(song),
                        timeline =
                            repository.record.state.timeline
                                .withEvent(nextYear, "Clima Gorm"),
                    ),
            ),
        )
        controller.chooseTheDepartingParty()
        controller.flow.advance()
        controller.hunt.setUpHunt("Gorm", level = 1, players = 4)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        controller.showdown.setUpShowdown("Gorm", level = 1, deck = listOf("Choque Corporal"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        assertFalse(TimelineEntry(nextYear, "Clima Gorm") in repository.record.state.timeline.entries)
    }
}
