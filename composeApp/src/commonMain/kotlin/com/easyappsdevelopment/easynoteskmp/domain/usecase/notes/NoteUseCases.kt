package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

data class NoteUseCases(
    val addNotes: AddNotesUseCase,
    val deleteNotes: DeleteNotesUseCase,
    val getNotes: GetNotesUseCase,
    val getNoteById: GetNoteByIdUseCase,
    val updateNotes: UpdateNotesUseCase,
)
