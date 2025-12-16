package com.svault.phrasevault.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [PhraseEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun phraseDao(): PhraseDao
}
