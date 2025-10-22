package com.example.magaassistant.core.analyzer

import com.example.magaassistant.core.model.EventCandidate
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

class RuleParser(
    private val zoneId: ZoneId = ZoneId.systemDefault()
) {

    private val isoDateRegex = Regex("""(\d{4})[-/.](\d{1,2})[-/.](\d{1,2})""")
    private val shortDateRegex = Regex("""(\d{1,2})[-/.](\d{1,2})(?:[-/.](\d{2,4}))?""")
    private val timeRegex = Regex("""(\d{1,2})(?::(\d{2}))?\s*(am|pm)?""", RegexOption.IGNORE_CASE)
    private val locationRegex = Regex("""\bat\s+([\w\s,.-]{3,60})""", RegexOption.IGNORE_CASE)

    fun parse(text: String): EventCandidate? {
        val cleanedText = text.trim()
        if (cleanedText.isEmpty()) return null

        val title = cleanedText.lineSequence().first().take(MAX_TITLE_LENGTH)
        val description = cleanedText

        val dateTime = extractDateTime(cleanedText.lowercase(Locale.getDefault()))
        val location = extractLocation(cleanedText)

        if (dateTime == null) {
            // We still return an event candidate without time to allow manual follow-up.
            return EventCandidate(
                title = title.ifBlank { DEFAULT_TITLE },
                description = description,
                startTime = null,
                endTime = null,
                location = location
            )
        }

        return EventCandidate(
            title = title.ifBlank { DEFAULT_TITLE },
            description = description,
            startTime = dateTime.start.atZone(zoneId).toInstant().toEpochMilli(),
            endTime = dateTime.end.atZone(zoneId).toInstant().toEpochMilli(),
            location = location
        )
    }

    private fun extractDateTime(text: String): DateTimeRange? {
        parseIsoDate(text)?.let { return it }
        parseShortDate(text)?.let { return it }
        parseRelativeDate(text)?.let { return it }
        return null
    }

    private fun parseIsoDate(text: String): DateTimeRange? {
        val match = isoDateRegex.find(text) ?: return null
        val (yearStr, monthStr, dayStr) = match.destructured
        val date = runCatching {
            LocalDate.of(yearStr.toInt(), monthStr.toInt(), dayStr.toInt())
        }.getOrNull() ?: return null
        val time = extractTime(text.substring(match.range.last + 1))
        return DateTimeRange(
            start = LocalDateTime.of(date, time),
            end = LocalDateTime.of(date, time.plusHours(1))
        )
    }

    private fun parseShortDate(text: String): DateTimeRange? {
        val match = shortDateRegex.find(text) ?: return null
        val (first, second, third) = match.destructured
        val (month, day, year) = when {
            third.isNotEmpty() && third.length == 4 -> Triple(first.toInt(), second.toInt(), third.toInt())
            third.isNotEmpty() && third.length == 2 -> Triple(first.toInt(), second.toInt(), 2000 + third.toInt())
            else -> Triple(first.toInt(), second.toInt(), LocalDate.now(zoneId).year)
        }
        val date = runCatching { LocalDate.of(year, month, day) }.getOrNull() ?: return null
        val time = extractTime(text.substring(match.range.last + 1))
        return DateTimeRange(
            start = LocalDateTime.of(date, time),
            end = LocalDateTime.of(date, time.plusHours(1))
        )
    }

    private fun parseRelativeDate(text: String): DateTimeRange? {
        val today = LocalDate.now(zoneId)
        val baseDate = when {
            RELATIVE_TODAY.any { text.contains(it) } -> today
            RELATIVE_TOMORROW.any { text.contains(it) } -> today.plusDays(1)
            RELATIVE_NEXT_WEEK.any { text.contains(it) } -> today.plusWeeks(1)
            else -> null
        } ?: return null
        val time = extractTime(text)
        return DateTimeRange(
            start = LocalDateTime.of(baseDate, time),
            end = LocalDateTime.of(baseDate, time.plusHours(1))
        )
    }

    private fun extractTime(fragment: String): LocalTime {
        val match = timeRegex.find(fragment) ?: return DEFAULT_TIME
        val hour = match.groups[1]?.value?.toIntOrNull() ?: return DEFAULT_TIME
        val minute = match.groups[2]?.value?.toIntOrNull() ?: 0
        val meridiem = match.groups[3]?.value?.lowercase(Locale.getDefault())

        val normalizedHour = when {
            meridiem == null -> hour
            meridiem == "pm" && hour < 12 -> hour + 12
            meridiem == "am" && hour == 12 -> 0
            else -> hour
        }

        return LocalTime.of(
            normalizedHour.coerceIn(0, 23),
            minute.coerceIn(0, 59)
        )
    }

    private fun extractLocation(text: String): String? {
        val match = locationRegex.find(text) ?: return null
        return match.groupValues.getOrNull(1)?.trim()?.take(MAX_LOCATION_LENGTH)
    }

    fun formatEventTime(startMillis: Long?, endMillis: Long?): String? {
        if (startMillis == null) return null
        val start = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(startMillis), zoneId)
        val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a", Locale.getDefault())
        val startFormatted = start.format(formatter)
        val endFormatted = endMillis?.let {
            val end = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(it), zoneId)
            end.format(DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault()))
        }
        return if (endFormatted != null) "$startFormatted - $endFormatted" else startFormatted
    }

    private data class DateTimeRange(
        val start: LocalDateTime,
        val end: LocalDateTime
    )

    companion object {
        private const val MAX_TITLE_LENGTH = 120
        private const val MAX_LOCATION_LENGTH = 80
        private val DEFAULT_TIME: LocalTime = LocalTime.of(9, 0)
        private const val DEFAULT_TITLE = "Captured note"

        private val RELATIVE_TODAY = listOf("today", "tonight")
        private val RELATIVE_TOMORROW = listOf("tomorrow", "tmr", "tmrw")
        private val RELATIVE_NEXT_WEEK = listOf("next week", "next monday", "next tuesday", "next wednesday", "next thursday", "next friday", "next saturday", "next sunday")
    }
}
