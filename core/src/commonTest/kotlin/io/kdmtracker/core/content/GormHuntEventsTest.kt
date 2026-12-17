package io.kdmtracker.core.content

import io.kdmtracker.core.domain.HuntEventKind
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GormHuntEventsTest {
    @Test
    fun gormPackExposesSevenMonsterHuntEventsWhenComposed() {
        val selection = PackRegistry.shipped.select(listOf(GormContent.pack.id))
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)

        val events = result.catalog.huntEventsFor("Gorm")
        val gormOnly = events.filter { it.kind == HuntEventKind.MONSTER }
        assertEquals(7, gormOnly.size)
        assertEquals(7, gormOnly.count { it.monster == "Gorm" })
        assertEquals(
            setOf(
                "Campos de Apareamiento",
                "Dolor Desgarrador de Cabeza",
                "El Luto del Toro",
                "Horizonte de Huesos",
                "La Pieza del Deportista",
                "Palmas con Sarna",
                "Tierra Aplastada",
            ),
            gormOnly.map { it.name }.toSet(),
        )
    }
}
