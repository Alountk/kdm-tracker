package io.kdmtracker.app

import io.kdmtracker.core.domain.Core16Milestones
import io.kdmtracker.core.domain.HuntStatus
import io.kdmtracker.core.domain.PrincipleCategory
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.ShowdownStatus
import io.kdmtracker.core.domain.SurvivorStatus
import io.kdmtracker.core.domain.Ulid
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import io.kdmtracker.core.sync.CampaignSummary
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Plays a full 30-year Core campaign from the Prologue through the Golden Smoke Knight finale:
 * quarry unlocks, nemesis years skipping the Hunt Phase, milestones, principles, and showdowns.
 */
class FullCampaignFlowTest {
    private val controller =
        LanternYearController(
            SettlementRepository(
                InMemoryCampaignStore(),
                createCampaign = { name ->
                    CampaignSummary(
                        Ulid.generate(System.currentTimeMillis()) { Random.nextInt() }.value,
                        name,
                        "OWNER",
                        "",
                        emptyList(),
                    )
                },
            ),
        )

    private val state get() = controller.state.value

    private fun advanceTo(step: Int) {
        while (state.currentStep < step) controller.flow.advance()
    }

    private fun playQuarryYear(
        quarry: String,
        level: Int = 1,
    ) {
        advanceTo(8)
        val party =
            state.survivors
                .filter { it.status != SurvivorStatus.DEAD }
                .take(4)
                .map { it.id }
        controller.survivors.markDeparting(party)
        advanceTo(11)
        controller.flow.advance()
        assertEquals(SettlementPhase.HUNT, state.phase, "LY ${state.lanternYear} should hunt $quarry")
        controller.hunt.setUpHunt(quarry, level, party.size)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        controller.showdown.setUpShowdown(quarry, level, listOf("AI-1", "AI-2"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
    }

    private fun playNemesisYear(
        expectedNemesis: String,
        level: Int,
    ) {
        assertEquals(expectedNemesis, state.nemesis, "LY ${state.lanternYear} should schedule $expectedNemesis")
        advanceTo(8)
        val defenders =
            state.survivors
                .filter { it.status != SurvivorStatus.DEAD }
                .take(4)
                .map { it.id }
        controller.survivors.markDeparting(defenders)
        advanceTo(11)
        controller.flow.advance()
        assertEquals(
            SettlementPhase.SHOWDOWN,
            state.phase,
            "Nemesis year ${state.lanternYear} ($expectedNemesis) must skip Hunt and go straight to Showdown",
        )
        controller.showdown.setUpShowdown(expectedNemesis, level, listOf("AI-1", "AI-2"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
    }

    @Test
    fun aFullThirtyYearCampaignReachesMilestonesNemesesAndFinale() {
        val card = controller.createCampaign("Lantern 30")
        assertTrue(controller.selectCampaign(card.campaignId))

        // Prologue: White Lion
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // Settlement 1 (opens LY 1 -> Step 4 advances to LY 2 Endless Screams -> Quarry)
        assertEquals(1, state.lanternYear)
        advanceTo(5)
        assertEquals(2, state.lanternYear)
        assertTrue("Endless Screams" in state.yearEvents)
        assertTrue("Screaming Antelope" in state.quarries)
        assertFalse("Phoenix" in state.quarries)

        controller.settlement.recordDeaths(1)
        controller.settlement.recordBirths(1)
        assertTrue(
            state.milestoneViews.first { it.id == Core16Milestones.PRINCIPLE_DEATH }.reached,
            "first death must reach Death principle milestone",
        )
        assertTrue(
            state.milestoneViews.first { it.id == Core16Milestones.PRINCIPLE_NEW_LIFE }.reached,
            "first birth must reach New Life principle milestone",
        )
        controller.settlement.choosePrinciple(PrincipleCategory.DEATH, "Graves")
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_DEATH)
        controller.settlement.choosePrinciple(PrincipleCategory.NEW_LIFE, "Protect the Young")
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_NEW_LIFE)

        // Innovate once per settlement phase (Settlements 1..4) to reach 5 innovations (Hooded Knight).
        advanceTo(7)
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val def = state.resourceDefinitions.single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(def.id, 10))
        }
        controller.settlement.innovate("Amoníaco")

        // Reach population 15 to trigger Society principle milestone.
        controller.settlement.recordBirths(11)
        assertTrue(
            state.milestoneViews.first { it.id == Core16Milestones.PRINCIPLE_SOCIETY }.reached,
            "population 15 must reach Society principle milestone",
        )
        controller.settlement.choosePrinciple(PrincipleCategory.SOCIETY, "Collective Toil")
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_SOCIETY)

        playQuarryYear("White Lion", 1)

        // Settlement 2 (opens LY 2 -> Step 4 advances to LY 3): innovate Tambores, hunt Antelope.
        assertEquals(2, state.lanternYear)
        advanceTo(7)
        controller.settlement.innovate("Tambores")
        playQuarryYear("Screaming Antelope", 1)

        // Settlement 3 (opens LY 3 -> Step 4 advances to LY 4): innovate Simposio, Nemesis Butcher Lvl 1.
        assertEquals(3, state.lanternYear)
        advanceTo(7)
        controller.settlement.innovate("Simposio")
        assertEquals(4, state.lanternYear)
        playNemesisYear("The Butcher", 1)

        // Settlement 4 (opens LY 4 -> Step 4 advances to LY 5): innovate Pintura -> Hooded Knight.
        assertEquals(4, state.lanternYear)
        advanceTo(7)
        controller.settlement.innovate("Pintura")
        assertTrue(
            state.milestoneViews.first { it.id == Core16Milestones.HOODED_KNIGHT }.reached,
            "5 innovations must reach Hooded Knight milestone",
        )
        controller.settlement.resolveMilestone(Core16Milestones.HOODED_KNIGHT)
        playQuarryYear("Screaming Antelope", 1)

        // Settlement 5 (opens LY 5 -> Step 4 advances to LY 6): Quarry.
        playQuarryYear("Screaming Antelope", 1)

        // Settlement 6 (opens LY 6 -> Step 4 advances to LY 7 Phoenix Feather): Phoenix unlocks.
        advanceTo(5)
        assertEquals(7, state.lanternYear)
        assertTrue("Phoenix Feather" in state.yearEvents)
        assertTrue("Phoenix" in state.quarries)
        playQuarryYear("Phoenix", 1)

        // Settlement 7 (opens LY 7 -> Step 4 advances to LY 8): Quarry.
        playQuarryYear("Phoenix", 1)

        // Settlement 8 (opens LY 8 -> Step 4 advances to LY 9): Nemesis King's Man Lvl 1.
        advanceTo(5)
        assertEquals(9, state.lanternYear)
        playNemesisYear("King's Man", 1)

        // Settlements 9..11 (LY 10..12): Quarries.
        repeat(3) { playQuarryYear("Phoenix", 1) }

        // Settlement 12 (LY 13): Nemesis The Hand Lvl 1.
        advanceTo(5)
        assertEquals(13, state.lanternYear)
        playNemesisYear("The Hand", 1)

        // Settlements 13..14 (LY 14..15): Quarries; Settlement 15 (LY 16): Butcher Lvl 2.
        repeat(2) { playQuarryYear("Phoenix", 2) }
        advanceTo(5)
        assertEquals(16, state.lanternYear)
        playNemesisYear("The Butcher", 2)

        // Settlements 16..17 (LY 17..18): Quarries; Settlement 18 (LY 19): King's Man Lvl 2.
        repeat(2) { playQuarryYear("Phoenix", 2) }
        advanceTo(5)
        assertEquals(19, state.lanternYear)
        playNemesisYear("King's Man", 2)

        // Settlements 19..21 (LY 20..22): Quarries; Settlement 22 (LY 23): Butcher Lvl 3.
        repeat(3) { playQuarryYear("Phoenix", 2) }
        advanceTo(5)
        assertEquals(23, state.lanternYear)
        playNemesisYear("The Butcher", 3)

        // Settlement 23 (LY 24): Quarry; Settlement 24 (LY 25): The Watcher.
        playQuarryYear("Phoenix", 3)
        advanceTo(5)
        assertEquals(25, state.lanternYear)
        playNemesisYear("The Watcher", 1)

        // Settlements 25..26 (LY 26..27): Quarries; Settlement 27 (LY 28): King's Man Lvl 3.
        repeat(2) { playQuarryYear("Phoenix", 3) }
        advanceTo(5)
        assertEquals(28, state.lanternYear)
        playNemesisYear("King's Man", 3)

        // Settlement 28 (LY 29): Quarry; Settlement 29 (LY 30): Golden Smoke Knight Finale.
        playQuarryYear("Phoenix", 3)
        advanceTo(5)
        assertEquals(30, state.lanternYear)
        playNemesisYear("Golden Smoke Knight", 1)
    }

    @Test
    fun specialShowdownPlaysShowdownMidSettlementLoopsToStepFiveAndPreservesYearAndEndeavors() {
        val card = controller.createCampaign("Special Showdown Campaign")
        assertTrue(controller.selectCampaign(card.campaignId))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // Advance to Step 9 in Settlement 1 (lanternYear is 2, endeavors is 4).
        advanceTo(9)
        assertEquals(2, state.lanternYear)
        assertEquals(4, state.endeavors)

        // Declare a Special Showdown at Step 9 and advance into Showdown.
        controller.showdown.declareSpecialShowdown(true)
        controller.flow.advance()
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)

        controller.showdown.setUpShowdown("White Lion", 1, listOf("AI-1", "AI-2"))
        controller.showdown.drawShowdownCard()
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // Loops back to Step 5 (Death Count) without advancing lanternYear or resetting endeavors.
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(5, state.currentStep)
        assertEquals(2, state.lanternYear)
        assertEquals(4, state.endeavors)
        assertFalse(state.specialShowdown)

        // Advancing past Step 9 now continues normally to Step 10 -> Hunt.
        advanceTo(10)
        assertEquals(10, state.currentStep)
    }

    @Test
    fun gameOverMilestoneIsReachedWhenAllSurvivorsDieAndBlocksFurtherHunts() {
        val card = controller.createCampaign("Doomed Settlement")
        assertTrue(controller.selectCampaign(card.campaignId))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // All 4 founding survivors depart on the LY 1 hunt and perish.
        advanceTo(8)
        val party = state.survivors.map { it.id }
        controller.survivors.markDeparting(party)
        advanceTo(11)
        controller.flow.advance()
        controller.hunt.setUpHunt("White Lion", 1, party.size)
        controller.flow.finishHunt(HuntStatus.FAILED)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(0, state.population)
        assertEquals(4, state.deaths)

        val gameOver = state.milestoneViews.first { it.id == Core16Milestones.GAME_OVER }
        assertTrue(gameOver.reached, "population 0 must reach Game Over milestone")
        assertFalse(gameOver.resolved)

        controller.settlement.resolveMilestone(Core16Milestones.GAME_OVER)
        assertTrue(state.milestoneViews.first { it.id == Core16Milestones.GAME_OVER }.resolved)

        // With 0 living survivors, Step 11 blocks starting another hunt.
        advanceTo(11)
        controller.flow.advance()
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(11, state.currentStep)
        assertTrue(state.actionError != null, "departing with 0 survivors must surface a block error")
    }

    @Test
    fun defeatInPrologueKillsAllFourFoundersAndTriggersGameOver() {
        val card = controller.createCampaign("Prologue Defeat")
        assertTrue(controller.selectCampaign(card.campaignId))
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)

        controller.flow.finishShowdown(ShowdownStatus.DEFEAT)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(0, state.population)
        assertEquals(4, state.deaths)
        assertTrue(state.milestoneViews.first { it.id == Core16Milestones.GAME_OVER }.reached)
    }

    @Test
    fun defeatInNormalShowdownReturnsToSettlementWithManualDeaths() {
        val card = controller.createCampaign("Normal Defeat")
        assertTrue(controller.selectCampaign(card.campaignId))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        advanceTo(8)
        controller.survivors.markDeparting(state.survivors.map { it.id })
        advanceTo(11)
        controller.flow.advance()
        controller.hunt.setUpHunt("White Lion", 1, 4)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        controller.showdown.setUpShowdown("White Lion", 1, listOf("AI-1"))

        controller.flow.finishShowdown(ShowdownStatus.DEFEAT)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)
        assertEquals(4, state.population)
        assertFalse(state.milestoneViews.first { it.id == Core16Milestones.GAME_OVER }.reached)
    }
}
