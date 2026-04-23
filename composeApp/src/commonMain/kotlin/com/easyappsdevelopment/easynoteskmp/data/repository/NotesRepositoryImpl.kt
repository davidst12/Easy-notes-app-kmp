package com.easyappsdevelopment.easynoteskmp.data.repository

import com.easyappsdevelopment.easynoteskmp.data.local.database.NoteDao
import com.easyappsdevelopment.easynoteskmp.data.mapper.toNote
import com.easyappsdevelopment.easynoteskmp.data.mapper.toNoteEntity
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotesRepositoryImpl(private val notesDao: NoteDao) : IRepository {

    override fun getList(): Flow<List<Note>>? {
        return try {
            notesDao.getNotesList().map { it.map { n -> n.toNote() } }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getNoteById(noteId : Long): Note? {
        return try {
            notesDao.getNoteById(noteId)?.toNote()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addNotes(noteList: List<Note>) : Boolean {
        val noteEntityList = noteList.map { it.toNoteEntity() }
        return try {
            notesDao.addNewNotes(*noteEntityList.toTypedArray())
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun updateNotes(noteList: List<Note>) : Boolean {
        val noteEntityList = noteList.map { it.toNoteEntity() }
        return try {
            notesDao.updateNotes(*noteEntityList.toTypedArray())
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun deleteNotes(noteList: List<Note>) : Boolean{
        val noteEntityList = noteList.map { it.toNoteEntity() }
        return try {
            notesDao.deleteNotesById(*noteEntityList.toTypedArray())
            true
        } catch (e: Exception) {
            false
        }
    }
}