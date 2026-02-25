package com.wildeagle.narrativetools.feature.battle.screens

import com.wildeagle.narrativetools.feature.battle.domain.model.Battle

data class BattleDetailUiState(
    val battle: Battle? = null,
    val isLoading: Boolean = true,
)
