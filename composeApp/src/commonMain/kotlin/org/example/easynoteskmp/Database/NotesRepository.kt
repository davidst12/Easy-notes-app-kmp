package org.example.easynoteskmp.Database

import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.Flow

class NotesRepository(val notesDao: NoteDao) {

    suspend fun addNote(note: NoteForDisplay){
        notesDao.addNewNote(note.toNoteForDatabase())
    }

    suspend fun getNote(noteId : Int): Note? {
        return notesDao.getNoteById(noteId)
    }

    suspend fun getList(): Flow<List<Note>> {
        return notesDao.getNotesList()
    }

    suspend fun updateNote(note: NoteForDisplay){
        val a = notesDao.updateNote(note.toNoteForDatabase())
    }

    suspend fun deleteNote(note: NoteForDisplay){
        notesDao.deleteNote(note.toNoteForDatabase())
    }

    suspend fun deleteNotes(noteList: List<Note>){
        notesDao.deleteNotesById(*noteList.toTypedArray())
    }

}