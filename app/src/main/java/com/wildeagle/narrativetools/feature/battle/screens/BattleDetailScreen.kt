package com.wildeagle.narrativetools.feature.battle.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.model.BattleResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BattleDetailScreen(
    onBack: () -> Unit,
    viewModel: BattleDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val title = uiState.battle?.let { "vs ${it.opponent}" } ?: "Battle"
                    Text(title)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        } else if (uiState.battle != null) {
            BattleDetailContent(
                battle = uiState.battle!!,
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}

@Composable
private fun BattleDetailContent(battle: Battle, modifier: Modifier = Modifier) {
    val dateFormat = remember { SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()) }
    val resultColor = when (battle.result) {
        BattleResult.WIN -> MaterialTheme.colorScheme.primary
        BattleResult.LOSS -> MaterialTheme.colorScheme.error
        BattleResult.DRAW -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        BattleDetailField(label = "Result") {
            Text(
                text = battle.result.displayName,
                style = MaterialTheme.typography.bodyLarge,
                color = resultColor,
            )
        }
        BattleDetailField(label = "Opponent") {
            Text(text = battle.opponent, style = MaterialTheme.typography.bodyLarge)
        }
        BattleDetailField(label = "Mission") {
            Text(
                text = battle.mission.ifBlank { "—" },
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        BattleDetailField(label = "Points Size") {
            Text(
                text = if (battle.pointsSize > 0) battle.pointsSize.toString() else "—",
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        BattleDetailField(label = "Date Played") {
            Text(
                text = dateFormat.format(Date(battle.datePlayed)),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        if (battle.notes.isNotBlank()) {
            BattleDetailField(label = "Notes") {
                Text(text = battle.notes, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun BattleDetailField(label: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
        content()
    }
}
