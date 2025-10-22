package com.example.magaassistant.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.magaassistant.core.database.entity.EventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: EventEntity): Long

    @Query("SELECT * FROM events ORDER BY startTime ASC, createdAt DESC")
    fun observeAll(): Flow<List<EventEntity>>

    @Query("SELECT COUNT(*) FROM events")
    fun observeCount(): Flow<Int>

    @Query(
        """
        SELECT * FROM events
        WHERE startTime BETWEEN :startMillis AND :endMillis
        ORDER BY startTime ASC
        """
    )
    fun observeEventsBetween(startMillis: Long, endMillis: Long): Flow<List<EventEntity>>
}
