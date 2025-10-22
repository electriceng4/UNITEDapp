package com.example.magaassistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.magaassistant.di.LocalPipelineModule

class MagaViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val module = LocalPipelineModule
        return when {
            modelClass.isAssignableFrom(ChatViewModel::class.java) ->
                ChatViewModel(module.ingestRepository)
            modelClass.isAssignableFrom(CalendarViewModel::class.java) ->
                CalendarViewModel(module.eventRepository)
            modelClass.isAssignableFrom(DashboardViewModel::class.java) ->
                DashboardViewModel(
                    ingestRepository = module.ingestRepository,
                    eventRepository = module.eventRepository
                )
            modelClass.isAssignableFrom(InboxViewModel::class.java) ->
                InboxViewModel(
                    ingestRepository = module.ingestRepository,
                    searchRepository = module.searchRepository
                )
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        } as T
    }
}
