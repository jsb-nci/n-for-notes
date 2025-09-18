package com.example.nfornotes.DB

data class Note(
    val id: String,
    val title: String,
    val content: String,
    val timestamp: Long
)
