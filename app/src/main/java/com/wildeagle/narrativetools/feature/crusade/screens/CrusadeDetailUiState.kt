package com.wildeagle.narrativetools.feature.crusade.screens

import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade
import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit

data class CrusadeDetailUiState(
    val crusade: Crusade? = null,
    val isLoading: Boolean = true,
    val isEditing: Boolean = false,
    val editName: String = "",
    val editDescription: String = "",
    val units: List<CrusadeUnit> = emptyList(),
    val battles: List<Battle> = emptyList(),
    val showFabMenu: Boolean = false,
    val showAddUnitDialog: Boolean = false,
)
