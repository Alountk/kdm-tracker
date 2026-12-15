package io.kdmtracker.app

import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.LocationId
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Drives the **default seeded** campaign end to end through the control that would have caught both
 * develop-economy criticals: entering Step 3 funds the endeavor pool, the ledger is funded through
 * the manual "record a resource" bridge, Innovate succeeds at the seeded (already-built) Lantern
 * Hoard, a location is built, an endeavor is spent, and every mutation persists to the store.
 *
 * Everything runs over the shipped `core-1.6` seed and the real [LanternYearController]; no test
 * catalog is injected, so the path a player takes is the path under test.
 */
class SettlementEconomyEndToEndTest {
    @Test
    fun theSeededCampaignFundsStepThreeThenInnovatesBuildsSpendsAndPersists() {
        val store = InMemoryCampaignStore()
        val controller = LanternYearController(SettlementRepository(store))

        controller.flow.advance()
        assertEquals(2, controller.state.value.currentStep)
        assertEquals(0, controller.state.value.endeavors)

        controller.flow.advance()
        assertEquals(3, controller.state.value.currentStep)
        assertEquals(4, controller.state.value.endeavors, "Step 3 funds the pool from the population")

        controller.flow.previous()
        controller.flow.selectStep(3)
        assertEquals(4, controller.state.value.endeavors, "a Step 3 revisit must not double-fund")

        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val definition =
                controller.state.value.resourceDefinitions
                    .single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(definition.id, 1))
        }
        assertNull(controller.state.value.actionError, "the manual resource bridge records gains")

        controller.settlement.innovate("Amoníaco")
        assertNull(controller.state.value.actionError)
        val afterInnovate = controller.state.value.record
        assertTrue(
            afterInnovate!!
                .state.innovations.innovations
                .any { it.id == InnovationId("amoniaco") },
            "Innovate unlocks a deck card at the seeded, built Lantern Hoard",
        )
        assertEquals(3, afterInnovate.settlement.endeavors)

        controller.settlement.build("Skinnery")
        assertNull(controller.state.value.actionError)
        assertTrue(
            LocationId("skinnery") in
                controller.state.value.record!!
                    .state.locations.built,
        )

        controller.settlement.spendEndeavor()
        assertNull(controller.state.value.actionError)
        // The merged Skinnery is the 1.5 card: it charges the rulebook's 1 endeavor to build,
        // which the bare seed entry (merged away by id) used to waive.
        assertEquals(
            1,
            controller.state.value.record!!
                .settlement.endeavors,
        )

        val persisted = SettlementRepository(store).record
        assertEquals(controller.state.value.record, persisted)
        assertTrue(LocationId("lantern_hoard") in persisted.state.locations.built)
        assertTrue(LocationId("skinnery") in persisted.state.locations.built)
        assertTrue(
            persisted.state.innovations.innovations
                .any { it.id == InnovationId("language") },
        )
    }

    @Test
    fun spendingByMaterialConsumesBasicResourceFirstThenVariants() {
        val controller = LanternYearController(SettlementRepository(InMemoryCampaignStore()))
        val boneBasic =
            controller.state.value.resourceDefinitions
                .single { it.id == io.kdmtracker.core.domain.ResourceMaterial.BONE.basicId }
        val boneVariant =
            controller.state.value.resourceDefinitions.first {
                it.materials == setOf(io.kdmtracker.core.domain.ResourceMaterial.BONE) && it.id != boneBasic.id
            }

        controller.settlement.addResource(ResourceEntry(boneBasic.id, 1))
        controller.settlement.addResource(ResourceEntry(boneVariant.id, 2))
        controller.settlement.addResource(ResourceEntry(boneBasic.id, -2))

        assertNull(controller.state.value.actionError)
        val storage = requireNotNull(controller.state.value.record).storage()
        assertEquals(0, storage.firstOrNull { it.id == boneBasic.id }?.quantity ?: 0)
        assertEquals(1, storage.firstOrNull { it.id == boneVariant.id }?.quantity ?: 0)
    }
}
