package com.wildeagle.narrativetools.feature.crusade.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "crusades")
data class CrusadeEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val createdOn: Long = System.currentTimeMillis(),
    val modifiedOn: Long = System.currentTimeMillis(),
)
