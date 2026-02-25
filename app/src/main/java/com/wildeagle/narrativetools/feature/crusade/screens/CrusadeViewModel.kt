package com.wildeagle.narrativetools.feature.crusade.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wildeagle.narrativetools.feature.crusade.domain.services.CrusadeUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CrusadeViewModel @Inject constructor(
    private val useCases: CrusadeUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CrusadeListUiState())
    val uiState: StateFlow<CrusadeListUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            useCases.getCrusades().collect { crusades ->
                _uiState.update { it.copy(crusades = crusades, isLoading = false) }
            }
        }
    }

    fun onShowAddDialog() {
        _uiState.update { it.copy(showAddDialog = true) }
    }

    fun onDismissAddDialog() {
        _uiState.update { it.copy(showAddDialog = false) }
    }

    fun onAddCrusade(name: String, description: String) {
        viewModelScope.launch {
            useCases.addCrusade(name, description)
            _uiState.update { it.copy(showAddDialog = false) }
        }
    }
}
