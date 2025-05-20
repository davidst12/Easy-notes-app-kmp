package com.easyappsdevelopment.easynoteskmp.data.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface IRepository {
    abstract suspend fun addNote(note: Note)

    abstract suspend fun addNotes(noteList: List<Note>)

    abstract suspend fun getNoteById(noteId : Long): Note?

    abstract suspend fun getList(): Flow<List<Note>>

    abstract suspend fun updateNote(note: Note)

    abstract suspend fun updateNotes(noteList: List<Note>)

    abstract suspend fun deleteNote(note: Note): Boolean

    abstract suspend fun deleteNotes(noteList: List<Note>): Boolean
}