package com.example.nfornotes.DB

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


/**
 * Provides Room database + DAO singletons.
 *
 * For early development we use fallbackToDestructiveMigration().
 * IMPORTANT: Remove that and add proper Migration objects once schema evolves.
 */
@Module
@InstallIn(SingletonComponent::class)
object  DatabaseModule {
    private const val DB_NAME = "notes.db"

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, DB_NAME)
            .fallbackToDestructiveMigration() // Dev-only convenience
            .build()

    @Provides
    fun provideNoteDao(db: AppDatabase): NoteDao = db.noteDao()
}