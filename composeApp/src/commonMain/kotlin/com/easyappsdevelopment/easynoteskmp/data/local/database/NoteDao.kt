package com.easyappsdevelopment.easynoteskmp.data.local.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import com.easyappsdevelopment.easynoteskmp.Objects.Note

@Dao
interface NoteDao {

    @Query("SELECT * from Note")
    fun getNotesList(): Flow<List<Note>>

    @Query("Select * FROM Note WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): Note?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNewNote(note: Note)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNewNotes(vararg notes: Note)

    @Update()
    suspend fun updateNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Delete
    suspend fun deleteNotesById(vararg notes: Note)

}