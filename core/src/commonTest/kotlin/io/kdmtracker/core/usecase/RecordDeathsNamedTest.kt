package io.kdmtracker.core.usecase

import io.kdmtracker.core.domain.HybridLogicalClock
import io.kdmtracker.core.domain.Settlement
import io.kdmtracker.core.domain.SettlementPhase
import io.kdmtracker.core.domain.SettlementRecord
import io.kdmtracker.core.domain.SettlementState
import io.kdmtracker.core.domain.Survivor
import io.kdmtracker.core.domain.SurvivorStatus
import io.kdmtracker.core.domain.SyncMeta
import io.kdmtracker.core.domain.Ulid
import io.kdmtracker.core.rules.StepResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class RecordDeathsNamedTest {
    private val s1 = Survivor(id = Ulid.generate(1L) { 0 }, name = "A", status = SurvivorStatus.DEPARTING)
    private val s2 = Survivor(id = Ulid.generate(2L) { 0 }, name = "B", status = SurvivorStatus.DEPARTING)
    private val s3 = Survivor(id = Ulid.generate(3L) { 0 }, name = "C", status = SurvivorStatus.ALIVE)

    private fun record(): SettlementRecord =
        SettlementRecord(
            settlement =
                Settlement(
                    id = Ulid.generate(10L) { 0 },
                    campaignId = Ulid.generate(11L) { 0 },
                    name = "Kingsport",
                    lanternYear = 1,
                    phase = SettlementPhase.SHOWDOWN,
                    currentStep = 1,
                    endeavors = 0,
                    population = 3,
                    settlementEvent = null,
                    sync = SyncMeta(HybridLogicalClock(0, 0)),
                ),
            state = SettlementState(survivors = listOf(s1, s2, s3)),
        )

    @Test
    fun killsOnlyTheSelectedNamedSurvivors() {
        val ok = assertIs<StepResult.Ok<SettlementRecord>>(RecordDeaths.run(record(), setOf(s2.id)))
        val byId =
            ok.value.state.survivors
                .associateBy { it.id }

        assertEquals(SurvivorStatus.DEPARTING, byId.getValue(s1.id).status)
        assertEquals(SurvivorStatus.DEAD, byId.getValue(s2.id).status)
        assertEquals(SurvivorStatus.ALIVE, byId.getValue(s3.id).status)
        assertEquals(1, ok.value.state.deaths)
        assertEquals(2, ok.value.settlement.population)
    }

    @Test
    fun blocksWhenEmptyOrOnlyDeadSurvivorsSelected() {
        assertIs<StepResult.Blocked>(RecordDeaths.run(record(), emptySet()))

        val deadOnly = assertIs<StepResult.Ok<SettlementRecord>>(RecordDeaths.run(record(), setOf(s1.id))).value
        assertIs<StepResult.Blocked>(RecordDeaths.run(deadOnly, setOf(s1.id)))
    }
}
