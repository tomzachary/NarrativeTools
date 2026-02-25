package com.wildeagle.narrativetools.feature.crusade.domain.services

import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CrusadeUseCases @Inject constructor(
    private val repository: CrusadeRepository,
) {
    fun getCrusades(): Flow<List<Crusade>> = repository.getCrusades()

    fun getCrusadeById(id: String): Flow<Crusade?> = repository.getCrusadeById(id)

    suspend fun addCrusade(name: String, description: String) =
        repository.addCrusade(name, description)

    suspend fun updateCrusade(crusade: Crusade) =
        repository.updateCrusade(crusade)
}
