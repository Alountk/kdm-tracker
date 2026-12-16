package io.kdmtracker.app

import io.kdmtracker.core.domain.HitLocation
import io.kdmtracker.core.domain.SurvivorStatus
import io.kdmtracker.core.domain.WoundState
import io.kdmtracker.core.domain.isInsane
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Checks survivor progression and sheet rules through the real controller (KDM 1.5 ES,
 * "Supervivientes y Desarrollo del Personaje", pp. 24-25 and 41-44).
 */
class SurvivorRulesFlowTest {
    private val repository = SettlementRepository(InMemoryCampaignStore())
    private val controller = LanternYearController(repository)

    private val state get() = controller.state.value

    @Test
    fun disordersAndFightingArtsAreCappedAtThree() {
        // KDM 1.5 ES, "Límites de Habilidades y Estados Físicos", p. 44: max 3 of each.
        val survivor = state.survivors.first()
        val atCap =
            survivor.copy(
                disorders = listOf("D1", "D2", "D3"),
                fightingArts = listOf("FA1", "FA2", "FA3"),
            )

        controller.survivors.updateSurvivor(atCap)
        assertEquals(listOf("D1", "D2", "D3"), state.survivors.first().disorders)
        assertEquals(listOf("FA1", "FA2", "FA3"), state.survivors.first().fightingArts)

        controller.survivors.updateSurvivor(atCap.copy(disorders = listOf("D1", "D2", "D3", "D4")))
        assertEquals("invalid survivor", state.actionError)
        assertEquals(
            3,
            state.survivors
                .first()
                .disorders.size,
        )

        controller.survivors.updateSurvivor(atCap.copy(fightingArts = listOf("FA1", "FA2", "FA3", "FA4")))
        assertEquals("invalid survivor", state.actionError)
        assertEquals(
            3,
            state.survivors
                .first()
                .fightingArts.size,
        )
    }

    @Test
    fun returningSurvivorsHealInjuriesAndTokensButKeepArmorAndStats() {
        // KDM 1.5 ES, "Anatomía, Armadura y Salud Mental", pp. 25, 42-43.
        val living = state.survivors[0]
        val dead = state.survivors[1]
        controller.survivors.updateSurvivor(
            living.copy(
                survival = 2,
                insanity = 4,
                wounds = mapOf(HitLocation.TORSO to WoundState(armor = 3, light = true, heavy = true)),
                tokens = setOf("bleeding"),
            ),
        )
        controller.survivors.updateSurvivor(
            dead.copy(
                status = SurvivorStatus.DEAD,
                wounds = mapOf(HitLocation.HEAD to WoundState(heavy = true)),
            ),
        )

        controller.survivors.healSurvivors()

        val healed = state.survivors.single { it.id == living.id }
        val torso = healed.wounds.getValue(HitLocation.TORSO)
        assertFalse(torso.light)
        assertFalse(torso.heavy)
        assertEquals(3, torso.armor, "armor is preserved across returning")
        assertTrue(healed.tokens.isEmpty(), "hunt tokens are cleared on return")
        assertEquals(2, healed.survival)
        assertEquals(4, healed.insanity)

        val stillDead = state.survivors.single { it.id == dead.id }
        assertEquals(SurvivorStatus.DEAD, stillDead.status)
        assertTrue(stillDead.wounds.getValue(HitLocation.HEAD).heavy)
    }

    @Test
    fun insanityReachingThresholdMarksSurvivorAsInsane() {
        // KDM 1.5 ES, "Cerebro y Locura", p. 43: Insanity >= 3 is Insane.
        val survivor = state.survivors.first()
        val threshold = 3

        controller.survivors.updateSurvivor(survivor.copy(insanity = threshold - 1))
        assertFalse(state.survivors.first().isInsane(threshold))

        controller.survivors.updateSurvivor(survivor.copy(insanity = threshold))
        assertTrue(state.survivors.first().isInsane(threshold))
    }

    @Test
    fun retiredSurvivorsRemainInPopulationAndEarnEndeavors() {
        // KDM 1.5 ES, "Experiencia de Caza — Retiro", p. 43: retired survivors stay in the
        // settlement population and participate in endeavors.
        val retired = state.survivors.first().copy(retired = true)
        controller.survivors.updateSurvivor(retired)

        while (state.currentStep < 3) controller.flow.advance()

        assertEquals(4, state.population)
        assertEquals(4, state.endeavors)
    }

    @Test
    fun retiredSurvivorCannotDepartOnAHunt() {
        // KDM 1.5 ES, "Experiencia de Caza — Retiro", p. 43: retired survivors can no longer hunt or fight.
        val retired = state.survivors.first().copy(retired = true)
        controller.survivors.updateSurvivor(retired)

        controller.survivors.markDeparting(listOf(retired.id))

        assertNotNull(state.actionError)
        assertEquals(SurvivorStatus.ALIVE, state.survivors.single { it.id == retired.id }.status)
    }
}
