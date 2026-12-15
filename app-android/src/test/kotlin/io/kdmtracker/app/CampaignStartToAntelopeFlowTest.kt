package io.kdmtracker.app

import io.kdmtracker.core.domain.HuntStatus
import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.LocationId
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
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * End-to-end campaign flow starting from [LanternYearController.createCampaign]:
 * prologue/opening, settlement initialization, Lantern Year 1, and Lantern Year 2 up to
 * the reveal of Screaming Antelope.
 */
class CampaignStartToAntelopeFlowTest {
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

    @Test
    fun creatingACampaignFromScratchPlaysYearOneAndReachesYearTwo() {
        val card = controller.createCampaign("New Settlement")
        assertTrue(controller.selectCampaign(card.campaignId))

        // Opens in the Prologue Showdown against the White Lion with 4 founding survivors.
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        assertEquals(1, state.lanternYear)
        assertEquals(4, state.survivors.size)
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // After the Prologue victory, Lantern Year 1 Settlement Phase opens at Step 1.
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.lanternYear)
        assertEquals(1, state.currentStep)
        assertTrue("White Lion" in state.quarries)

        // Play LY 1 through step 11: departing party -> Hunt -> Showdown -> back to Settlement.
        advanceTo(8)
        val party = state.survivors.filter { it.status != SurvivorStatus.DEAD }.map { it.id }
        controller.survivors.markDeparting(party)
        advanceTo(11)
        controller.flow.advance()

        assertEquals(SettlementPhase.HUNT, state.phase)
        controller.hunt.setUpHunt("White Lion", 1, party.size)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)

        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        controller.showdown.setUpShowdown("White Lion", 1, listOf("A", "B"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // Step 4 (Timeline) already moved lanternYear to 2 during the first settlement phase.
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.currentStep)
        assertEquals(2, state.lanternYear)
        advanceTo(5)
        assertEquals(3, state.lanternYear)
    }

    @Test
    fun aNewCampaignOpensWithThePrologueWhiteLionShowdownBeforeSettlement() {
        val card = controller.createCampaign("Prologue Campaign")
        assertTrue(controller.selectCampaign(card.campaignId))

        // Rulebook: a new campaign opens with the Prologue showdown against the White Lion
        // before founding the settlement.
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        val showdown = requireNotNull(state.record).state.showdown
        assertEquals("White Lion", showdown.monster)
        assertEquals(0, showdown.level)
        assertEquals(8, showdown.aiDeck.size)
        assertEquals(ShowdownStatus.ACTIVE, showdown.status)

        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.lanternYear)
        assertEquals(1, state.currentStep)
    }

    @Test
    fun screamingAntelopeIsLockedInYearOneAndRevealedByEndlessScreamsInYearTwo() {
        val card = controller.createCampaign("Quarry Unlock Campaign")
        assertTrue(controller.selectCampaign(card.campaignId))

        // Finish Prologue Showdown first to found the settlement in Lantern Year 1.
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(1, state.lanternYear)

        // Year 1: only White Lion is huntable; Screaming Antelope is not unlocked yet.
        assertTrue("White Lion" in state.quarries)
        assertFalse("Screaming Antelope" in state.quarries)

        // Finish Year 1 (hunt White Lion + showdown) to open Year 2 Settlement Phase.
        advanceTo(8)
        controller.survivors.markDeparting(state.survivors.map { it.id })
        advanceTo(11)
        controller.flow.advance()
        controller.hunt.setUpHunt("White Lion", 1, 4)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        controller.showdown.setUpShowdown("White Lion", 1, listOf("A", "B"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        assertEquals(2, state.lanternYear)
        assertTrue(
            "Endless Screams" in state.yearEvents,
            "expected Endless Screams in Lantern Year 2 yearEvents, was ${state.yearEvents}",
        )
        assertTrue("Screaming Antelope" in state.quarries)
    }

    @Test
    fun aNormalCampaignPlaysFromPrologueThroughLanternYearThreeWithDevelopAndAntelopeHunt() {
        val card = controller.createCampaign("Full Campaign")
        assertTrue(controller.selectCampaign(card.campaignId))

        // Prologue: draw/wound against the Prologue White Lion and win.
        assertEquals(SettlementPhase.SHOWDOWN, state.phase)
        controller.showdown.drawShowdownCard()
        controller.showdown.woundMonster()
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // LY 1 Settlement: only White Lion is huntable; earn endeavors, develop (innovate + build).
        assertEquals(1, state.lanternYear)
        assertEquals(listOf("White Lion"), state.quarries)
        advanceTo(3)
        assertEquals(4, state.endeavors)

        advanceTo(7)
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val def = state.resourceDefinitions.single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(def.id, 1))
        }
        controller.settlement.innovate("Amoníaco")
        assertNull(state.actionError)
        assertTrue(
            requireNotNull(state.record)
                .state.innovations.innovations
                .any { it.id == InnovationId("amoniaco") },
        )
        controller.settlement.build("Skinnery")
        assertNull(state.actionError)
        assertTrue(LocationId("skinnery") in requireNotNull(state.record).state.locations.built)

        // Depart and hunt White Lion L1.
        advanceTo(8)
        val party = state.survivors.map { it.id }
        controller.survivors.markDeparting(party)
        advanceTo(11)
        controller.flow.advance()
        controller.hunt.setUpHunt("White Lion", 1, party.size)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        controller.showdown.setUpShowdown("White Lion", 1, listOf("A", "B"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        // LY 2 Settlement: Endless Screams unlocks Screaming Antelope (Phoenix still locked).
        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(2, state.lanternYear)
        assertTrue("Endless Screams" in state.yearEvents)
        assertTrue("Screaming Antelope" in state.quarries)
        assertFalse("Phoenix" in state.quarries)

        // Hunt Screaming Antelope L1 and reach LY 3 (Phoenix stays locked until LY 7 Phoenix Feather).
        advanceTo(8)
        controller.survivors.markDeparting(party)
        advanceTo(11)
        controller.flow.advance()
        controller.hunt.setUpHunt("Screaming Antelope", 1, party.size)
        controller.flow.finishHunt(HuntStatus.QUARRY_FOUND)
        controller.showdown.setUpShowdown("Screaming Antelope", 1, listOf("A", "B"))
        controller.flow.finishShowdown(ShowdownStatus.VICTORY)

        assertEquals(SettlementPhase.SETTLEMENT, state.phase)
        assertEquals(3, state.lanternYear)
        assertFalse("Phoenix" in state.quarries)
    }
}
