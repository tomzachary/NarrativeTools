package com.wildeagle.narrativetools.feature.crusade.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CrusadeDao {

    @Query("SELECT * FROM crusades ORDER BY createdOn DESC")
    fun getAll(): Flow<List<CrusadeEntity>>

    @Query("SELECT * FROM crusades WHERE id = :id")
    fun getById(id: String): Flow<CrusadeEntity?>

    @Insert
    suspend fun insert(crusade: CrusadeEntity)

    @Update
    suspend fun update(crusade: CrusadeEntity)

    @Delete
    suspend fun delete(crusade: CrusadeEntity)
}
