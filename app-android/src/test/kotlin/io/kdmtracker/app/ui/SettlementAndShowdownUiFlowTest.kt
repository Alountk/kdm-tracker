package io.kdmtracker.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import io.kdmtracker.app.AppComponents
import io.kdmtracker.app.KdmTrackerApp
import io.kdmtracker.app.LanternYearController
import io.kdmtracker.app.LanternYearViewModel
import io.kdmtracker.app.SettlementRepository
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

/**
 * Exercises end-to-end UI flows across [KdmTrackerApp] under Robolectric: Prologue showdown
 * victory → Settlement steps 1–3, and tab navigation to Survivors and Hunt.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SettlementAndShowdownUiFlowTest {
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

    private fun launchAndCreateSettlement(name: String = "Kingsport") {
        composeRule.setContent {
            KdmTrackerApp(viewModel = createViewModel())
        }
        composeRule.onNodeWithText("New settlement").performTextInput(name)
        composeRule.onNodeWithText("Create").performClick()
    }

    @Test
    fun prologueVictoryEntersSettlementAndAdvancesToStepThree() {
        launchAndCreateSettlement()

        // Campaign opens in the Prologue Showdown; winning transitions to Settlement Step 1.
        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()
        composeRule.onNodeWithText("Asent.", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Paso 1.", substring = true).performScrollTo().assertIsDisplayed()

        composeRule
            .onNodeWithText("Avanzar al Paso 2:", substring = true, ignoreCase = true)
            .performScrollTo()
            .performClick()
        composeRule.onNodeWithText("Paso 2.", substring = true).performScrollTo().assertIsDisplayed()

        composeRule
            .onNodeWithText("Avanzar al Paso 3:", substring = true, ignoreCase = true)
            .performScrollTo()
            .performClick()
        composeRule.onNodeWithText("Paso 3.", substring = true).performScrollTo().assertIsDisplayed()
    }

    @Test
    fun survivorAndHuntTabsRenderTheirScreens() {
        launchAndCreateSettlement()

        composeRule.onNodeWithText("Superv.", ignoreCase = true).performClick()
        composeRule.onNodeWithText("SUPERVIVENCIA", ignoreCase = true).assertIsDisplayed()

        composeRule.onNodeWithText("Caza", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Set up the hunt").assertIsDisplayed()
    }
}
