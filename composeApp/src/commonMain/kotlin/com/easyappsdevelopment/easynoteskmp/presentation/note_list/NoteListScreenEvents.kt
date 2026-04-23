package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.HighlightTopBarItems
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteListMenuAction

interface NoteListScreenEvents {
    data class  OnNoteClick           (val note: Note)                          : NoteListScreenEvents
    data class  OnNoteLongClick       (val note: Note)                          : NoteListScreenEvents
    data object OnNewNoteClick                                                  : NoteListScreenEvents
    data class  OnDeleteNoteBySwipe   (val note: Note)                          : NoteListScreenEvents

    data object OnSaveLastDetailedNote                                          : NoteListScreenEvents

    data class  OnSearchStringChange  (val searchString: String)                : NoteListScreenEvents
    data object OnChangeNotesLayout                                             : NoteListScreenEvents

    data object OnMenuClick                                                     : NoteListScreenEvents
    data class  OnMenuItemClick       (val menuItem: NoteListMenuAction)        : NoteListScreenEvents
    data class  OnAppThemeChange      (val newTheme: ThemeMode)                 : NoteListScreenEvents
    data class  OnAppFontSizeChange   (val newFontSize: FontSize)               : NoteListScreenEvents
    data class  OnAppNotesOrderChange (val newOrder: SortOrder)                 : NoteListScreenEvents

    data class OnHighlightItemClick   (val highlightItem: HighlightTopBarItems) : NoteListScreenEvents
    data class OnNoteColorChange      (val newColor: Int)                       : NoteListScreenEvents
    data class OnNotePriorityChange   (val newPriority: Int)                    : NoteListScreenEvents

    data object OnDialogDismiss                                                 : NoteListScreenEvents
    data class  OnUnDoClick           (val restoreDeletedNotes: Boolean)        : NoteListScreenEvents
    data object OnNavigationConsumed                                            : NoteListScreenEvents
}