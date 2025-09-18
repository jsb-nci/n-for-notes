package com.example.nfornotes.DB
import com.example.nfornotes.DB.Note
import com.example.nfornotes.DB.NoteEntity



/**
 * Mapping between domain Note (plaintext) and persistence NoteEntity (ciphertext fields).
 *
 * CURRENT (pre-encryption):
 *  - Pass-through: store plaintext directly inside titleCipher/contentCipher.
 *  - Marked TODO to replace with CryptoManager usage in Step 5.
 *
 * FUTURE:
 *  encrypt(): (String) -> String
 *  decrypt(): (String) -> String
 *  We'll inject CryptoManager into the repository and NOT into these functions
 *  directly (to keep them pure; repository orchestrates).
 */

// Domain -> Entity (plaintext to "cipher")
fun Note.toEntity(): NoteEntity {
    // TODO Step 5: replace with encrypt(title), encrypt(content)
    return NoteEntity(
        id = id,
        titleCipher = title,
        contentCipher = content,
        timestamp = timestamp
    )
}

// Entity -> Domain (cipher to plaintext)
fun NoteEntity.toDomain(): Note {
    // TODO Step 5: replace with decrypt(titleCipher), decrypt(contentCipher)
    return Note(
        id = id,
        title = titleCipher,
        content = contentCipher,
        timestamp = timestamp
    )
}