package com.easyappsdevelopment.easynoteskmp.domain.usecase

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.SortOrder

class GetNotes(
    // private val repository: NoteRepository
) {
    suspend operator fun invoke(sortOrder: SortOrder): List<Note> {
        return emptyList() // repository.getNotesSortedByDate(ascending = true)
    }
}