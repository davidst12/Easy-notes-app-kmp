package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository

class DeleteNotesUseCase(
    private val repository: IRepository
) {
    suspend operator fun invoke(notes: List<Note>) : Boolean {
        return repository.deleteNotes(notes)
    }
}