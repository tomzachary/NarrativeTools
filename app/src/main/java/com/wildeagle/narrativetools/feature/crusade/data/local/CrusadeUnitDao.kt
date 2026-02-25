package com.wildeagle.narrativetools.feature.crusade.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CrusadeUnitDao {

    @Query("SELECT * FROM crusade_units WHERE crusadeId = :crusadeId ORDER BY name ASC")
    fun getUnitsForCrusade(crusadeId: String): Flow<List<CrusadeUnitEntity>>

    @Insert
    suspend fun insert(unit: CrusadeUnitEntity)
}
