package com.wildeagle.narrativetools.feature.battle.domain.services

import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import com.wildeagle.narrativetools.feature.battle.domain.repository.BattleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BattleUseCases @Inject constructor(
    private val repository: BattleRepository,
) {
    fun getBattlesForCrusade(crusadeId: String): Flow<List<Battle>> =
        repository.getBattlesForCrusade(crusadeId)

    fun getBattleById(id: String): Flow<Battle?> =
        repository.getBattleById(id)

    suspend fun addBattle(battle: Battle) = repository.addBattle(battle)
}
