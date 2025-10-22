package com.example.magaassistant.core.model

data class Contact(
    val id: Long,
    val name: String,
    val email: String?,
    val phone: String?,
    val notes: String?,
    val createdAt: Long
)
