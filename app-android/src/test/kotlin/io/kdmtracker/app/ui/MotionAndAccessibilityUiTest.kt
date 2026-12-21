package io.kdmtracker.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import io.kdmtracker.app.R
import io.kdmtracker.app.ui.components.AnimatedNumericText
import io.kdmtracker.app.ui.components.SectionHeaderBanner
import io.kdmtracker.app.ui.components.SheetPanel
import io.kdmtracker.app.ui.showdown.AiCardSection
import io.kdmtracker.app.ui.showdown.DrawnCard
import io.kdmtracker.app.ui.showdown.HitLocationRow
import io.kdmtracker.app.ui.showdown.HitLocationsSection
import io.kdmtracker.app.ui.showdown.OutcomeSection
import io.kdmtracker.app.ui.theme.KdmTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class MotionAndAccessibilityUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun sheetPanelHeaderIsHeadingAndOutcomeSteppersHaveAccessibleTargets() {
        composeRule.setContent {
            KdmTheme {
                OutcomeSection(
                    partyIds = emptyList(),
                    livingSurvivors = emptyList(),
                    onFinish = { _, _, _ -> },
                    onGrantHuntXp = {},
                    onRecordDeaths = {},
                )
            }
        }

        composeRule
            .onNodeWithText("DESENLACE")
            .assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))

        val decrement = composeRule.onNodeWithContentDescription("Reducir muertes")
        decrement.assertIsDisplayed()
        decrement.assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
        decrement.assertWidthIsAtLeast(48.dp)
        decrement.assertHeightIsAtLeast(48.dp)

        val increment = composeRule.onNodeWithContentDescription("Aumentar muertes")
        increment.assertIsDisplayed()
        increment.assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
        increment.assertWidthIsAtLeast(48.dp)
        increment.assertHeightIsAtLeast(48.dp)
    }

    @Test
    fun animatedNumericTextUpdatesUnderReducedMotionAndStandardMotion() {
        var count by mutableIntStateOf(0)
        composeRule.setContent {
            KdmTheme(reducedMotion = true) {
                Column {
                    SheetPanel(title = "Contador") {
                        AnimatedNumericText(value = count)
                        Button(onClick = { count += 1 }) {
                            Text("Subir")
                        }
                    }
                }
            }
        }

        composeRule.onNodeWithText("0").assertIsDisplayed()
        composeRule.onNodeWithText("Subir").performClick()
        composeRule.onNodeWithText("1").assertIsDisplayed()
    }

    @Test
    fun animatedNumericTextAnimatesWhenMotionIsEnabled() {
        var count by mutableIntStateOf(2)
        composeRule.setContent {
            KdmTheme(reducedMotion = false) {
                Column {
                    AnimatedNumericText(value = count)
                    Button(onClick = { count += 1 }) {
                        Text("Incrementar")
                    }
                }
            }
        }

        composeRule.onNodeWithText("2").assertIsDisplayed()
        composeRule.onNodeWithText("Incrementar").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("3").assertIsDisplayed()
    }

    @Test
    fun sectionHeaderBannerExposesHeadingSemantics() {
        composeRule.setContent {
            KdmTheme {
                SectionHeaderBanner(
                    imageRes = R.drawable.header_settlement,
                    title = "Asentamiento",
                    subtitle = "Año Linterna 1",
                    icon = "fort",
                )
            }
        }

        composeRule
            .onNodeWithText("Asentamiento")
            .assertIsDisplayed()
            .assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))
        composeRule.onNodeWithText("AÑO LINTERNA 1").assertIsDisplayed()
    }

    @Test
    fun aiCardSectionTransitionsBetweenDrawnCards() {
        var drawn by androidx.compose.runtime.mutableStateOf<DrawnCard?>(null)
        composeRule.setContent {
            KdmTheme {
                AiCardSection(
                    drawn = drawn,
                    onDraw = {
                        drawn =
                            DrawnCard(
                                name = "Zarpazo",
                                rank = "B",
                                text = "Ataque primario.",
                                stats = null,
                            )
                    },
                )
            }
        }

        composeRule.onNodeWithText("Todavía no se ha robado ninguna carta de IA.").assertIsDisplayed()
        composeRule.onNodeWithText("Robar siguiente IA").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Zarpazo").assertIsDisplayed()
    }

    @Test
    fun hitLocationsSectionExpandsAndCollapsesSmoothly() {
        composeRule.setContent {
            KdmTheme {
                HitLocationsSection(
                    locations =
                        listOf(
                            HitLocationRow(
                                name = "Pelaje Blanco",
                                text = "Sin reacción.",
                                reaction = false,
                            ),
                        ),
                    onWound = {},
                )
            }
        }

        composeRule.onNodeWithText("Ver localizaciones (1)").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Pelaje Blanco").assertIsDisplayed()
        composeRule.onNodeWithText("Ocultar localizaciones").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Ver localizaciones (1)").assertIsDisplayed()
    }
}
