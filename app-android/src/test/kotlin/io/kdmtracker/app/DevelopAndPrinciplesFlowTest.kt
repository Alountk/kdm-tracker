package io.kdmtracker.app

import io.kdmtracker.core.domain.LocationId
import io.kdmtracker.core.domain.PrincipleCategory
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Plays the Settlement Develop step and Principle choices through the real controller (KDM 1.5 ES,
 * "Principios del Asentamiento", pp. 163-169, and "Fase de Asentamiento — Paso 7: Desarrollar",
 * pp. 84-85): principle selection/override, location prerequisites and costs, once-per-phase
 * innovation, crafting, and the 3x3 survivor gear grid cap.
 */
class DevelopAndPrinciplesFlowTest {
    private val repository = SettlementRepository(InMemoryCampaignStore())
    private val controller = LanternYearController(repository)

    private val state get() = controller.state.value

    private fun enterDevelopStep() {
        while (state.currentStep < 7) controller.flow.advance()
        assertEquals(7, state.currentStep)
    }

    private fun seedBasicResources(count: Int) {
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val definition = state.resourceDefinitions.single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(definition.id, delta = count))
        }
    }

    @Test
    fun principlesRecordOneChoicePerCategoryAndAllowOverriding() {
        // KDM 1.5 ES, "Principios del Asentamiento", pp. 163, 165, 167, 169.
        controller.settlement.choosePrinciple(PrincipleCategory.DEATH, "The First Grave → Graves")
        controller.settlement.choosePrinciple(
            PrincipleCategory.NEW_LIFE,
            "With Affection → Protect the Young",
        )

        assertEquals("The First Grave → Graves", state.chosenPrinciples[PrincipleCategory.DEATH])
        assertEquals(
            "With Affection → Protect the Young",
            state.chosenPrinciples[PrincipleCategory.NEW_LIFE],
        )

        controller.settlement.choosePrinciple(PrincipleCategory.CONVICTION, "Not A Principle")
        assertEquals("unknown principle choice", state.actionError)
        assertTrue(PrincipleCategory.CONVICTION !in state.chosenPrinciples)

        controller.settlement.choosePrinciple(PrincipleCategory.DEATH, "The First Harvest → Cannibalize")
        assertEquals(
            "The First Harvest → Cannibalize",
            state.chosenPrinciples[PrincipleCategory.DEATH],
        )
    }

    @Test
    fun buildingLocationsEnforcesPrerequisitesEndeavorsAndResources() {
        // KDM 1.5 ES, "Paso 7: Desarrollar", pp. 84-85.
        enterDevelopStep()

        // Leather Worker requires Skinnery and resources; without them it is blocked.
        val endeavorsBefore = state.endeavors
        controller.settlement.build("Leather Worker")
        assertNotNull(state.actionError)
        assertEquals(endeavorsBefore, state.endeavors)
        assertTrue(LocationId("leather_worker") !in repository.record.state.locations.built)

        // Building Skinnery unlocks the prerequisite, and seeded resources cover Leather Worker's cost.
        seedBasicResources(4)
        controller.settlement.build("Skinnery")
        controller.settlement.build("Leather Worker")
        assertTrue(LocationId("leather_worker") in repository.record.state.locations.built)

        // Building the same location twice is refused.
        controller.settlement.build("Leather Worker")
        assertNotNull(state.actionError)
    }

    @Test
    fun innovatingUnlocksConsequenceAndIsLimitedToOncePerPhase() {
        // KDM 1.5 ES, "Paso 7: Desarrollar (Innovar)", pp. 84-85.
        enterDevelopStep()
        seedBasicResources(5)

        // An innovation whose parent (Amoníaco) is not yet unlocked cannot be innovated.
        controller.settlement.innovate("Horno Linterna")
        assertNotNull(state.actionError)
        assertTrue(
            repository.record.state.innovations.innovations
                .none { it.names.es == "Horno Linterna" },
        )

        // Innovating an available consequence of Language succeeds once per Settlement Phase.
        controller.settlement.innovate("Amoníaco")
        assertTrue(
            repository.record.state.innovations.innovations
                .any { it.names.es == "Amoníaco" },
        )

        controller.settlement.innovate("Simposio")
        assertNotNull(state.actionError)
        assertTrue(
            repository.record.state.innovations.innovations
                .none { it.names.es == "Simposio" },
        )
    }

    @Test
    fun craftingRequiresBuiltLocationAndGearGridCapsAtNineItems() {
        // KDM 1.5 ES, "Paso 7: Desarrollar (Fabricar)", pp. 84-85, and "Equipo", p. 45 (3x3 grid).
        enterDevelopStep()
        seedBasicResources(10)

        // Crafting at an unbuilt location is blocked.
        controller.settlement.craft("Stone Circle", "Mehndi de Líder")
        assertNotNull(state.actionError)

        controller.settlement.craft("Weapon Crafter", "Hacha de Contrapeso")
        assertTrue(
            repository.record.state.gear
                .isNotEmpty(),
        )

        // A survivor's gear grid holds at most 9 items (3x3).
        val survivor = state.survivors.first()
        (1..9).forEach { i -> controller.survivors.assignGear(survivor.id, "Gear $i") }
        assertEquals(
            9,
            state.survivors
                .first()
                .gear.size,
        )

        controller.survivors.assignGear(survivor.id, "Gear 10")
        assertEquals("gear grid is full", state.actionError)
        assertEquals(
            9,
            state.survivors
                .first()
                .gear.size,
        )
    }
}
