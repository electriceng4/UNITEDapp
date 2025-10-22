package com.example.magaassistant.core.repository

import com.example.magaassistant.core.analyzer.SimpleAIAnalyzer
import com.example.magaassistant.core.database.dao.EventDao
import com.example.magaassistant.core.database.dao.IngestDao
import com.example.magaassistant.core.database.entity.EventEntity
import com.example.magaassistant.core.database.entity.IngestItemEntity
import com.example.magaassistant.core.model.Event
import com.example.magaassistant.core.model.IngestItem
import com.example.magaassistant.core.model.IngestResult
import com.example.magaassistant.core.model.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class IngestRepository(
    private val ingestDao: IngestDao,
    private val eventDao: EventDao,
    private val analyzer: SimpleAIAnalyzer
) {

    fun observeIngestItems(): Flow<List<IngestItem>> =
        ingestDao.observeAll().map { entities -> entities.map { it.toModel() } }

    fun observeIngestCount(): Flow<Int> = ingestDao.observeCount()

    fun search(query: String): Flow<List<IngestItem>> =
        ingestDao.search(query).map { entities -> entities.map { it.toModel() } }

    suspend fun ingest(text: String, source: String = "chat"): IngestResult {
        val analysis = analyzer.analyze(text)
        val entity = IngestItemEntity(
            title = generateTitle(text),
            content = text,
            source = source,
            tags = analysis.tags
        )
        val id = ingestDao.insert(entity)
        val savedItem = entity.copy(id = id).toModel()

        val savedEvent = analysis.event?.let { candidate ->
            val eventEntity = EventEntity(
                title = candidate.title,
                description = candidate.description,
                startTime = candidate.startTime,
                endTime = candidate.endTime,
                location = candidate.location,
                ingestItemId = id
            )
            val eventId = eventDao.insert(eventEntity)
            eventEntity.copy(id = eventId).toModel()
        }

        return IngestResult(
            item = savedItem,
            analysis = analysis,
            createdEvent = savedEvent
        )
    }

    private fun generateTitle(text: String): String =
        text.lineSequence()
            .firstOrNull()
            ?.take(MAX_TITLE_LENGTH)
            ?.ifBlank { DEFAULT_TITLE }
            ?: DEFAULT_TITLE

    companion object {
        private const val MAX_TITLE_LENGTH = 120
        private const val DEFAULT_TITLE = "Captured note"
    }
}
