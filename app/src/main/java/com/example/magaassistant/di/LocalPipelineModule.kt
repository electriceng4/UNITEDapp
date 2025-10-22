package com.example.magaassistant.di

import android.content.Context
import com.example.magaassistant.core.analyzer.OcrProcessor
import com.example.magaassistant.core.analyzer.RuleParser
import com.example.magaassistant.core.analyzer.SimpleAIAnalyzer
import com.example.magaassistant.core.database.UnifiedDatabase
import com.example.magaassistant.core.database.dao.ContactDao
import com.example.magaassistant.core.database.dao.EventDao
import com.example.magaassistant.core.database.dao.IngestDao
import com.example.magaassistant.core.repository.EventRepository
import com.example.magaassistant.core.repository.IngestRepository
import com.example.magaassistant.core.repository.SearchRepository
import java.util.concurrent.atomic.AtomicBoolean

object LocalPipelineModule {

    private lateinit var appContext: Context
    private val initialized = AtomicBoolean(false)

    fun initialize(context: Context) {
        if (initialized.compareAndSet(false, true)) {
            appContext = context.applicationContext
        }
    }

    private val database: UnifiedDatabase by lazy {
        check(this::appContext.isInitialized) { "LocalPipelineModule must be initialized before usage." }
        UnifiedDatabase.getInstance(appContext)
    }

    val ingestDao: IngestDao by lazy { database.ingestDao() }
    val eventDao: EventDao by lazy { database.eventDao() }
    val contactDao: ContactDao by lazy { database.contactDao() }

    val ruleParser: RuleParser by lazy { RuleParser() }
    val ocrProcessor: OcrProcessor by lazy { OcrProcessor() }
    val analyzer: SimpleAIAnalyzer by lazy { SimpleAIAnalyzer(ruleParser) }

    val ingestRepository: IngestRepository by lazy {
        IngestRepository(
            ingestDao = ingestDao,
            eventDao = eventDao,
            analyzer = analyzer
        )
    }

    val eventRepository: EventRepository by lazy { EventRepository(eventDao) }
    val searchRepository: SearchRepository by lazy { SearchRepository(ingestDao) }
}
