package com.example.magaassistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magaassistant.core.model.Event
import com.example.magaassistant.core.repository.EventRepository
import com.example.magaassistant.core.repository.IngestRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DashboardViewModel(
    ingestRepository: IngestRepository,
    eventRepository: EventRepository
) : ViewModel() {

    val summary: StateFlow<DashboardSummary> = combine(
        ingestRepository.observeIngestCount(),
        eventRepository.observeEventCount()
    ) { ingestCount, eventCount ->
        DashboardSummary(
            ingestCount = ingestCount,
            eventCount = eventCount
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardSummary()
    )

    val recentEvents: StateFlow<List<Event>> = eventRepository.observeEvents()
        .map { events -> events.sortedBy { it.startTime ?: Long.MAX_VALUE }.take(5) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}

data class DashboardSummary(
    val ingestCount: Int = 0,
    val eventCount: Int = 0
)
