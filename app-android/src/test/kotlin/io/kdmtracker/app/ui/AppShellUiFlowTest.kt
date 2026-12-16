package io.kdmtracker.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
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
 * Smoke-tests the real [KdmTrackerApp] composable under Robolectric: Home → open seeded
 * campaign → switch shell tabs → exit back to Home.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class AppShellUiFlowTest {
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
    fun homeOpensCampaignSwitchesTabsAndExitsToHome() {
        val viewModel = createViewModel()
        composeRule.setContent {
            KdmTrackerApp(viewModel = viewModel)
        }

        composeRule.onNodeWithText("New settlement").assertIsDisplayed()
        composeRule.onNodeWithText("New settlement").performTextInput("Kingsport")
        composeRule.onNodeWithText("Create").performClick()

        composeRule.onNodeWithText("Superv.", ignoreCase = true).assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Asent.", ignoreCase = true).assertIsDisplayed()
        composeRule.onNodeWithText("Salir", ignoreCase = true).performClick()

        composeRule.onNodeWithText("New settlement").assertIsDisplayed()
    }
}
