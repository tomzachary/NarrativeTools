package com.wildeagle.narrativetools.feature.crusade.domain.repository

import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit
import kotlinx.coroutines.flow.Flow

interface CrusadeUnitRepository {
    fun getUnitsForCrusade(crusadeId: String): Flow<List<CrusadeUnit>>
    suspend fun addUnit(crusadeId: String, name: String, battlefieldRole: String)
}
