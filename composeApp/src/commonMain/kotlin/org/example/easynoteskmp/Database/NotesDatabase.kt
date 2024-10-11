package org.example.easynoteskmp.Database

import androidx.room.Database
import androidx.room.RoomDatabase
import org.example.easynoteskmp.Objects.Note

const val DATABASE_NAME = "notes.db"

interface DBfix {
    fun clearAllTables()
}

@Database(entities = [Note::class], version = 1)
abstract class NotesDatabase: RoomDatabase(), DBfix {
    abstract fun notesDao(): NoteDao

    override fun clearAllTables() {}
}