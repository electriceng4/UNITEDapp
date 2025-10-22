package com.example.magaassistant.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.magaassistant.core.database.dao.ContactDao
import com.example.magaassistant.core.database.dao.EventDao
import com.example.magaassistant.core.database.dao.IngestDao
import com.example.magaassistant.core.database.entity.ContactEntity
import com.example.magaassistant.core.database.entity.EventEntity
import com.example.magaassistant.core.database.entity.IngestItemEntity

@Database(
    entities = [
        IngestItemEntity::class,
        EventEntity::class,
        ContactEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class UnifiedDatabase : RoomDatabase() {

    abstract fun ingestDao(): IngestDao
    abstract fun eventDao(): EventDao
    abstract fun contactDao(): ContactDao

    companion object {
        @Volatile
        private var INSTANCE: UnifiedDatabase? = null

        fun getInstance(context: Context): UnifiedDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context.applicationContext).also { INSTANCE = it }
            }

        private fun buildDatabase(context: Context): UnifiedDatabase =
            Room.databaseBuilder(
                context,
                UnifiedDatabase::class.java,
                "maga_unified.db"
            ).fallbackToDestructiveMigration()
                .build()
    }
}
