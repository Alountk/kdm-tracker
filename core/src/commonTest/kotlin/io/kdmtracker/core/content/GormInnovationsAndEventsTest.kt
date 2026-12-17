package io.kdmtracker.core.content

import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.TimelineEntry
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class GormInnovationsAndEventsTest {
    @Test
    fun gormPackExposesInnovationsFightingArtsSettlementEventAndTimeline() {
        val selection = PackRegistry.shipped.select(listOf(GormContent.pack.id))
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)

        val catalog = result.catalog
        val gormInnovations = catalog.innovationDefinitions.filter { it.id.value.startsWith("gorm.") }
        assertEquals(4, gormInnovations.size)
        gormInnovations.forEach { inn ->
            assertEquals(inn.id, ContentIdentity.innovationIdFor(inn.names.es))
        }
        val nigredo = assertNotNull(gormInnovations.firstOrNull { it.id == InnovationId("gorm.nigredo") })
        assertEquals(listOf("Albedo"), nigredo.consequences)
        assertEquals(1, nigredo.survivalLimitBonus)

        assertTrue(
            catalog.fightingArts.containsAll(listOf("Epilepsia del Cebo", "Caza Descomunal", "Objeto Inamovible")),
        )
        assertTrue("Clima Gorm" in catalog.settlementEvents)
        assertTrue(TimelineEntry(1, "Se Acerca la Tormenta") in catalog.timeline)
    }
}
