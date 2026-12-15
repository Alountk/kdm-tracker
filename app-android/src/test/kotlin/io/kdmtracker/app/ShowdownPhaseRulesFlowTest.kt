package io.kdmtracker.app

import io.kdmtracker.app.ui.showdown.ShowdownBoardModel
import io.kdmtracker.core.domain.AmbushSide
import io.kdmtracker.core.domain.HuntStatus
import io.kdmtracker.core.domain.MonsterCard
import io.kdmtracker.core.domain.MonsterCardKind
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.ShowdownStatus
import io.kdmtracker.core.domain.SurvivorStatus
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Plays the showdown phase through the real controller and checks what the rulebook states (KDM 1.5
 * ES, "Fase de Enfrentamiento", pp. 26-33 and 65-78): encounter setup, AI deck draw and discard
 * recycling, face-down wounding and healing, basic-action exhaustion when no AI cards remain, hunt
 * XP on victory, return to settlement step 1, and post-showdown guards.
 */
class ShowdownPhaseRulesFlowTest {
    private val repository = SettlementRepository(InMemoryCampaignStore())
    private val controller = LanternYearController(repository)

    private val state get() = controller.state.value
    private val showdown get() = repository.record.state.showdown

    private val lionCards =
        listOf(
            MonsterCard(
                name = "Zarpazo",
                text = "Velocidad Precisión Daño 2 2+ 1",
                kind = MonsterCardKind.AI,
                monster = "White Lion",
                rank = "B",
            ),
            MonsterCard(
                name = "Combo",
                text = "Velocidad Precisión Daño 3 3+ 1",
                kind = MonsterCardKind.AI,
                monster = "White Lion",
                rank = "A",
            ),
            MonsterCard(
                name = "Cola de la Bestia",
                text = "Reflejo Haz un movimiento completo del monstruo.",
                kind = MonsterCardKind.HIT_LOCATION,
                monster = "White Lion",
            ),
        )

    private fun enterShowdownFromHunt(
        outcome: HuntStatus = HuntStatus.QUARRY_FOUND,
        ambushSide: AmbushSide = AmbushSide.MONSTER,
    ) {
        while (state.currentStep < 11) controller.flow.advance()
        controller.chooseTheDepartingParty()
        controller.flow.advance()
        assertEquals(SettlementPhase.HUNT, state.phase)
        controller.hunt.setUpHunt("White Lion", 1, 4)
        controller.flow.finishHunt(outcome, ambushSide)
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
    }

    @Test
    fun theEncounterSetsUpWithFullAiHealthAndZeroWounds() {
        // KDM 1.5 ES, "Preparación del Enfrentamiento", pp. 26, 65-66.
        enterShowdownFromHunt()

        controller.showdown.setUpShowdown(
            monster = "White Lion",
            level = 1,
            deck = listOf("Zarpazo", "Combo", "Zarpazo"),
        )

        val board = ShowdownBoardModel.of(showdown, lionCards)
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        assertEquals(ShowdownStatus.ACTIVE, showdown.status)
        assertEquals(3, showdown.aiDeck.size)
        assertTrue(showdown.discard.isEmpty())
        assertTrue(showdown.wounds.isEmpty())
        assertNull(showdown.lastDrawn)
        assertEquals(3, board.health)
        assertEquals(3, board.deckSize)
        assertEquals(0, board.wounds)
        assertEquals(1, board.hitLocations.size)
    }

    @Test
    fun drawingAnAiCardMovesItToDiscardAndRecyclesDiscardWhenDeckEmpties() {
        // KDM 1.5 ES, "Turno del Monstruo — 1. Estructura del Turno", pp. 27, 66-72:
        // draw the top AI card; when the AI deck is empty, recycle the discard pile and draw.
        enterShowdownFromHunt()
        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo", "Combo"))

        controller.showdown.drawShowdownCard()
        val firstDrawn = showdown.lastDrawn
        assertTrue(firstDrawn in setOf("Zarpazo", "Combo"))
        assertEquals(1, showdown.aiDeck.size)
        assertEquals(1, showdown.discard.size)
        assertEquals(2, ShowdownBoardModel.of(showdown, lionCards).health, "drawing never reduces health")

        controller.showdown.drawShowdownCard()
        assertTrue(showdown.aiDeck.isEmpty())
        assertEquals(2, showdown.discard.size)

        controller.showdown.drawShowdownCard()
        assertEquals(1, showdown.aiDeck.size, "discard recycles into the AI deck before drawing")
        assertEquals(1, showdown.discard.size)
        assertEquals(firstDrawn, showdown.lastDrawn)
    }

    @Test
    fun woundingMovesTopAiCardWithoutRevealingAndExhaustingTheDeckBlocksDrawsAndWounds() {
        // KDM 1.5 ES, "Intento de Herir", pp. 30, 74 (wound moves top AI card face-down to Wound
        // Stack) and "Robar IA", p. 66 (when deck and discard are empty, no AI card can be drawn).
        enterShowdownFromHunt()
        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo", "Combo"))

        controller.showdown.drawShowdownCard()
        val drawnBeforeWound = showdown.lastDrawn
        assertEquals(1, showdown.aiDeck.size)
        assertEquals(1, showdown.discard.size)

        controller.showdown.woundMonster()
        assertEquals(1, showdown.wounds.size)
        assertEquals(drawnBeforeWound, showdown.lastDrawn, "wounding moves the card face-down without revealing it")
        assertTrue(showdown.aiDeck.isEmpty())
        assertEquals(1, showdown.discard.size)
        assertEquals(1, ShowdownBoardModel.of(showdown, lionCards).health)

        // Wounding with an empty AI deck recycles the discard pile first.
        controller.showdown.woundMonster()
        assertEquals(2, showdown.wounds.size)
        assertTrue(showdown.aiDeck.isEmpty())
        assertTrue(showdown.discard.isEmpty())
        assertEquals(0, ShowdownBoardModel.of(showdown, lionCards).health)

        // With 0 AI cards remaining (monster defeated / basic-action state), draws and wounds are blocked.
        controller.showdown.drawShowdownCard()
        assertEquals("no ai cards left", state.actionError)
        controller.showdown.woundMonster()
        assertEquals("no ai cards left", state.actionError)

        // Healing undoes the last wound back onto the AI deck.
        controller.showdown.healMonster()
        assertEquals(1, showdown.wounds.size)
        assertEquals(1, showdown.aiDeck.size)
        assertEquals(1, ShowdownBoardModel.of(showdown, lionCards).health)
    }

    @Test
    fun victoryGrantsHuntXpReturnsToSettlementStep1AndLocksShowdownActions() {
        // KDM 1.5 ES, "Fase de Enfrentamiento" / "Secuencia del Año Linterna", pp. 26, 65-66, 81.
        enterShowdownFromHunt()
        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo", "Combo"))

        val partyIds = state.survivors.take(2).map { it.id }
        val stayHomeId = state.survivors[2].id
        controller.showdown.grantHuntXp(partyIds)
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)
        assertEquals(ShowdownStatus.VICTORY, showdown.status)
        partyIds.forEach { id ->
            assertEquals(1, state.survivors.single { it.id == id }.huntXp)
        }
        assertEquals(0, state.survivors.single { it.id == stayHomeId }.huntXp)

        controller.showdown.drawShowdownCard()
        assertEquals("showdown is over", state.actionError)
        controller.showdown.woundMonster()
        assertEquals("showdown is over", state.actionError)
        controller.showdown.healMonster()
        assertEquals("showdown is over", state.actionError)
        controller.flow.finishShowdown(ShowdownStatus.DEFEAT)
        assertEquals("not in showdown", state.actionError)
    }

    @Test
    fun defeatInNormalShowdownReturnsToSettlementWithoutWipingTheSettlement() {
        // Unlike the Prologue defeat (covered in FullCampaignFlowTest), losing a normal hunt
        // showdown returns to Settlement Step 1 without wiping survivors who stayed behind.
        enterShowdownFromHunt()
        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo"))
        val beforePopulation = state.population

        controller.flow.finishShowdown(ShowdownStatus.DEFEAT)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)
        assertEquals(ShowdownStatus.DEFEAT, showdown.status)
        assertEquals(beforePopulation, state.population)
    }

    @Test
    fun ambushSideIsPreservedThroughSetupAndResetOnNextNormalShowdown() {
        // KDM 1.5 ES, "Preparación del Enfrentamiento", pp. 26, 65-66.
        enterShowdownFromHunt(outcome = HuntStatus.AMBUSH, ambushSide = AmbushSide.SURVIVORS)
        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo"))

        assertEquals(AmbushSide.SURVIVORS, showdown.ambush)
        assertEquals(AmbushSide.SURVIVORS, ShowdownBoardModel.of(showdown, lionCards).ambush)

        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
        enterShowdownFromHunt(outcome = HuntStatus.QUARRY_FOUND)

        assertEquals(AmbushSide.NONE, showdown.ambush)
    }

    @Test
    fun grantHuntXpRefusesDeadSurvivors() {
        // KDM 1.5 ES: only surviving participants gain +1 Hunt XP.
        enterShowdownFromHunt()
        val dead = state.survivors.first()
        controller.survivors.updateSurvivor(dead.copy(status = SurvivorStatus.DEAD))

        controller.showdown.grantHuntXp(listOf(dead.id))

        assertEquals("dead survivor cannot gain hunt xp", state.actionError)
        assertEquals(0, state.survivors.single { it.id == dead.id }.huntXp)
    }

    @Test
    fun finishShowdownIsBlockedOutsideShowdownAfterHuntRunAway() {
        while (state.currentStep < 11) controller.flow.advance()
        controller.chooseTheDepartingParty()
        controller.flow.advance()
        controller.hunt.setUpHunt("White Lion", 1, 4)
        controller.flow.finishHunt(HuntStatus.RUN_AWAY)
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)

        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        assertEquals("not in showdown", state.actionError)
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)
    }

    @Test
    fun setUpShowdownIsBlockedOutsideShowdown() {
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)

        controller.showdown.setUpShowdown("White Lion", 1, listOf("Zarpazo"))

        assertEquals("not in showdown", state.actionError)
        assertEquals("", showdown.monster)
    }
}
