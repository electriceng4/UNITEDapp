package com.example.magaassistant.core.repository

import com.example.magaassistant.core.database.dao.EventDao
import com.example.magaassistant.core.model.Event
import com.example.magaassistant.core.model.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.ZoneId

class EventRepository(
    private val eventDao: EventDao,
    private val zoneId: ZoneId = ZoneId.systemDefault()
) {

    fun observeEvents(): Flow<List<Event>> =
        eventDao.observeAll().map { entities -> entities.map { it.toModel() } }

    fun observeEventCount(): Flow<Int> = eventDao.observeCount()

    fun observeEventsForDate(date: LocalDate): Flow<List<Event>> {
        val startOfDay = date.atStartOfDay(zoneId).toInstant().toEpochMilli()
        val endOfDay = date.plusDays(1).atStartOfDay(zoneId).minusNanos(1).toInstant().toEpochMilli()
        return eventDao.observeEventsBetween(startOfDay, endOfDay)
            .map { entities -> entities.map { it.toModel() } }
    }
}
