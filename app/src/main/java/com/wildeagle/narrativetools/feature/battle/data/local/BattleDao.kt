package com.wildeagle.narrativetools.feature.battle.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BattleDao {

    @Query("SELECT * FROM battles WHERE crusadeId = :crusadeId ORDER BY datePlayed DESC")
    fun getBattlesForCrusade(crusadeId: String): Flow<List<BattleEntity>>

    @Query("SELECT * FROM battles WHERE id = :id")
    fun getById(id: String): Flow<BattleEntity?>

    @Insert
    suspend fun insert(battle: BattleEntity)
}
