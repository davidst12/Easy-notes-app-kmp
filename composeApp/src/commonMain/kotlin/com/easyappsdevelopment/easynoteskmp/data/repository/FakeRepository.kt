package com.easyappsdevelopment.easynoteskmp.data.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.datetime.LocalDate

class FakeRepository : IRepository {

    private val notes = mutableListOf<Note>(
        Note(
            id = 0,
            title = "Titulo 1",
            body = "Body 1",
            creationDate = LocalDate(2020,1,1),
            modificationDate = LocalDate(2020,1,1),
            isPinned = false,
            isPrivate = false,
            isHighlighted = false,
            priority = 0,
            noteTheme = 0
        )
    )
    private val notesFlow = MutableStateFlow<List<Note>>(notes.toList())

    override suspend fun addNote(note: Note) {
        notes.add(note)
        emitNotes()
    }

    override suspend fun addNotes(noteList: List<Note>) {
        notes.addAll(noteList)
        emitNotes()
    }

    override suspend fun getNoteById(noteId: Long): Note? {
        return notes.find { it.id == noteId }
    }

    override suspend fun getList(): Flow<List<Note>> {
        return notesFlow
    }

    override suspend fun updateNote(note: Note) {
        val index = notes.indexOfFirst { it.id == note.id }
        if (index != -1) {
            notes[index] = note
            emitNotes()
        }
    }

    override suspend fun updateNotes(noteList: List<Note>) {
        noteList.forEach { updatedNote ->
            val index = notes.indexOfFirst { it.id == updatedNote.id }
            if (index != -1) {
                notes[index] = updatedNote
            } else {
                notes.add(updatedNote) // opcional, si quieres simular un "upsert"
            }
        }
        emitNotes()
    }

    override suspend fun deleteNote(note: Note): Boolean {
        val result = notes.removeAll { it.id == note.id }
        if (result) emitNotes()
        return result
    }

    override suspend fun deleteNotes(noteList: List<Note>): Boolean {
        val initialSize = notes.size
        notes.removeAll { note -> noteList.any { it.id == note.id } }
        val changed = initialSize != notes.size
        if (changed) emitNotes()
        return changed
    }

    private fun emitNotes() {
        println("Collecting: ${notes.toList()}")
        notesFlow.value = notes.toList()
    }
}