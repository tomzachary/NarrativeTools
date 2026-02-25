package com.wildeagle.narrativetools.feature.crusade.screens

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wildeagle.narrativetools.feature.battle.domain.services.BattleUseCases
import com.wildeagle.narrativetools.feature.crusade.domain.services.CrusadeUnitUseCases
import com.wildeagle.narrativetools.feature.crusade.domain.services.CrusadeUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CrusadeDetailViewModel @Inject constructor(
    private val useCases: CrusadeUseCases,
    private val unitUseCases: CrusadeUnitUseCases,
    private val battleUseCases: BattleUseCases,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val crusadeId: String = checkNotNull(savedStateHandle["crusadeId"])

    private val _uiState = MutableStateFlow(CrusadeDetailUiState())
    val uiState: StateFlow<CrusadeDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            useCases.getCrusadeById(crusadeId).collect { crusade ->
                _uiState.update { it.copy(crusade = crusade, isLoading = false) }
            }
        }
        viewModelScope.launch {
            unitUseCases.getUnitsForCrusade(crusadeId).collect { units ->
                _uiState.update { it.copy(units = units) }
            }
        }
        viewModelScope.launch {
            battleUseCases.getBattlesForCrusade(crusadeId).collect { battles ->
                _uiState.update { it.copy(battles = battles) }
            }
        }
    }

    fun onStartEdit() {
        val crusade = _uiState.value.crusade ?: return
        _uiState.update {
            it.copy(
                isEditing = true,
                editName = crusade.name,
                editDescription = crusade.description,
            )
        }
    }

    fun onNameChange(value: String) = _uiState.update { it.copy(editName = value) }

    fun onDescriptionChange(value: String) = _uiState.update { it.copy(editDescription = value) }

    fun onCancelEdit() = _uiState.update { it.copy(isEditing = false) }

    fun onSave() {
        val crusade = _uiState.value.crusade ?: return
        viewModelScope.launch {
            useCases.updateCrusade(
                crusade.copy(
                    name = _uiState.value.editName.trim(),
                    description = _uiState.value.editDescription.trim(),
                    modifiedOn = System.currentTimeMillis(),
                )
            )
            _uiState.update { it.copy(isEditing = false) }
        }
    }

    fun onToggleFabMenu() = _uiState.update { it.copy(showFabMenu = !it.showFabMenu) }

    fun onDismissFabMenu() = _uiState.update { it.copy(showFabMenu = false) }

    fun onShowAddUnitDialog() = _uiState.update { it.copy(showFabMenu = false, showAddUnitDialog = true) }

    fun onDismissAddUnitDialog() = _uiState.update { it.copy(showAddUnitDialog = false) }

    fun onAddUnit(name: String, battlefieldRole: String) {
        viewModelScope.launch {
            unitUseCases.addUnit(
                crusadeId = crusadeId,
                name = name,
                battlefieldRole = battlefieldRole,
            )
            _uiState.update { it.copy(showAddUnitDialog = false) }
        }
    }
}
