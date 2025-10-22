package com.example.magaassistant.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "events",
    indices = [Index(value = ["startTime"]), Index(value = ["ingestItemId"])]
)
data class EventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val startTime: Long? = null,
    val endTime: Long? = null,
    val location: String? = null,
    val ingestItemId: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)
