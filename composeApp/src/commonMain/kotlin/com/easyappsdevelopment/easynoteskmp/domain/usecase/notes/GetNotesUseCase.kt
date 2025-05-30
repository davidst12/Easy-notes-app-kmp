package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(
    private val repository: IRepository
) {
    operator fun invoke(): Flow<List<Note>>? {
        return repository.getList()
    }
}