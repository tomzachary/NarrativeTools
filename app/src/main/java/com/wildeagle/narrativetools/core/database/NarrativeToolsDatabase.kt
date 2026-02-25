package com.wildeagle.narrativetools.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.wildeagle.narrativetools.feature.battle.data.local.BattleDao
import com.wildeagle.narrativetools.feature.battle.data.local.BattleEntity
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeEntity
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitEntity

@Database(
    entities = [CrusadeEntity::class, CrusadeUnitEntity::class, BattleEntity::class],
    version = 3,
    exportSchema = false,
)
abstract class NarrativeToolsDatabase : RoomDatabase() {
    abstract fun crusadeDao(): CrusadeDao
    abstract fun crusadeUnitDao(): CrusadeUnitDao
    abstract fun battleDao(): BattleDao
}
