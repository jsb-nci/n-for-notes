package com.example.nfornotes.DB

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey val id: String,
    val titleCipher: String,
    val contentCipher: String,
    val timestamp: Long
    // Future fields: synced: Boolean, deleted: Boolean, updatedAt: Long, etc.
)