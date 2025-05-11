package com.easyappsdevelopment.easynoteskmp.presentation.note_detail

import com.easyappsdevelopment.easynoteskmp.domain.model.Note

data class NoteDetailScreenState(
    val note: Note? = null,
    val isLoading: Boolean = false,
)
