package com.wildeagle.narrativetools.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CrusadeDao {

    @Query("SELECT * FROM crusades ORDER BY createdOn DESC")
    fun getAll(): Flow<List<Crusade>>

    @Insert
    suspend fun insert(crusade: Crusade)

    @Update
    suspend fun update(crusade: Crusade)

    @Delete
    suspend fun delete(crusade: Crusade)
}