package com.example.magaassistant.core.model

data class IngestResult(
    val item: IngestItem,
    val analysis: AnalysisResult,
    val createdEvent: Event?
)
