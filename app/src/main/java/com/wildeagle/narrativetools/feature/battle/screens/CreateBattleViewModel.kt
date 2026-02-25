package com.wildeagle.narrativetools.feature.battle.screens

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.model.BattleResult
import com.wildeagle.narrativetools.feature.battle.domain.services.BattleUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateBattleViewModel @Inject constructor(
    private val useCases: BattleUseCases,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val crusadeId: String = checkNotNull(savedStateHandle["crusadeId"])

    private val _uiState = MutableStateFlow(CreateBattleUiState())
    val uiState: StateFlow<CreateBattleUiState> = _uiState.asStateFlow()

    fun onOpponentChange(value: String) = _uiState.update { it.copy(opponent = value) }
    fun onMissionChange(value: String) = _uiState.update { it.copy(mission = value) }
    fun onResultChange(value: BattleResult) = _uiState.update { it.copy(result = value) }
    fun onPointsSizeChange(value: String) {
        if (value.all { it.isDigit() }) _uiState.update { it.copy(pointsSize = value) }
    }
    fun onNotesChange(value: String) = _uiState.update { it.copy(notes = value) }

    fun onSave(onSuccess: () -> Unit) {
        val state = _uiState.value
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            useCases.addBattle(
                Battle(
                    crusadeId = crusadeId,
                    opponent = state.opponent.trim(),
                    mission = state.mission.trim(),
                    result = state.result,
                    pointsSize = state.pointsSize.toIntOrNull() ?: 0,
                    notes = state.notes.trim(),
                )
            )
            onSuccess()
        }
    }
}
