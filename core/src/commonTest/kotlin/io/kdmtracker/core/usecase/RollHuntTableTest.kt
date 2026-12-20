package io.kdmtracker.core.usecase

import io.kdmtracker.core.content.ContentBundle
import io.kdmtracker.core.content.ContentCatalog
import io.kdmtracker.core.content.ContentPack
import io.kdmtracker.core.domain.HuntTableEvent
import io.kdmtracker.core.rules.StepResult
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class RollHuntTableTest {
    private val sampleEvents =
        listOf(
            HuntTableEvent(number = 42, name = "Evento 42", text = "Texto 42"),
            HuntTableEvent(number = 1, name = "Faroles Rotos", text = "Texto 1"),
            HuntTableEvent(number = 100, name = "Cosecha", text = "Texto 100"),
        )

    private val catalog =
        ContentCatalog(
            listOf(
                ContentPack(
                    id = "test",
                    version = "1",
                    name = "Test",
                    bundle = ContentBundle(huntTableEvents = sampleEvents),
                ),
            ),
        )

    @Test
    fun catalogSortsAndResolvesHuntTableEventsByNumber() {
        assertEquals(listOf(1, 42, 100), catalog.huntTableEvents.map { it.number })
        assertEquals("Faroles Rotos", catalog.huntTableEventFor(1)?.name)
        assertEquals("Cosecha", catalog.huntTableEventFor(100)?.name)
    }

    @Test
    fun runBlocksOutOfRangeAndMissingRolls() {
        assertIs<StepResult.Blocked>(RollHuntTable.run(catalog, 0))
        assertIs<StepResult.Blocked>(RollHuntTable.run(catalog, 101))
        assertIs<StepResult.Blocked>(RollHuntTable.run(catalog, 50))
    }

    @Test
    fun runAndRollResolveMatchingEntry() {
        val ok = assertIs<StepResult.Ok<HuntTableEvent>>(RollHuntTable.run(catalog, 42))
        assertEquals("Evento 42", ok.value.name)

        val fullCatalog =
            ContentCatalog(
                listOf(
                    ContentPack(
                        id = "full",
                        version = "1",
                        name = "Full",
                        bundle =
                            ContentBundle(
                                huntTableEvents = (1..100).map { HuntTableEvent(it, "E$it", "T$it") },
                            ),
                    ),
                ),
            )
        val rolled = assertIs<StepResult.Ok<HuntTableEvent>>(RollHuntTable.roll(fullCatalog, Random(7)))
        assertEquals("E${rolled.value.number}", rolled.value.name)
    }
}
