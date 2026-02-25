package com.wildeagle.narrativetools.feature.battle.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeEntity
import java.util.UUID

@Entity(
    tableName = "battles",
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
data class BattleEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val crusadeId: String,
    val opponent: String,
    val mission: String,
    val result: String,
    val pointsSize: Int,
    val notes: String,
    val datePlayed: Long,
)
