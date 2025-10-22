package com.example.magaassistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magaassistant.core.model.IngestItem
import com.example.magaassistant.core.repository.IngestRepository
import com.example.magaassistant.core.repository.SearchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

class InboxViewModel(
    private val ingestRepository: IngestRepository,
    private val searchRepository: SearchRepository
) : ViewModel() {

    private val query = MutableStateFlow("")
    val searchQuery: StateFlow<String> = query

    val items: StateFlow<List<IngestItem>> = query
        .flatMapLatest { value ->
            if (value.isBlank()) {
                ingestRepository.observeIngestItems()
            } else {
                searchRepository.search(value)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun updateQuery(value: String) {
        query.value = value
    }
}
