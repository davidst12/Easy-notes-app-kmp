package com.easyappsdevelopment.easynoteskmp.data.repository

import kotlinx.coroutines.flow.Flow
import com.easyappsdevelopment.easynoteskmp.data.local.database.NoteDao
import com.easyappsdevelopment.easynoteskmp.domain.model.Note

class NotesRepository(val notesDao: NoteDao){/* : IRepository {

    override suspend fun addNote(note: Note){
            notesDao.addNewNote(note)

    }

    override suspend fun addNotes(noteList: List<Note>){
            notesDao.addNewNotes(*noteList.toTypedArray())

    }

    override suspend fun getNote(noteId : Int): Note? {
        var note: Note? = null
            note =  notesDao.getNoteById(noteId)

        return note
    }

    override suspend fun getList(): Flow<List<Note>> {
        var notes: Flow<List<Note>>? = null
            notes = notesDao.getNotesList()

        return notes
    }

    override suspend fun updateNote(note: Note){
            notesDao.updateNote(note)

    }

    override suspend fun deleteNote(note: Note): Boolean{
        var result = false
            notesDao.deleteNote(note)
            result = true

        return result
    }

    override suspend fun deleteNotes(noteList: List<Note>): Boolean{
        var result = false
            notesDao.deleteNotesById(*noteList.toTypedArray())
            result = true

        return result
    }
*/
}