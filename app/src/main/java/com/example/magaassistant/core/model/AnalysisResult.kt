package com.example.magaassistant.core.model

data class AnalysisResult(
    val summary: String,
    val tags: List<String>,
    val event: EventCandidate?
)

data class EventCandidate(
    val title: String,
    val description: String,
    val startTime: Long?,
    val endTime: Long?,
    val location: String?
)
