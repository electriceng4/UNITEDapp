package com.example.magaassistant.core.model

data class IngestItem(
    val id: Long,
    val title: String,
    val content: String,
    val source: String,
    val createdAt: Long,
    val tags: List<String>
)
