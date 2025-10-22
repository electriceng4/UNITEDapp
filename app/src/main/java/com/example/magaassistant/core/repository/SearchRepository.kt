package com.example.magaassistant.core.repository

import com.example.magaassistant.core.database.dao.IngestDao
import com.example.magaassistant.core.model.IngestItem
import com.example.magaassistant.core.model.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SearchRepository(
    private val ingestDao: IngestDao
) {
    fun search(query: String): Flow<List<IngestItem>> =
        ingestDao.search(query).map { entities -> entities.map { it.toModel() } }
}
