package com.wildeagle.narrativetools.feature.crusade.domain.repository

import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade
import kotlinx.coroutines.flow.Flow

interface CrusadeRepository {
    fun getCrusades(): Flow<List<Crusade>>
    fun getCrusadeById(id: String): Flow<Crusade?>
    suspend fun addCrusade(name: String, description: String)
    suspend fun updateCrusade(crusade: Crusade)
}
