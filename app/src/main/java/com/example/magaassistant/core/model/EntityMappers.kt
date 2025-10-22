package com.example.magaassistant.core.model

import com.example.magaassistant.core.database.entity.ContactEntity
import com.example.magaassistant.core.database.entity.EventEntity
import com.example.magaassistant.core.database.entity.IngestItemEntity

fun IngestItemEntity.toModel(): IngestItem =
    IngestItem(
        id = id,
        title = title,
        content = content,
        source = source,
        createdAt = createdAt,
        tags = tags
    )

fun EventEntity.toModel(): Event =
    Event(
        id = id,
        title = title,
        description = description,
        startTime = startTime,
        endTime = endTime,
        location = location,
        ingestItemId = ingestItemId,
        createdAt = createdAt
    )

fun ContactEntity.toModel(): Contact =
    Contact(
        id = id,
        name = name,
        email = email,
        phone = phone,
        notes = notes,
        createdAt = createdAt
    )
