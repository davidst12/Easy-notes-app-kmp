package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

import com.easyappsdevelopment.easynoteskmp.data.repository.FakeRepository

private val repository = FakeRepository()

val noteUseCases = NoteUseCases(
    addNotes = AddNotesUseCase(repository),
    deleteNotes = DeleteNotesUseCase(repository),
    getNotes = GetNotesUseCase(repository),
    getNoteById = GetNoteByIdUseCase(repository),
    updateNotes = UpdateNotesUseCase(repository),
)