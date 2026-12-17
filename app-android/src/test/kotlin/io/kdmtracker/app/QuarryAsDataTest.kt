package io.kdmtracker.app

import io.kdmtracker.app.ui.hunt.HuntBoardFrame
import io.kdmtracker.core.content.ContentBundle
import io.kdmtracker.core.content.ContentCatalog
import io.kdmtracker.core.content.ContentPack
import io.kdmtracker.core.content.Core16Content
import io.kdmtracker.core.domain.HuntSpaceKind
import io.kdmtracker.core.domain.QuarryDefinition
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Verifies E2 ("quarries as data"): a quarry declared only in a [ContentPack]'s
 * [ContentBundle.quarryDefinitions] drives [SetUpHunt] and [HuntBoardFrame] with zero code
 * changes.
 */
class QuarryAsDataTest {
    @Test
    fun packQuarryDefinitionDrivesSetUpHuntAndHuntBoardFrame() {
        val customQuarry =
            QuarryDefinition(
                name = "Gorm",
                shortName = "Gorm",
                monsterEventIndices = listOf(1, 3, 7, 10),
                beastHomeByLevel = mapOf(1 to 5, 2 to 8, 3 to 10),
            )
        val pack =
            ContentPack(
                id = "test-gorm",
                version = "1.0.0",
                name = "Test Gorm",
                bundle = ContentBundle(quarryDefinitions = listOf(customQuarry)),
            )
        val catalog = ContentCatalog(listOf(Core16Content.pack, pack))
        val repository = SettlementRepository(InMemoryCampaignStore())
        val controller = LanternYearController(repository, catalog = catalog)

        assertTrue("Gorm" in controller.state.value.quarries)

        controller.hunt.setUpHunt("Gorm", level = 2, players = 4)
        val hunt = repository.record.state.hunt

        assertEquals(8, hunt.monsterPosition)
        assertEquals(
            listOf(1, 3, 7, 10),
            hunt.spaces.indices.filter { hunt.spaces[it].kind == HuntSpaceKind.MONSTER_E },
        )

        val frame = HuntBoardFrame.from(hunt, catalog.quarryDefinitionFor("Gorm"))
        assertEquals("E. Gorm", frame.spaces[3].label)
        assertEquals("Ojo Gorm", frame.spaces[3].subLabel)
    }
}
