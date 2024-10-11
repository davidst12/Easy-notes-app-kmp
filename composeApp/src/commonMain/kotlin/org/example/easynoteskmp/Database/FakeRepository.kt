package org.example.easynoteskmp.Database

import co.touchlab.kermit.Logger
import kotlinx.datetime.LocalDateTime


class FakeRepository {

    private var noteList: MutableList<Note> = mutableListOf()

    fun addNote(note: Note){
        noteList.add(note)
    }

    fun getNote(noteId : Int): Note?{
        noteList.forEach { note->
            if(note.id == noteId){
                return note
            }
        }
        return null
    }

    fun getList(): List<Note>{
        return noteList
    }

    fun updateNote(note: Note){
        noteList.forEachIndexed() { i, noteItem ->
            if(noteItem.id == note.id){
                noteList[i] = note
            }
        }
    }

    fun deleteNote(note: Note){
        Logger.i {"Removing ${note.title}"}
        noteList.remove(note)
        Logger.i {"Removed"}
    }
}