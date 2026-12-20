package io.kdmtracker.core.content

import io.kdmtracker.core.domain.HuntTableEvent
import io.kdmtracker.core.rules.StepResult
import io.kdmtracker.core.usecase.RollHuntTable
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class Core15HuntTableEventsTest {
    @Test
    fun shippedBaseCatalogCoversAllOneHundredHuntTableEvents() {
        val selection = PackRegistry.shipped.select(emptyList())
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)

        val table = result.catalog.huntTableEvents
        assertEquals((1..100).toList(), table.map { it.number })
        table.forEach { entry ->
            assertTrue(entry.name.isNotBlank(), "blank name for #${entry.number}")
            assertTrue(entry.text.isNotBlank(), "blank text for #${entry.number}")
        }

        val first = assertIs<StepResult.Ok<HuntTableEvent>>(RollHuntTable.run(result.catalog, 1))
        assertEquals("Faroles Rotos", first.value.name)

        val last = assertIs<StepResult.Ok<HuntTableEvent>>(RollHuntTable.run(result.catalog, 100))
        assertEquals(100, last.value.number)
    }
}
