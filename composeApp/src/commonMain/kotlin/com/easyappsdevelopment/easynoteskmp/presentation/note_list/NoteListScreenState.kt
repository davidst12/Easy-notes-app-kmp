package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import com.easyappsdevelopment.easynoteskmp.domain.model.Note

data class NoteListScreenState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val sortOrder: SortOrder = SortOrder.BY_DATE_DESC
)

enum class SortOrder {
    BY_DATE_ASC,
    BY_DATE_DESC,
    BY_PRIORITY_ASC,
    BY_PRIORITY_DESC
}