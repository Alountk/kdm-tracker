package io.kdmtracker.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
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
 * Exercises interactive UI flows on Hunt and Settlement Step 7 (Develop) under Robolectric.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class HuntAndDevelopUiFlowTest {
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
    fun huntSetupAdvancesPartyAndBlocksUntilEventResolved() {
        launchAndCreateSettlement()

        composeRule.onNodeWithText("Caza", ignoreCase = true).performClick()
        composeRule.onNodeWithText("Set up").performScrollTo().performClick()

        composeRule.onNodeWithText("Casillas 0 - 12", substring = true).performScrollTo().assertIsDisplayed()

        composeRule
            .onNodeWithText("Avanzar Supervivientes (+1 Casilla)", ignoreCase = true)
            .performScrollTo()
            .performClick()

        composeRule
            .onNodeWithText("Resuelve el evento para avanzar", ignoreCase = true)
            .performScrollTo()
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun settlementAdvancesToDevelopStep() {
        launchAndCreateSettlement()

        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()
        composeRule.onNodeWithText("Asent.", ignoreCase = true).performClick()

        (2..7).forEach { nextStep ->
            composeRule
                .onNodeWithText("Avanzar al Paso $nextStep:", substring = true, ignoreCase = true)
                .performScrollTo()
                .performClick()
        }

        composeRule.onNodeWithText("Paso 7.", substring = true).performScrollTo().assertIsDisplayed()
    }
}
