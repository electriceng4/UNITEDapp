package com.example.magaassistant.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.magaassistant.core.database.entity.IngestItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IngestDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: IngestItemEntity): Long

    @Query("SELECT * FROM ingest_items ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<IngestItemEntity>>

    @Query("SELECT COUNT(*) FROM ingest_items")
    fun observeCount(): Flow<Int>

    @Query(
        """
        SELECT * FROM ingest_items 
        WHERE title LIKE '%' || :query || '%' 
           OR content LIKE '%' || :query || '%' 
        ORDER BY createdAt DESC
        """
    )
    fun search(query: String): Flow<List<IngestItemEntity>>
}
