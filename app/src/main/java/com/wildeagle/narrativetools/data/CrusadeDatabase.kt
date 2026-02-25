package com.wildeagle.narrativetools.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Crusade::class], version = 1, exportSchema = false)
abstract class CrusadeDatabase : RoomDatabase() {

    abstract fun crusadeDao(): CrusadeDao

    companion object {
        @Volatile
        private var INSTANCE: CrusadeDatabase? = null

        fun getDatabase(context: Context): CrusadeDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    CrusadeDatabase::class.java,
                    "crusade_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}