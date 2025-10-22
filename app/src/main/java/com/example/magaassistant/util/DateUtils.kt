package com.example.magaassistant.util

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateUtils {

    private val dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.getDefault())
    private val dateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm a", Locale.getDefault())
    private val timeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault())

    fun formatDate(epochMillis: Long, zoneId: ZoneId = ZoneId.systemDefault()): String =
        Instant.ofEpochMilli(epochMillis)
            .atZone(zoneId)
            .toLocalDate()
            .format(dateFormatter)

    fun formatDateTime(epochMillis: Long, zoneId: ZoneId = ZoneId.systemDefault()): String =
        Instant.ofEpochMilli(epochMillis)
            .atZone(zoneId)
            .toLocalDateTime()
            .format(dateTimeFormatter)

    fun formatRange(startMillis: Long?, endMillis: Long?, zoneId: ZoneId = ZoneId.systemDefault()): String? {
        if (startMillis == null) return null
        val start = LocalDateTime.ofInstant(Instant.ofEpochMilli(startMillis), zoneId)
        val end = endMillis?.let { LocalDateTime.ofInstant(Instant.ofEpochMilli(it), zoneId) }
        val startDate = start.format(dateFormatter)
        val startTime = start.format(timeFormatter)
        val endTime = end?.format(timeFormatter)
        return if (endTime != null) "$startDate $startTime - $endTime" else "$startDate $startTime"
    }

    fun LocalDate.toEpochRange(zoneId: ZoneId = ZoneId.systemDefault()): Pair<Long, Long> {
        val start = this.atStartOfDay(zoneId).toInstant().toEpochMilli()
        val end = this.plusDays(1).atStartOfDay(zoneId).minusNanos(1).toInstant().toEpochMilli()
        return start to end
    }
}
