package io.kdmtracker.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.kdmtracker.app.LanternYearController
import io.kdmtracker.app.SettlementRepository
import io.kdmtracker.app.ui.settlement.InnovationCard
import io.kdmtracker.app.ui.settlement.InnovationCardView
import io.kdmtracker.app.ui.settlement.InnovationsModel
import io.kdmtracker.app.ui.settlement.InnovationsPanel
import io.kdmtracker.app.ui.settlement.PhaseState
import io.kdmtracker.app.ui.theme.KdmTheme
import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.ResourceEntry
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals

/**
 * Pins the Innovaciones panel and card styling contracts (`InnovationsPanel`,
 * `InnovationCardView`) under Robolectric so typography, badges, and state-specific actions cannot
 * regress silently.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class InnovationsStyleRegressionTest {
    @get:Rule
    val composeRule = createComposeRule()

    private fun sampleCard(survivalBonus: Int = 1) =
        InnovationCard(
            id = InnovationId("amoniaco"),
            name = "Amoníaco",
            category = "Ciencia",
            subtitle = "Consecuencia de Lenguaje",
            effect = "Los supervivientes que parten ganan +1 a supervivencia.",
            survivalBonus = survivalBonus,
            consequenceNote = "Desbloquea: Horno Linterna",
        )

    private fun textStyleOf(nodeText: String): TextLayoutResult {
        val results = mutableListOf<TextLayoutResult>()
        val node = composeRule.onNodeWithText(nodeText).fetchSemanticsNode()
        val action = node.config[SemanticsActions.GetTextLayoutResult]
        action.action?.invoke(results)
        return results.first()
    }

    @Test
    fun offerCardPinsTypographyBadgesAndSelectionToggle() {
        composeRule.setContent {
            KdmTheme {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    InnovationCardView(
                        card = sampleCard(),
                        phaseState = PhaseState.OFFER,
                        selected = false,
                        onPick = {},
                    )
                    InnovationCardView(
                        card =
                            sampleCard(survivalBonus = 0).copy(
                                name = "Pintura",
                                category = "Arte",
                                consequenceNote = null,
                            ),
                        phaseState = PhaseState.OFFER,
                        selected = true,
                        onPick = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText("CIENCIA").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Amoníaco").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Límite de Supervivencia +1").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Desbloquea: Horno Linterna").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("SELECCIONAR").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("SELECCIONADA").performScrollTo().assertIsDisplayed()

        val titleStyle = textStyleOf("Amoníaco").layoutInput.style
        assertEquals(13.sp, titleStyle.fontSize)
        assertEquals(FontWeight.Bold, titleStyle.fontWeight)

        val chipStyle = textStyleOf("CIENCIA").layoutInput.style
        assertEquals(9.sp, chipStyle.fontSize)
        assertEquals(FontWeight.Bold, chipStyle.fontWeight)
    }

    @Test
    fun unaffordableAndConsumedCardStatesRenderExpectedActions() {
        composeRule.setContent {
            KdmTheme {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    InnovationCardView(
                        card = sampleCard(),
                        phaseState = PhaseState.UNAFFORDABLE,
                        onPick = {},
                    )
                    InnovationCardView(
                        card = sampleCard().copy(name = "Simposio"),
                        phaseState = PhaseState.USED_THIS_PHASE,
                        onPick = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText("REQUIERE COSTE").performScrollTo().assertIsDisplayed()
        composeRule
            .onNodeWithText("INERTE")
            .performScrollTo()
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun panelRendersShortOnResourcesAndReadyStates() {
        val controller = LanternYearController(SettlementRepository(InMemoryCampaignStore()))
        val shortModel = InnovationsModel.of(state = controller.state.value)

        while (controller.state.value.currentStep < 3) controller.flow.advance()
        listOf("Hueso de Monstruo", "Órgano de Monstruo", "Piel de Monstruo").forEach { spanish ->
            val definition =
                controller.state.value.resourceDefinitions
                    .single { it.names.es == spanish }
            controller.settlement.addResource(ResourceEntry(definition.id, delta = 1))
        }
        val readyModel = InnovationsModel.of(state = controller.state.value)

        composeRule.setContent {
            KdmTheme {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    InnovationsPanel(model = shortModel, onConfirm = {})
                    InnovationsPanel(model = readyModel, onConfirm = {})
                }
            }
        }

        composeRule.onNodeWithText("Catálogo").performScrollTo().assertIsDisplayed()
    }
}
