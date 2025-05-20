package com.easyappsdevelopment.easynoteskmp.presentation.note_detail

import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailMenuAction
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.SortOrder

interface NoteDetailScreenEvents {
    data class OnNoteTextsChange(val title: String, val body: String)     : NoteDetailScreenEvents
    data object OnNoteSaveClick                                           : NoteDetailScreenEvents
    data object OnBackClick                                               : NoteDetailScreenEvents
    data object OnMenuClick                                               : NoteDetailScreenEvents

    data class  OnMenuItemClick      (val menuItem: NoteDetailMenuAction) : NoteDetailScreenEvents
    data class  OnNotePriorityChange (val newPriority: Int)               : NoteDetailScreenEvents
    data object OnDialogDismiss                                           : NoteDetailScreenEvents

    data object OnNavigationConsumed                                      : NoteDetailScreenEvents
}