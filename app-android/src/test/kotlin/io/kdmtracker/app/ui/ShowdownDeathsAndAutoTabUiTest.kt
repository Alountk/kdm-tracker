package io.kdmtracker.app.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import io.kdmtracker.app.AppComponents
import io.kdmtracker.app.KdmTrackerApp
import io.kdmtracker.app.LanternYearController
import io.kdmtracker.app.LanternYearViewModel
import io.kdmtracker.app.Screen
import io.kdmtracker.app.SettlementRepository
import io.kdmtracker.core.domain.Core16Milestones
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
import kotlin.test.assertTrue

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ShowdownDeathsAndAutoTabUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    private fun createViewModel(): Pair<SettlementRepository, LanternYearViewModel> {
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
        val viewModel =
            LanternYearViewModel(
                buildComponents = { AppComponents(controller = LanternYearController(repository)) },
                dispatcher = Dispatchers.Unconfined,
                scope = scope,
            )
        return repository to viewModel
    }

    @Test
    fun victoriaAppliesPendingDeathsAndSwitchesToSettlementTab() {
        val (repository, viewModel) = createViewModel()
        composeRule.setContent { KdmTrackerApp(viewModel = viewModel) }

        composeRule.onNodeWithText("New settlement").performTextInput("Kingsport")
        composeRule.onNodeWithText("Create").performClick()

        // Increment MUERTES to 1 without tapping Registrar separately, then tap Victoria.
        composeRule
            .onAllNodesWithText("+")
            .onLast()
            .performScrollTo()
            .performClick()
        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()

        // Automatically switched to Settlement tab, Paso 1, with 1 death & population 3.
        composeRule.onNodeWithText("Paso 1.", substring = true).performScrollTo().assertIsDisplayed()
        assertEquals(Screen.Settlement, viewModel.state.value?.screen)
        assertEquals(1, repository.record.state.deaths)
        assertEquals(3, repository.settlement.population)
        assertTrue(
            viewModel.state.value
                ?.milestoneViews
                ?.single { it.id == Core16Milestones.PRINCIPLE_DEATH }
                ?.let { it.reached && !it.resolved } == true,
        )
    }

    @Test
    fun selectingNamedSurvivorAndTappingVictoriaKillsThatExactSurvivor() {
        val (repository, viewModel) = createViewModel()
        composeRule.setContent { KdmTrackerApp(viewModel = viewModel) }

        composeRule.onNodeWithText("New settlement").performTextInput("Kingsport")
        composeRule.onNodeWithText("Create").performClick()

        val secondId =
            repository.record.state.survivors[1]
                .id
        composeRule.onNodeWithText("Sin nombre #2").performScrollTo().performClick()
        composeRule.onNodeWithText("Victoria").performScrollTo().performClick()

        composeRule.onNodeWithText("Paso 1.", substring = true).performScrollTo().assertIsDisplayed()
        assertEquals(1, repository.record.state.deaths)
        assertEquals(3, repository.settlement.population)
        val statuses =
            repository.record.state.survivors
                .associate { it.id to it.status }
        assertEquals(io.kdmtracker.core.domain.SurvivorStatus.DEAD, statuses.getValue(secondId))
        assertEquals(
            io.kdmtracker.core.domain.SurvivorStatus.ALIVE,
            statuses.getValue(
                repository.record.state.survivors[0]
                    .id,
            ),
        )
    }
}
