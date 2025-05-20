package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.Note

data class NoteListScreenState(
    val notesList                    : List<Note>  = emptyList(),

    val searchString                 : String      = "",
    val notesLayout                  : LayoutStyle = LayoutStyle.LIST,
    val notesOrder                   : SortOrder   = SortOrder.BY_DATE_DESC,

    val isLoading                    : Boolean     = false,
    val isMenuVisible                : Boolean     = false,
    val isThemeDialogVisible         : Boolean     = false,
    val isFontSizeDialogVisible      : Boolean     = false,
    val isNotesOrderDialogVisible    : Boolean     = false,
    val isNotesColorDialogVisible    : Boolean     = false,
    val isNotesPriorityDialogVisible : Boolean     = false,
    val isNoteDialogVisible          : Boolean     = false,
    val isSnackBarVisible            : Boolean     = false,

    val noteIdToNavigate             : Long        = -1L,
    val canNavigateForward           : Boolean     = false,
)

enum class SortOrder {
    BY_DATE_ASC,
    BY_DATE_DESC,
    BY_PRIORITY_ASC,
    BY_PRIORITY_DESC
}