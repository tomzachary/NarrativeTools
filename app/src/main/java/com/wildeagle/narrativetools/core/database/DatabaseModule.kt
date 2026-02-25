package com.wildeagle.narrativetools.core.database

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.wildeagle.narrativetools.feature.battle.data.local.BattleDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeDao
import com.wildeagle.narrativetools.feature.crusade.data.local.CrusadeUnitDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `battles` (
                `id` TEXT NOT NULL,
                `crusadeId` TEXT NOT NULL,
                `opponent` TEXT NOT NULL,
                `mission` TEXT NOT NULL,
                `result` TEXT NOT NULL,
                `pointsSize` INTEGER NOT NULL,
                `notes` TEXT NOT NULL,
                `datePlayed` INTEGER NOT NULL,
                PRIMARY KEY(`id`),
                FOREIGN KEY(`crusadeId`) REFERENCES `crusades`(`id`) ON DELETE CASCADE
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_battles_crusadeId` ON `battles` (`crusadeId`)")
    }
}

private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `crusade_units` (
                `id` TEXT NOT NULL,
                `crusadeId` TEXT NOT NULL,
                `name` TEXT NOT NULL,
                `battlefieldRole` TEXT NOT NULL,
                PRIMARY KEY(`id`),
                FOREIGN KEY(`crusadeId`) REFERENCES `crusades`(`id`) ON DELETE CASCADE
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_crusade_units_crusadeId` ON `crusade_units` (`crusadeId`)")
    }
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NarrativeToolsDatabase =
        Room.databaseBuilder(
            context,
            NarrativeToolsDatabase::class.java,
            "narrative_tools_database",
        )
            .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
            .build()

    @Provides
    fun provideCrusadeDao(db: NarrativeToolsDatabase): CrusadeDao = db.crusadeDao()

    @Provides
    fun provideCrusadeUnitDao(db: NarrativeToolsDatabase): CrusadeUnitDao = db.crusadeUnitDao()

    @Provides
    fun provideBattleDao(db: NarrativeToolsDatabase): BattleDao = db.battleDao()
}
