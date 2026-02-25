package com.wildeagle.narrativetools.feature.crusade.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material3.Card
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.model.BattleResult
import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrusadeDetailScreen(
    onBack: () -> Unit,
    onCreateBattle: () -> Unit = {},
    onBattleClick: (battleId: String) -> Unit = {},
    viewModel: CrusadeDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    BackHandler(enabled = uiState.isEditing) { viewModel.onCancelEdit() }
    BackHandler(enabled = uiState.showFabMenu) { viewModel.onDismissFabMenu() }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                if (uiState.isEditing) {
                    TopAppBar(
                        title = { Text("Edit Crusade") },
                        navigationIcon = {
                            IconButton(onClick = viewModel::onCancelEdit) {
                                Icon(Icons.Default.Close, contentDescription = "Cancel")
                            }
                        },
                        actions = {
                            TextButton(
                                onClick = viewModel::onSave,
                                enabled = uiState.editName.isNotBlank(),
                            ) {
                                Text("Save")
                            }
                        },
                    )
                } else {
                    TopAppBar(
                        title = { Text(uiState.crusade?.name ?: "") },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                        },
                        actions = {
                            if (!uiState.isLoading) {
                                IconButton(onClick = viewModel::onStartEdit) {
                                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                                }
                            }
                        },
                    )
                }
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
            } else if (uiState.isEditing) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    OutlinedTextField(
                        value = uiState.editName,
                        onValueChange = viewModel::onNameChange,
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = uiState.editDescription,
                        onValueChange = viewModel::onDescriptionChange,
                        label = { Text("Description") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    if (uiState.crusade?.description?.isNotBlank() == true) {
                        Text(
                            text = uiState.crusade!!.description,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    CrusadeDetailSection(title = "Army Type") {
                        Text(
                            text = "No army type set.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    CrusadeDetailSection(title = "Units") {
                        if (uiState.units.isEmpty()) {
                            Text(
                                text = "No units yet. Tap + to add one.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                for (unit in uiState.units) { UnitRow(unit = unit) }
                            }
                        }
                    }

                    CrusadeDetailSection(title = "Battles") {
                        if (uiState.battles.isEmpty()) {
                            Text(
                                text = "No battles yet. Tap + to record one.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                for (battle in uiState.battles) {
                                BattleRow(
                                    battle = battle,
                                    onClick = { onBattleClick(battle.id) },
                                )
                            }
                            }
                        }
                    }

                    // Bottom spacer so content isn't hidden behind the FAB
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }

        // Scrim — dismisses menu on outside tap
        AnimatedVisibility(
            visible = uiState.showFabMenu,
            enter = fadeIn(),
            exit = fadeOut(),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.32f))
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { viewModel.onDismissFabMenu() },
            )
        }

        // Speed-dial FAB
        if (!uiState.isLoading && !uiState.isEditing) {
            SpeedDialFab(
                expanded = uiState.showFabMenu,
                onToggle = viewModel::onToggleFabMenu,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                items = listOf(
                    SpeedDialItem(
                        icon = Icons.Default.Star,
                        label = "Battle",
                        onClick = {
                            viewModel.onDismissFabMenu()
                            onCreateBattle()
                        },
                    ),
                    SpeedDialItem(
                        icon = Icons.Default.Person,
                        label = "Unit",
                        onClick = viewModel::onShowAddUnitDialog,
                    ),
                ),
            )
        }
    }

    if (uiState.showAddUnitDialog) {
        AddUnitDialog(
            onDismiss = viewModel::onDismissAddUnitDialog,
            onConfirm = viewModel::onAddUnit,
        )
    }
}

// ── Speed dial ────────────────────────────────────────────────────────────────

private data class SpeedDialItem(
    val icon: ImageVector,
    val label: String,
    val onClick: () -> Unit,
)

@Composable
private fun SpeedDialFab(
    expanded: Boolean,
    onToggle: () -> Unit,
    items: List<SpeedDialItem>,
    modifier: Modifier = Modifier,
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 45f else 0f,
        label = "fab_rotation",
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it }),
        ) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                items.forEach { item -> SpeedDialMenuItem(item = item) }
            }
        }

        FloatingActionButton(onClick = onToggle) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = if (expanded) "Close menu" else "Add",
                modifier = Modifier.rotate(rotation),
            )
        }
    }
}

@Composable
private fun SpeedDialMenuItem(item: SpeedDialItem) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp,
        ) {
            Text(
                text = item.label,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.labelLarge,
            )
        }
        SmallFloatingActionButton(onClick = item.onClick) {
            Icon(item.icon, contentDescription = item.label)
        }
    }
}

// ── Supporting composables ────────────────────────────────────────────────────

@Composable
private fun UnitRow(unit: CrusadeUnit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = unit.name,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = unit.battlefieldRole,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun BattleRow(battle: Battle, onClick: () -> Unit) {
    val dateFormat = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }
    val resultColor = when (battle.result) {
        BattleResult.WIN -> MaterialTheme.colorScheme.primary
        BattleResult.LOSS -> MaterialTheme.colorScheme.error
        BattleResult.DRAW -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "vs ${battle.opponent}",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    text = dateFormat.format(Date(battle.datePlayed)),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = battle.result.displayName,
                style = MaterialTheme.typography.labelLarge,
                color = resultColor,
            )
        }
    }
}

@Composable
private fun AddUnitDialog(
    onDismiss: () -> Unit,
    onConfirm: (name: String, battlefieldRole: String) -> Unit,
) {
    var name by rememberSaveable { mutableStateOf("") }
    var battlefieldRole by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Unit") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Unit Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = battlefieldRole,
                    onValueChange = { battlefieldRole = it },
                    label = { Text("Battlefield Role") },
                    placeholder = { Text("e.g. HQ, Troops, Elites…") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(name.trim(), battlefieldRole.trim()) },
                enabled = name.isNotBlank(),
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}

@Composable
private fun CrusadeDetailSection(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(4.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(8.dp))
        content()
    }
}
