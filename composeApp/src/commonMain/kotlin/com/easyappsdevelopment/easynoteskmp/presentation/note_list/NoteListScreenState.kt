package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import com.easyappsdevelopment.easynoteskmp.domain.model.Note

data class NoteListScreenState(
    val notesList                    : List<Note>  = emptyList(),

    val searchString                 : String      = "",
    val isLoading                    : Boolean     = false,
    val isMenuVisible                : Boolean     = false,
    val isThemeDialogVisible         : Boolean     = false,
    val isFontSizeDialogVisible      : Boolean     = false,
    val isNotesOrderDialogVisible    : Boolean     = false,
    val isNotesColorDialogVisible    : Boolean     = false,
    val isNotesPriorityDialogVisible : Boolean     = false,
    val isNoteDialogVisible          : Boolean     = false,

    val snackBarErrorText             : String      = "",
    val recentlyDeletedNote          : Boolean     = false,

    val noteIdToNavigate             : Long        = -1L,
    val canNavigateForward           : Boolean     = false,

    val isLastDetailedNoteSaved      : Boolean     = true,
)
