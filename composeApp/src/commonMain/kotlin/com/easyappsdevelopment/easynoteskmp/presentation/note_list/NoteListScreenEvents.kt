package com.easyappsdevelopment.easynoteskmp.presentation.note_list

interface NoteListScreenEvents {
    object LoadNotes : NoteListScreenEvents
    data class DeleteNote(val noteId: Long) : NoteListScreenEvents
    data class ChangeSortOrder(val order: SortOrder) : NoteListScreenEvents
}