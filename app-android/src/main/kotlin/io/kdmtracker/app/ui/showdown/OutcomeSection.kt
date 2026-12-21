package io.kdmtracker.app.ui.showdown

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.kdmtracker.app.ui.components.AnimatedNumericText
import io.kdmtracker.app.ui.components.SheetPanel
import io.kdmtracker.app.ui.components.StoneButton
import io.kdmtracker.app.ui.theme.KdmActionButton
import io.kdmtracker.app.ui.theme.KdmActionVariant
import io.kdmtracker.app.ui.theme.KdmType
import io.kdmtracker.core.domain.ShowdownStatus
import io.kdmtracker.core.domain.Survivor
import io.kdmtracker.core.domain.Ulid

/**
 * How the encounter ends and what it leaves behind: the victory/defeat outcome, the hunt XP for
 * the departing party and the deaths to record (by count or by specific survivor).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun OutcomeSection(
    partyIds: List<Ulid>,
    livingSurvivors: List<Survivor> = emptyList(),
    onGrantHuntXp: (List<Ulid>) -> Unit,
    onRecordDeaths: (Int) -> Unit,
    onRecordNamedDeaths: (Set<Ulid>) -> Unit = {},
    onFinish: (ShowdownStatus, Int, Set<Ulid>) -> Unit,
) {
    var deaths by rememberSaveable { mutableIntStateOf(0) }
    var selectedDeadValues by rememberSaveable { mutableStateOf(emptyList<String>()) }
    val selectedDeadIds = selectedDeadValues.map(::Ulid).toSet()

    val finishWithPendingDeaths = { status: ShowdownStatus ->
        val pendingCount = deaths
        val pendingIds = selectedDeadIds
        deaths = 0
        selectedDeadValues = emptyList()
        onFinish(status, pendingCount, pendingIds)
    }

    SheetPanel(title = "Desenlace", icon = "swords") {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            KdmActionButton(
                text = "Victoria",
                onClick = { finishWithPendingDeaths(ShowdownStatus.VICTORY) },
                modifier = Modifier.weight(1f),
                icon = "check_circle",
                variant = KdmActionVariant.GOLD,
            )
            KdmActionButton(
                text = "Derrota",
                onClick = { finishWithPendingDeaths(ShowdownStatus.DEFEAT) },
                modifier = Modifier.weight(1f),
                icon = "skull",
                variant = KdmActionVariant.DARK,
            )
        }
        KdmActionButton(
            text = "+1 PX de caza al grupo (${partyIds.size})",
            onClick = { onGrantHuntXp(partyIds) },
            modifier = Modifier.fillMaxWidth(),
            enabled = partyIds.isNotEmpty(),
            variant = KdmActionVariant.DARK,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "MUERTES",
                style = KdmType.labelCaps,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            StoneButton(
                label = "−",
                onClick = { deaths = (deaths - 1).coerceAtLeast(0) },
                contentDescription = "Reducir muertes",
                expandTouchTarget = true,
            )
            AnimatedNumericText(
                value = if (selectedDeadIds.isNotEmpty()) selectedDeadIds.size else deaths,
                style = KdmType.statDisplay,
                color = MaterialTheme.colorScheme.error,
                label = "showdownDeaths",
            )
            StoneButton(
                label = "+",
                onClick = { deaths += 1 },
                contentDescription = "Aumentar muertes",
                expandTouchTarget = true,
            )
            KdmActionButton(
                text = "Registrar",
                onClick = {
                    if (selectedDeadIds.isNotEmpty()) {
                        onRecordNamedDeaths(selectedDeadIds)
                        selectedDeadValues = emptyList()
                    } else {
                        onRecordDeaths(deaths)
                        deaths = 0
                    }
                },
                enabled = selectedDeadIds.isNotEmpty() || deaths > 0,
                variant = KdmActionVariant.DARK,
            )
        }
        if (livingSurvivors.isNotEmpty()) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                livingSurvivors.forEachIndexed { index, survivor ->
                    val idValue = survivor.id.value
                    val selected = idValue in selectedDeadValues
                    val label = survivor.name.ifBlank { "Sin nombre #${index + 1}" }
                    FilterChip(
                        selected = selected,
                        onClick = {
                            selectedDeadValues =
                                if (selected) selectedDeadValues - idValue else selectedDeadValues + idValue
                        },
                        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                    )
                }
            }
        }
    }
}
