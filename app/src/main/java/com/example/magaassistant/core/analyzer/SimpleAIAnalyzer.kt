package com.example.magaassistant.core.analyzer

import com.example.magaassistant.core.model.AnalysisResult
import com.example.magaassistant.core.model.EventCandidate
import java.util.Locale

class SimpleAIAnalyzer(
    private val ruleParser: RuleParser
) {

    fun analyze(text: String): AnalysisResult {
        val normalized = text.lowercase(Locale.getDefault())
        val tags = buildTags(normalized)
        val eventCandidate = ruleParser.parse(text)
        val summary = buildSummary(eventCandidate, normalized)
        return AnalysisResult(
            summary = summary,
            tags = tags,
            event = eventCandidate
        )
    }

    private fun buildTags(normalized: String): List<String> {
        val tags = mutableSetOf<String>()
        KEYWORD_TAGS.forEach { (keyword, tag) ->
            if (normalized.contains(keyword)) {
                tags += tag
            }
        }
        if (normalized.length < 32) {
            tags += "short"
        }
        if (normalized.any { it.isDigit() }) {
            tags += "contains_numbers"
        }
        return tags.toList()
    }

    private fun buildSummary(eventCandidate: EventCandidate?, normalized: String): String {
        if (eventCandidate != null) {
            val timeDescription = eventCandidate.startTime?.let { start ->
                ruleParser.formatEventTime(start, eventCandidate.endTime)
            }
            val location = eventCandidate.location
            return buildString {
                append("Scheduled \"${eventCandidate.title}\"")
                if (!timeDescription.isNullOrBlank()) {
                    append(" at ")
                    append(timeDescription)
                }
                if (!location.isNullOrBlank()) {
                    append(" in $location")
                }
                append(".")
            }
        }

        return normalized
            .lineSequence()
            .firstOrNull()
            ?.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
            ?.let { "$it." }
            ?: "Captured new note."
    }

    companion object {
        private val KEYWORD_TAGS = mapOf(
            "meeting" to "meeting",
            "call" to "call",
            "birthday" to "birthday",
            "flight" to "travel",
            "deadline" to "deadline",
            "email" to "communication",
            "note" to "note"
        )
    }
}
