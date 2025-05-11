package com.easyappsdevelopment.easynoteskmp.presentation.note_detail

import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.SortOrder

interface NoteDetailScreenEvents {
    object LoadNotes : NoteDetailScreenEvents
    data class DeleteNote(val noteId: Long) : NoteDetailScreenEvents
    data class ChangeSortOrder(val order: SortOrder) : NoteDetailScreenEvents
}