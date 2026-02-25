package com.wildeagle.narrativetools.feature.crusade.data.repository

import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitEntity
import com.wildeagle.narrativetools.feature.crusade.data.mapper.toDomain
import com.wildeagle.narrativetools.feature.crusade.domain.model.CrusadeUnit
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeUnitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CrusadeUnitRepositoryImpl @Inject constructor(
    private val dao: CrusadeUnitDao,
) : CrusadeUnitRepository {

    override fun getUnitsForCrusade(crusadeId: String): Flow<List<CrusadeUnit>> =
        dao.getUnitsForCrusade(crusadeId).map { list -> list.map { it.toDomain() } }

    override suspend fun addUnit(crusadeId: String, name: String, battlefieldRole: String) {
        dao.insert(CrusadeUnitEntity(crusadeId = crusadeId, name = name, battlefieldRole = battlefieldRole))
    }
}
