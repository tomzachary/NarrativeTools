package com.wildeagle.narrativetools.feature.battle.domain.repository

import com.wildeagle.narrativetools.feature.battle.domain.model.Battle
import kotlinx.coroutines.flow.Flow

interface BattleRepository {
    fun getBattlesForCrusade(crusadeId: String): Flow<List<Battle>>
    fun getBattleById(id: String): Flow<Battle?>
    suspend fun addBattle(battle: Battle)
}
