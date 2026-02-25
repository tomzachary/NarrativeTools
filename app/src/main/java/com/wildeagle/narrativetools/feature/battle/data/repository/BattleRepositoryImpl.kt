package com.wildeagle.narrativetools.feature.battle.data.repository

import com.wildeagle.narrativetools.feature.battle.data.local.BattleDao
import com.wildeagle.narrativetools.feature.battle.data.mapper.toDomain
import com.wildeagle.narrativetools.feature.battle.data.mapper.toEntity
import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.repository.BattleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BattleRepositoryImpl @Inject constructor(
    private val dao: BattleDao,
) : BattleRepository {

    override fun getBattlesForCrusade(crusadeId: String): Flow<List<Battle>> =
        dao.getBattlesForCrusade(crusadeId).map { list -> list.map { it.toDomain() } }

    override fun getBattleById(id: String): Flow<Battle?> =
        dao.getById(id).map { it?.toDomain() }

    override suspend fun addBattle(battle: Battle) {
        dao.insert(battle.toEntity())
    }
}
