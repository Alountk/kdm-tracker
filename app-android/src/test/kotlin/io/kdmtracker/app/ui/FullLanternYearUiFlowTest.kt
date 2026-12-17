package io.kdmtracker.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import io.kdmtracker.app.AppComponents
import io.kdmtracker.app.KdmTrackerApp
import io.kdmtracker.app.LanternYearController
import io.kdmtracker.app.LanternYearViewModel
import io.kdmtracker.app.SettlementRepository
import io.kdmtracker.app.ui.settlement.StepFrameModel
import io.kdmtracker.app.ui.theme.KdmSymbols
import io.kdmtracker.core.domain.Ulid
import io.kdmtracker.core.persistence.InMemoryCampaignStore
import io.kdmtracker.core.sync.CampaignSummary
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals

/**
 * Plays a full lantern-year loop through the real [KdmTrackerApp] UI under Robolectric:
 * Prologue Victory → Settlement Steps 1–8 (assign departing survivor) → Step 11 → Hunt →
 * Showdown Setup & Victory → back to Settlement Step 1 in Lantern Year 2.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class FullLanternYearUiFlowTest {
    @get:Rule
    val composeRule = createComposeRule()

    private fun createViewModel(): LanternYearViewModel {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        var nextId = 1L
        val repository =
            SettlementRepository(
                InMemoryCampaignStore(),
                createCampaign = { name ->
                    CampaignSummary(
                        Ulid.generate(nextId++) { 0 }.value,
                        name,
                        "OWNER",
                        "",
                        emptyList(),
                    )
                },
            )
        return LanternYearViewModel(
            buildComponents = {
                AppComponents(
                    controller = LanternYearController(repository),
                )
            },
            dispatcher = Dispatchers.Unconfined,
            scope = scope,
        )
    }

    @Test
    fun fullLanternYearLoopThroughUiAdvancesToYearTwo() {
        val viewModel = createViewModel()
        composeRule.setContent {
            KdmTrackerApp(viewModel = viewModel)
        }

        // Create settlement -> starts in Prologue Showdown -> win Prologue.
        composeRule.onNodeWithText("New settlement").performTextInput("Kingsport")
        composeRule.onNodeWithText("Create").performClick()
        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()

        // Switch to Settlement tab and advance Steps 1 -> 8.
        composeRule.onNodeWithText("Asent.", ignoreCase = true).performClick()
        (2..8).forEach { nextStep ->
            composeRule
                .onNodeWithText("Avanzar al Paso $nextStep:", substring = true, ignoreCase = true)
                .performScrollTo()
                .performClick()
        }

        // Step 8: assign one departing survivor so Step 11 can commit to Hunt.
        composeRule
            .onAllNodesWithText(KdmSymbols.glyph("sync_alt"))
            .onFirst()
            .performScrollTo()
            .performClick()
        composeRule.onAllNodesWithText("Sin nombre").onFirst().performClick()
        composeRule.onNodeWithText("1/4 ASIGNADOS", ignoreCase = true).performScrollTo().assertIsDisplayed()

        // Advance Steps 8 -> 11, then close the Settlement Phase into Hunt.
        (9..11).forEach { nextStep ->
            composeRule
                .onNodeWithText("Avanzar al Paso $nextStep:", substring = true, ignoreCase = true)
                .performScrollTo()
                .performClick()
        }
        composeRule
            .onNodeWithText(StepFrameModel.CLOSE_PHASE_LABEL.uppercase())
            .performScrollTo()
            .performClick()

        // Hunt: set up and enter Showdown.
        composeRule.onNodeWithText("Caza", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Set up").performScrollTo().performClick()
        composeRule.onNodeWithText("ENFRENTAMIENTO", ignoreCase = true).performScrollTo().performClick()

        // Showdown: prepare encounter and win -> back to Settlement Step 1 in Year 2.
        composeRule.onNodeWithText("Enfrent.", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Preparar (", substring = true).performScrollTo().performClick()
        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()

        composeRule.onNodeWithText("Asent.", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Paso 1.", substring = true).performScrollTo().assertIsDisplayed()
        assertEquals(2, viewModel.state.value?.lanternYear)
    }
}
