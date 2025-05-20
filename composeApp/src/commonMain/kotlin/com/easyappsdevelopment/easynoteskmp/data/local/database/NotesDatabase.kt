package com.easyappsdevelopment.easynoteskmp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.easyappsdevelopment.easynoteskmp.data.model.NoteEntity
import com.easyappsdevelopment.easynoteskmp.domain.model.Note

const val DATABASE_NAME = "notes.db"

interface DBfix {
    fun clearAllTables()
}

@Database(entities = [NoteEntity::class], version = 1)
abstract class NotesDatabase: RoomDatabase(), DBfix {
    abstract fun notesDao(): NoteDao

    override fun clearAllTables() {}
}