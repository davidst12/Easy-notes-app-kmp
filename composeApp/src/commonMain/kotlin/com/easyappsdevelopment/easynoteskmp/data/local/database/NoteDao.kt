package com.easyappsdevelopment.easynoteskmp.data.local.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * from NoteEntity")
    fun getNotesList(): Flow<List<NoteEntity>>

    @Query("Select * FROM NoteEntity WHERE id = :noteId")
    suspend fun getNoteById(noteId: Long): NoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNewNote(note: NoteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNewNotes(vararg notes: NoteEntity)

    @Update()
    suspend fun updateNote(note: NoteEntity)

    @Update()
    suspend fun updateNotes(vararg notes: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)

    @Delete
    suspend fun deleteNotesById(vararg notes: NoteEntity)

}