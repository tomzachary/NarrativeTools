package com.wildeagle.narrativetools.feature.battle.screens

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wildeagle.narrativetools.feature.battle.domain.services.BattleUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BattleDetailViewModel @Inject constructor(
    private val useCases: BattleUseCases,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val battleId: String = checkNotNull(savedStateHandle["battleId"])

    private val _uiState = MutableStateFlow(BattleDetailUiState())
    val uiState: StateFlow<BattleDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            useCases.getBattleById(battleId).collect { battle ->
                _uiState.update { it.copy(battle = battle, isLoading = false) }
            }
        }
    }
}
