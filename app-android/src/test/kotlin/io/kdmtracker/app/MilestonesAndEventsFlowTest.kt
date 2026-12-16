package io.kdmtracker.app

import io.kdmtracker.core.domain.Core16Milestones
import io.kdmtracker.core.domain.MilestoneId
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.domain.SurvivorStatus
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Plays settlement milestones, births/deaths, settlement events and survival limit progression
 * through the real controller (KDM 1.5 ES, "Fase de Asentamiento — Pasos 4–6", pp. 82–84, and
 * "Límite de Supervivencia", p. 41).
 */
class MilestonesAndEventsFlowTest {
    private val repository = SettlementRepository(InMemoryCampaignStore())
    private val controller = LanternYearController(repository)

    private val state get() = controller.state.value

    @Test
    fun milestonesUnlockAtThresholdsAndResolveIdempotently() {
        // KDM 1.5 ES, "Paso 6: Comprobar Hitos", p. 83.
        controller.settlement.resolveMilestone(MilestoneId("not-a-milestone"))
        assertEquals("unknown milestone", state.actionError)

        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_DEATH)
        assertEquals("milestone not reached", state.actionError)

        controller.settlement.recordDeaths(1)
        assertTrue(state.milestoneViews.single { it.id == Core16Milestones.PRINCIPLE_DEATH }.reached)
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_DEATH)
        assertTrue(state.milestoneViews.single { it.id == Core16Milestones.PRINCIPLE_DEATH }.resolved)

        // Resolving an already-resolved milestone is idempotent.
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_DEATH)
        assertTrue(state.milestoneViews.single { it.id == Core16Milestones.PRINCIPLE_DEATH }.resolved)

        controller.settlement.recordBirths(1)
        assertTrue(state.milestoneViews.single { it.id == Core16Milestones.PRINCIPLE_NEW_LIFE }.reached)
        controller.settlement.resolveMilestone(Core16Milestones.PRINCIPLE_NEW_LIFE)
        assertTrue(state.milestoneViews.single { it.id == Core16Milestones.PRINCIPLE_NEW_LIFE }.resolved)
    }

    @Test
    fun deathsPreferDepartingSurvivorsBeforeResidents() {
        // KDM 1.5 ES, "Paso 5: Actualizar el Contador de Muertes", p. 83.
        controller.settlement.recordDeaths(0)
        assertEquals("invalid death count", state.actionError)

        val departing = state.survivors.take(2)
        val residents = state.survivors.drop(2)
        controller.survivors.markDeparting(departing.map { it.id })

        controller.settlement.recordDeaths(2)

        assertEquals(2, state.population)
        departing.forEach { d ->
            assertEquals(SurvivorStatus.DEAD, state.survivors.single { it.id == d.id }.status)
        }
        residents.forEach { r ->
            assertEquals(SurvivorStatus.ALIVE, state.survivors.single { it.id == r.id }.status)
        }
    }

    @Test
    fun birthsAddNewbornsAndRaisePopulation() {
        // KDM 1.5 ES, "Principio: Nueva Vida / Nacimientos", p. 167.
        controller.settlement.recordBirths(0)
        assertEquals("invalid birth count", state.actionError)

        controller.settlement.recordBirths(2)

        assertEquals(6, state.population)
        assertEquals(6, state.survivors.size)
        assertEquals(2, repository.record.state.births)
    }

    @Test
    fun settlementEventAcceptsCatalogEventsAndRefusesUnknown() {
        // KDM 1.5 ES, "Paso 4: Actualizar la Línea de Tiempo", p. 82.
        controller.settlement.recordSettlementEvent("Evento Inexistente")
        assertNotNull(state.actionError)

        controller.settlement.recordSettlementEvent("Rivalidad")
        assertEquals("Rivalidad", state.settlementEvent)
    }

    @Test
    fun survivalLimitRisesWithInnovations() {
        // KDM 1.5 ES, "Límite de Supervivencia", p. 41: base 1 + Hovel (+1).
        val initial = state.survivalLimit
        assertEquals(1, initial)

        while (state.currentStep < 7) controller.flow.advance()
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val definition = state.resourceDefinitions.single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(definition.id, delta = 2))
        }

        controller.settlement.innovate("Choza")
        assertEquals(initial + 1, state.survivalLimit)
    }
}
