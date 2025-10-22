package com.example.magaassistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magaassistant.core.model.IngestResult
import com.example.magaassistant.core.repository.IngestRepository
import com.example.magaassistant.util.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel(
    private val ingestRepository: IngestRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                id = System.currentTimeMillis(),
                author = ChatAuthor.SYSTEM,
                text = "Hi! I'm your offline MAGA assistant. How can I help you organize things?"
            )
        )
    )
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun sendMessage(rawInput: String) {
        if (rawInput.isBlank() || _isProcessing.value) return
        val input = rawInput.trim()
        val now = System.currentTimeMillis()
        val userMessage = ChatMessage(
            id = now,
            author = ChatAuthor.USER,
            text = input
        )
        _messages.update { it + userMessage }

        viewModelScope.launch {
            _isProcessing.value = true
            _error.value = null
            try {
                val result = ingestRepository.ingest(input)
                val assistantMessage = buildAssistantMessage(result)
                _messages.update { it + assistantMessage }
            } catch (t: Throwable) {
                _error.value = t.message ?: "Unable to process message."
                val errorMessage = ChatMessage(
                    id = System.currentTimeMillis(),
                    author = ChatAuthor.ASSISTANT,
                    text = "I couldn't process that message. ${_error.value}"
                )
                _messages.update { it + errorMessage }
            } finally {
                _isProcessing.value = false
            }
        }
    }

    fun dismissError() {
        _error.value = null
    }

    fun clearHistory() {
        _messages.value = listOf(
            ChatMessage(
                id = System.currentTimeMillis(),
                author = ChatAuthor.SYSTEM,
                text = "Conversation cleared. What should we work on next?"
            )
        )
    }

    private fun buildAssistantMessage(result: IngestResult): ChatMessage {
        val event = result.createdEvent
        val builder = StringBuilder(result.analysis.summary)
        if (event != null) {
            builder.appendLine()
            builder.append(
                "• Event saved: ${event.title}" +
                    (DateUtils.formatRange(event.startTime, event.endTime)?.let { " ($it)" } ?: "")
            )
        }
        if (result.analysis.tags.isNotEmpty()) {
            builder.appendLine()
            builder.append("• Tags: ${result.analysis.tags.joinToString()}")
        }
        return ChatMessage(
            id = System.currentTimeMillis(),
            author = ChatAuthor.ASSISTANT,
            text = builder.toString(),
            tags = result.analysis.tags,
            eventSummary = event?.let { DateUtils.formatRange(it.startTime, it.endTime) }
        )
    }
}

data class ChatMessage(
    val id: Long,
    val author: ChatAuthor,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val tags: List<String> = emptyList(),
    val eventSummary: String? = null
)

enum class ChatAuthor {
    USER,
    ASSISTANT,
    SYSTEM
}
