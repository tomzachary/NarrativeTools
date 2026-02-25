package com.wildeagle.narrativetools.feature.crusade.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "crusade_units",
    foreignKeys = [
        ForeignKey(
            entity = CrusadeEntity::class,
            parentColumns = ["id"],
            childColumns = ["crusadeId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("crusadeId")],
)
data class CrusadeUnitEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val crusadeId: String,
    val name: String,
    val battlefieldRole: String,
)
