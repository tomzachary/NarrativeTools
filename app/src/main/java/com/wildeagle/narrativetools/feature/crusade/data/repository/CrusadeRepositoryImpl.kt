package com.wildeagle.narrativetools.feature.crusade.data.repository

import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeEntity
import com.wildeagle.narrativetools.feature.crusade.data.mapper.toDomain
import com.wildeagle.narrativetools.feature.crusade.data.mapper.toEntity
import com.wildeagle.narrativetools.feature.crusade.domain.model.Crusade
import com.wildeagle.narrativetools.feature.crusade.domain.repository.CrusadeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CrusadeRepositoryImpl @Inject constructor(
    private val dao: CrusadeDao,
) : CrusadeRepository {

    override fun getCrusades(): Flow<List<Crusade>> =
        dao.getAll().map { list -> list.map { it.toDomain() } }

    override fun getCrusadeById(id: String): Flow<Crusade?> =
        dao.getById(id).map { it?.toDomain() }

    override suspend fun addCrusade(name: String, description: String) {
        dao.insert(CrusadeEntity(name = name, description = description))
    }

    override suspend fun updateCrusade(crusade: Crusade) {
        dao.update(crusade.toEntity().copy(modifiedOn = System.currentTimeMillis()))
    }
}
