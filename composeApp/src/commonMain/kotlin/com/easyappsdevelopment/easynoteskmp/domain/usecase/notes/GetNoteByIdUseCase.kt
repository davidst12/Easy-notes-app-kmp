package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository

class GetNoteByIdUseCase(
    private val repository: IRepository
) {
    suspend operator fun invoke(id: Long): Note? {
        return repository.getNoteById(id)
    }
}