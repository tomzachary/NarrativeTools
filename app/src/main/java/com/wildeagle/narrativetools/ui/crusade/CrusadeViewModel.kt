package com.wildeagle.narrativetools.ui.crusade

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.wildeagle.narrativetools.data.Crusade
import com.wildeagle.narrativetools.data.CrusadeDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CrusadeViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = CrusadeDatabase.getDatabase(application).crusadeDao()

    val crusades: StateFlow<List<Crusade>> = dao.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), emptyList())

    fun addCrusade(name: String, description: String) {
        viewModelScope.launch {
            dao.insert(Crusade(name = name, description = description))
        }
    }
}