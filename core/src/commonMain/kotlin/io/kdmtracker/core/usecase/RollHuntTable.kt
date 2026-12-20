package io.kdmtracker.core.usecase

import io.kdmtracker.core.content.ContentCatalog
import io.kdmtracker.core.domain.HuntRoll
import io.kdmtracker.core.domain.HuntTableEvent
import io.kdmtracker.core.rules.StepResult
import kotlin.random.Random

/**
 * Resolves a d100 Hunt Event Table roll (`1..100`, `00` stored as `100`) against [ContentCatalog].
 */
object RollHuntTable {
    /** Looks up [roll] in [catalog.huntTableEvents], blocking out-of-range or missing entries. */
    fun run(
        catalog: ContentCatalog,
        roll: Int,
    ): StepResult<HuntTableEvent> {
        if (roll !in HuntRoll.VALID) {
            return StepResult.Blocked("roll out of range")
        }
        val event =
            catalog.huntTableEventFor(roll)
                ?: return StepResult.Blocked("no hunt table event for $roll")
        return StepResult.Ok(event)
    }

    /** Rolls `1..100` using [random] and resolves the matching table entry. */
    fun roll(
        catalog: ContentCatalog,
        random: Random = Random.Default,
    ): StepResult<HuntTableEvent> = run(catalog, random.nextInt(HuntRoll.VALID.first, HuntRoll.VALID.last + 1))
}
