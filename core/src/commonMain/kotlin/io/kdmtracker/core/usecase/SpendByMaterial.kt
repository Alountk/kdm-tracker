package io.kdmtracker.core.usecase

import io.kdmtracker.core.domain.ResourceDefinition
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.domain.ResourceMaterial
import io.kdmtracker.core.domain.SettlementRecord
import io.kdmtracker.core.domain.Storage
import io.kdmtracker.core.rules.StepResult

/**
 * Spends [amount] units of [material] from the settlement ledger: the material's basic resource
 * ([ResourceMaterial.basicId]) is spent first, followed by single-material variants in id order.
 *
 * Wildcards and multi-material resources are never spent automatically because they commit to no
 * single bucket. Refuses with [StepResult.Blocked] when total single-material stock is short.
 */
object SpendByMaterial {
    fun run(
        record: SettlementRecord,
        material: ResourceMaterial,
        amount: Int,
        definitions: List<ResourceDefinition>,
    ): StepResult<SettlementRecord> {
        if (amount < 1) {
            return StepResult.Blocked("invalid spend amount")
        }
        val available = Storage.byMaterial(record.state.resourceEntries, definitions)[material] ?: 0
        if (available < amount) {
            return StepResult.Blocked("insufficient ${material.names.es.lowercase()}")
        }
        val candidates =
            listOf(material.basicId) +
                definitions
                    .filter { it.materials == setOf(material) && it.id != material.basicId }
                    .map { it.id }
                    .sortedBy { it.value }
        var remaining = amount
        val additions = mutableListOf<ResourceEntry>()
        for (id in candidates) {
            if (remaining == 0) break
            val stock = Storage.quantityOf(record.state.resourceEntries, id)
            if (stock <= 0) continue
            val take = minOf(stock, remaining)
            additions += ResourceEntry(id = id, delta = -take)
            remaining -= take
        }
        return StepResult.Ok(
            record.copy(
                state =
                    record.state.copy(
                        resourceEntries = record.state.resourceEntries + additions,
                    ),
            ),
        )
    }
}
