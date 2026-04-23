package com.easyappsdevelopment.easynoteskmp.data.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeRepository : IRepository {

    private val notes = mutableListOf<Note>()
    private val notesFlow = MutableStateFlow<List<Note>>(notes.toList())

    override suspend fun addNotes(noteList: List<Note>): Boolean {
        notes.addAll(noteList)
        emitNotes()
        return true
    }

    override suspend fun getNoteById(noteId: Long): Note? {
        return notes.find { it.id == noteId }
    }

    override fun getList(): Flow<List<Note>> {
        return notesFlow
    }

    override suspend fun updateNotes(noteList: List<Note>): Boolean {
        noteList.forEach { updatedNote ->
            val index = notes.indexOfFirst { it.id == updatedNote.id }
            if (index != -1) {
                notes[index] = updatedNote
            } else {
                notes.add(updatedNote)
            }
        }
        emitNotes()
        return true
    }

    override suspend fun deleteNotes(noteList: List<Note>): Boolean {
        val initialSize = notes.size
        notes.removeAll { note -> noteList.any { it.id == note.id } }
        val changed = initialSize != notes.size
        if (changed) emitNotes()
        return changed
    }

    private fun emitNotes() {
        notesFlow.value = notes.toList()
    }
}