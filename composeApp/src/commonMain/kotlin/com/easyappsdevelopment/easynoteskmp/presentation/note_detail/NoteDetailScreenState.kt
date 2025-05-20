package com.easyappsdevelopment.easynoteskmp.presentation.note_detail

import com.easyappsdevelopment.easynoteskmp.domain.model.Note

data class NoteDetailScreenState(
    val note                        : Note?   = null,
    val isLoading                   : Boolean = false,
    val isSaved                     : Boolean = false,
    val isMenuVisible               : Boolean = false,
    val isNotePriorityDialogVisible : Boolean = false,

    val canNavigateBackward         : Boolean = false,
)
