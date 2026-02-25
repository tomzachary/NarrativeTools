package com.wildeagle.narrativetools.feature.crusade.screens

import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade

data class CrusadeListUiState(
    val crusades: List<Crusade> = emptyList(),
    val isLoading: Boolean = true,
    val showAddDialog: Boolean = false,
)
