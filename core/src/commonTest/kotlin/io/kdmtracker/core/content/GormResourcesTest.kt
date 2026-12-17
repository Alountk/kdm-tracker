package io.kdmtracker.core.content

import io.kdmtracker.core.domain.ResourceCategory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull

class GormResourcesTest {
    @Test
    fun gormPackExposesAllSixteenResourcesWithIdentityAndGormSourceGroup() {
        val selection = PackRegistry.shipped.select(listOf(GormContent.pack.id))
        assertIs<PackSelection.Ok>(selection)
        val packs = selection.enabled.map { checkNotNull(PackRegistry.shipped.find(it)) }
        val result = ContentCatalogComposer.compose(packs)
        assertIs<CatalogResult.Ok>(result)

        val catalog = result.catalog
        val gormGroup = assertNotNull(catalog.resourceGroups()["Gorm"])
        assertEquals(16, gormGroup.size)
        assertEquals(12, gormGroup.count { it.category == ResourceCategory.MONSTER })
        assertEquals(4, gormGroup.count { it.category == ResourceCategory.SPECIAL })

        gormGroup.forEach { def ->
            val resolvedId = assertNotNull(ContentIdentity.resourceIdFor(def.names.es))
            assertEquals(def.id, resolvedId)
        }
    }
}
