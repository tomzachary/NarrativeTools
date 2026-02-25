package com.wildeagle.narrativetools.feature.battle.screens

import com.wildeagle.narrativetools.feature.battle.domain.model.BattleResult

data class CreateBattleUiState(
    val opponent: String = "",
    val mission: String = "",
    val result: BattleResult = BattleResult.WIN,
    val pointsSize: String = "",
    val notes: String = "",
    val isSaving: Boolean = false,
)
