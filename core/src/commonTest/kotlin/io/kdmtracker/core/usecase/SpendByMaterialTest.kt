package io.kdmtracker.core.usecase

import io.kdmtracker.core.domain.HybridLogicalClock
import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.ResourceCategory
import io.kdmtracker.core.domain.ResourceDefinition
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.domain.ResourceId
import io.kdmtracker.core.domain.ResourceMaterial
import io.kdmtracker.core.domain.Settlement
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.SettlementRecord
import io.kdmtracker.core.domain.SettlementState
import io.kdmtracker.core.domain.Storage
import io.kdmtracker.core.domain.SyncMeta
import io.kdmtracker.core.domain.Ulid
import io.kdmtracker.core.rules.StepResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class SpendByMaterialTest {
    private val definitions =
        listOf(
            ResourceDefinition(
                id = ResourceMaterial.BONE.basicId,
                names = LocalizedText(es = "Hueso de Monstruo"),
                category = ResourceCategory.BASIC,
                materials = setOf(ResourceMaterial.BONE),
            ),
            ResourceDefinition(
                id = ResourceId("garra_de_leon"),
                names = LocalizedText(es = "Garra de León"),
                category = ResourceCategory.MONSTER,
                materials = setOf(ResourceMaterial.BONE),
            ),
            ResourceDefinition(
                id = ResourceId("craneo"),
                names = LocalizedText(es = "Cráneo"),
                category = ResourceCategory.BASIC,
                materials = setOf(ResourceMaterial.BONE),
            ),
            ResourceDefinition(
                id = ResourceId("wildcard"),
                names = LocalizedText(es = "???"),
                category = ResourceCategory.BASIC,
                materials = setOf(ResourceMaterial.BONE, ResourceMaterial.HIDE, ResourceMaterial.ORGAN),
            ),
        )

    private fun recordWith(vararg entries: ResourceEntry): SettlementRecord =
        SettlementRecord(
            settlement =
                Settlement(
                    id = Ulid.generate(1L) { 0 },
                    campaignId = Ulid.generate(2L) { 0 },
                    name = "Settlement",
                    lanternYear = 1,
                    phase = SettlementPhase.SETTLEMENT,
                    currentStep = 7,
                    endeavors = 1,
                    population = 4,
                    settlementEvent = null,
                    sync = SyncMeta(HybridLogicalClock(0, 0)),
                ),
            state = SettlementState(resourceEntries = entries.toList()),
        )

    @Test
    fun spendsBasicResourceFirstThenVariantsInIdOrder() {
        val record =
            recordWith(
                ResourceEntry(ResourceMaterial.BONE.basicId, 1),
                ResourceEntry(ResourceId("garra_de_leon"), 2),
                ResourceEntry(ResourceId("craneo"), 2),
            )

        val after =
            assertIs<StepResult.Ok<SettlementRecord>>(
                SpendByMaterial.run(record, ResourceMaterial.BONE, amount = 4, definitions = definitions),
            ).value

        assertEquals(0, Storage.quantityOf(after.state.resourceEntries, ResourceMaterial.BONE.basicId))
        assertEquals(0, Storage.quantityOf(after.state.resourceEntries, ResourceId("craneo")))
        assertEquals(1, Storage.quantityOf(after.state.resourceEntries, ResourceId("garra_de_leon")))
        assertEquals(1, Storage.byMaterial(after.state.resourceEntries, definitions)[ResourceMaterial.BONE])
    }

    @Test
    fun refusesOverdrawAndIgnoresMultiMaterialWildcards() {
        val record =
            recordWith(
                ResourceEntry(ResourceMaterial.BONE.basicId, 1),
                ResourceEntry(ResourceId("wildcard"), 5),
            )

        val blocked =
            assertIs<StepResult.Blocked>(
                SpendByMaterial.run(record, ResourceMaterial.BONE, amount = 2, definitions = definitions),
            )
        assertEquals("insufficient hueso", blocked.reason)
    }

    @Test
    fun refusesNonPositiveAmount() {
        val record = recordWith(ResourceEntry(ResourceMaterial.BONE.basicId, 2))

        val blocked =
            assertIs<StepResult.Blocked>(
                SpendByMaterial.run(record, ResourceMaterial.BONE, amount = 0, definitions = definitions),
            )
        assertEquals("invalid spend amount", blocked.reason)
    }
}
