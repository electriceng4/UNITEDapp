package com.example.magaassistant.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ingest_items")
data class IngestItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val source: String,
    val createdAt: Long = System.currentTimeMillis(),
    val tags: List<String> = emptyList()
)
