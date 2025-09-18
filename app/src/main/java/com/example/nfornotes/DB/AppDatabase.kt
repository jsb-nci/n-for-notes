package com.example.nfornotes.DB

import androidx.room.Database
import androidx.room.RoomDatabase


/**
 * AppDatabase
 *
 * version = 1 (initial schema).
 * exportSchema = false for now (simplifies dev). In production, enable & track JSON schema.
 *
 * Future migrations:
 *  - If we add fields (e.g., synced, updatedAt), bump version & add Migration.
 *  - Because we already named columns with Cipher suffix, switching from
 *    plaintext to ciphertext content does NOT require a schema change.
 */
@Database(
    entities = [NoteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun noteDao(): NoteDao
}