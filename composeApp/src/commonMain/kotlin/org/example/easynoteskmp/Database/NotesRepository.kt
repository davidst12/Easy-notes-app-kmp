package org.example.easynoteskmp.Database

import kotlinx.coroutines.flow.Flow
import org.example.easynoteskmp.Objects.Note
import org.example.easynoteskmp.Objects.NoteForDisplay
import org.example.easynoteskmp.Objects.toNoteForDatabase

class NotesRepository(val notesDao: NoteDao) {

    suspend fun addNote(note: NoteForDisplay){
        notesDao.addNewNote(note.toNoteForDatabase())
    }

    suspend fun addNotes(noteList: List<Note>){
        notesDao.addNewNotes(*noteList.toTypedArray())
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