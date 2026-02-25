package com.wildeagle.narrativetools.feature.crusade.domain.services

import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeUnitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CrusadeUnitUseCases @Inject constructor(
    private val repository: CrusadeUnitRepository,
) {
    fun getUnitsForCrusade(crusadeId: String): Flow<List<CrusadeUnit>> =
        repository.getUnitsForCrusade(crusadeId)

    suspend fun addUnit(crusadeId: String, name: String, battlefieldRole: String) =
        repository.addUnit(crusadeId, name, battlefieldRole)
}
