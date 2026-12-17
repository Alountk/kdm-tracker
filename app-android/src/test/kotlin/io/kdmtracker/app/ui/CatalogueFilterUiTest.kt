package io.kdmtracker.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import io.kdmtracker.app.LanternYearController
import io.kdmtracker.app.SettlementRepository
import io.kdmtracker.app.ui.settlement.InnovationsModel
import io.kdmtracker.app.ui.settlement.InnovationsPanel
import io.kdmtracker.app.ui.theme.KdmTheme
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Verifies the Innovation Catalogue's acquisition and category filter chips in Compose UI under
 * Robolectric (R3-FilterStateNotTestedInUI & R3-FilterChipLabelMatch).
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class CatalogueFilterUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun catalogueChipsFilterByAcquisitionAndCategory() {
        val controller = LanternYearController(SettlementRepository(InMemoryCampaignStore()))
        while (controller.state.value.currentStep < 3) controller.flow.advance()
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val definition =
                controller.state.value.resourceDefinitions
                    .single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(definition.id, delta = 1))
        }
        val model = InnovationsModel.of(state = controller.state.value)

        composeRule.setContent {
            KdmTheme {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    InnovationsPanel(model = model, onConfirm = {})
                }
            }
        }

        // Open the catalogue view from the entrance row.
        composeRule.onNodeWithText("Catálogo").performScrollTo().performClick()

        // Initially (ALL): Lenguaje (acquired) and Amoníaco (available) are both in the grid.
        composeRule.onNodeWithText("Lenguaje").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Amoníaco").performScrollTo().assertIsDisplayed()

        // Filter to NOT_ACQUIRED: Lenguaje disappears, Amoníaco & Choza remain.
        composeRule.onNodeWithText("No adquiridas", substring = true).performScrollTo().performClick()
        composeRule.onNodeWithText("Lenguaje").assertDoesNotExist()
        composeRule.onNodeWithText("Amoníaco").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Choza").performScrollTo().assertIsDisplayed()

        // Filter further by category Ciencia: Amoníaco remains, Choza (Hogar) disappears.
        composeRule.onNodeWithText("Ciencia", substring = true).performScrollTo().performClick()
        composeRule.onNodeWithText("Amoníaco").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Choza").assertDoesNotExist()
    }
}
