package io.kdmtracker.core.content

import io.kdmtracker.core.domain.LocationId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class GormGearTest {
    @Test
    fun gormPackExposesTwentyGearAndFifteenGormeryRecipesWhenComposed() {
        val selection = PackRegistry.shipped.select(listOf(GormContent.pack.id))
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)

        val catalog = result.catalog
        val gormGear = catalog.gearDefinitions.filter { it.id.value.startsWith("gorm.") }
        assertEquals(20, gormGear.size)
        gormGear.forEach { gear ->
            assertEquals(gear.id, ContentIdentity.gearIdFor(gear.names.es))
        }

        val gormery = assertNotNull(catalog.locationDefinitions.firstOrNull { it.id == LocationId("gormery") })
        assertEquals(15, gormery.recipes.size)
        assertNotNull(gormery.description)

        val gearIds = catalog.gearDefinitions.map { it.id }.toSet()
        val resourceIds = catalog.resourceDefinitions.map { it.id }.toSet()
        gormery.recipes.forEach { recipe ->
            assertTrue(recipe.gearId in gearIds, "missing gear ${recipe.gearId}")
            recipe.resourceCost.keys.forEach { resId ->
                assertTrue(resId in resourceIds, "missing resource $resId")
            }
        }
    }
}
