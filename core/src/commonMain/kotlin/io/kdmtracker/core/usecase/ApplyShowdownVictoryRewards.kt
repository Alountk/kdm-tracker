package io.kdmtracker.core.usecase

import io.kdmtracker.core.content.ContentCatalog
import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.LocationId
import io.kdmtracker.core.domain.SettlementRecord
import io.kdmtracker.core.domain.ShowdownStatus

/**
 * Applies monster-specific settlement rewards when a Showdown ends in [ShowdownStatus.VICTORY].
 *
 * For Gorm (`gorm.md` §5.5):
 * - First victory unlocks `Gormery` and `Gormchymist`, and grants `Nigredo` if not yet innovated.
 * - If the settlement has `Canto de los Valientes`, removes `Clima Gorm` from `lanternYear + 1`.
 */
object ApplyShowdownVictoryRewards {
    private val gormLocations = listOf(LocationId("gormery"), LocationId("gormchymist"))
    private val nigredoId = InnovationId("gorm.nigredo")
    private val songOfTheBraveId = InnovationId("canto_de_los_valientes")

    fun run(
        record: SettlementRecord,
        catalog: ContentCatalog,
    ): SettlementRecord {
        if (record.state.showdown.status != ShowdownStatus.VICTORY) return record
        if (record.state.showdown.monster != "Gorm") return record

        var locations = record.state.locations
        for (locId in gormLocations) {
            if (locId !in locations.built) {
                catalog.locationDefinitions.firstOrNull { it.id == locId }?.let { loc ->
                    locations = locations.with(loc)
                }
            }
        }

        var innovations = record.state.innovations
        if (innovations.innovations.none { it.id == nigredoId }) {
            catalog.innovationDefinitions.firstOrNull { it.id == nigredoId }?.let { inn ->
                innovations = innovations.with(inn.copy(unlockedInYear = record.settlement.lanternYear))
            }
        }

        var timeline = record.state.timeline
        val hasSongOfTheBrave = innovations.innovations.any { it.id == songOfTheBraveId }
        if (hasSongOfTheBrave) {
            val nextYear = record.settlement.lanternYear + 1
            timeline =
                timeline.copy(
                    entries =
                        timeline.entries.filterNot {
                            it.lanternYear == nextYear && it.label == "Clima Gorm"
                        },
                )
        }

        return record.copy(
            state =
                record.state.copy(
                    locations = locations,
                    innovations = innovations,
                    timeline = timeline,
                ),
        )
    }
}
