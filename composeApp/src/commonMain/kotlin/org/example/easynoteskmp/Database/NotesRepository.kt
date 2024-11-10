package org.example.easynoteskmp.Database

import androidx.sqlite.throwSQLiteException
import kotlinx.coroutines.flow.Flow
import org.example.easynoteskmp.ExceptionHandler.ExceptionHandler
import org.example.easynoteskmp.Objects.Note
import org.example.easynoteskmp.Objects.NoteForDisplay
import org.example.easynoteskmp.Objects.toNoteForDatabase

class NotesRepository(val notesDao: NoteDao) {

    private val exceptionHandler = ExceptionHandler.getInstance()

    suspend fun addNote(note: NoteForDisplay){
        exceptionHandler.wrapExceptionHandler {
            notesDao.addNewNote(note.toNoteForDatabase())
        }
    }

    suspend fun addNotes(noteList: List<Note>){
        exceptionHandler.wrapExceptionHandler {
            notesDao.addNewNotes(*noteList.toTypedArray())
        }
    }

    suspend fun getNote(noteId : Int): Note? {
        var note: Note? = null
        exceptionHandler.wrapExceptionHandler {
            note =  notesDao.getNoteById(noteId)
        }
        return note
    }

    suspend fun getList(): Flow<List<Note>>? {
        var notes: Flow<List<Note>>? = null
        exceptionHandler.wrapExceptionHandler {
            notes = notesDao.getNotesList()
        }
        return notes
    }

    suspend fun updateNote(note: NoteForDisplay){
        exceptionHandler.wrapExceptionHandler {
            notesDao.updateNote(note.toNoteForDatabase())
        }
    }

    suspend fun deleteNote(note: NoteForDisplay): Boolean{
        var result = false
        exceptionHandler.wrapExceptionHandler {
            notesDao.deleteNote(note.toNoteForDatabase())
            result = true
        }
        return result
    }

    suspend fun deleteNotes(noteList: List<Note>): Boolean{
        var result = false
        exceptionHandler.wrapExceptionHandler {
            notesDao.deleteNotesById(*noteList.toTypedArray())
            result = true
        }
        return result
    }

}