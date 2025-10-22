package com.example.magaassistant.core.model

data class Event(
    val id: Long,
    val title: String,
    val description: String,
    val startTime: Long?,
    val endTime: Long?,
    val location: String?,
    val ingestItemId: Long?,
    val createdAt: Long
)
