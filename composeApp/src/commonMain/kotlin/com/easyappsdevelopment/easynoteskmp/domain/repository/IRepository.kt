package com.easyappsdevelopment.easynoteskmp.domain.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface IRepository {
    fun getList() : Flow<List<Note>>?

    suspend fun getNoteById(noteId : Long): Note?

    suspend fun addNotes(noteList: List<Note>) : Boolean

    suspend fun updateNotes(noteList: List<Note>) : Boolean

    suspend fun deleteNotes(noteList: List<Note>) : Boolean
}