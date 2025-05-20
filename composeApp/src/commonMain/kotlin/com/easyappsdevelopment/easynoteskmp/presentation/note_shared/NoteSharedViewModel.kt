package com.easyappsdevelopment.easynoteskmp.presentation.note_shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyappsdevelopment.easynoteskmp.data.repository.IRepository
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.NoteDetailScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.NoteDetailScreenState
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailMenuAction
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenState
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.SortOrder
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.HighlightTopBarItems
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteListMenuAction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate

class NoteSharedViewModel(
    private val repository: IRepository,
    // private val preferencesRepository: IPreferencesRepository
) : ViewModel()
{
    // **************** Common attributes ******************* //
    private var currentTitleEdited: String = ""
    private var currentBodyEdited: String = ""


    // **************** NoteListScreen ******************* //

    private val _noteListScreenState = MutableStateFlow(NoteListScreenState())
    val noteListScreenState: StateFlow<NoteListScreenState> = _noteListScreenState

    fun onNoteListScreenEvent(event: NoteListScreenEvents) {
        when (event) {
            is NoteListScreenEvents.OnNoteClick -> { onNoteClick(event.note) }
            is NoteListScreenEvents.OnNoteLongClick -> { onNoteLongClick(event.note) }
            is NoteListScreenEvents.OnNewNoteClick -> { onNewNoteClick() }
            is NoteListScreenEvents.OnSearchStringChange -> { onSearchStringChange(event.searchString) }
            is NoteListScreenEvents.OnChangeNotesLayout -> { onChangeNotesLayout() }
            is NoteListScreenEvents.OnMenuClick -> { onMenuClick() }
            is NoteListScreenEvents.OnMenuItemClick -> { onMenuItemClick(event.menuItem) }
            is NoteListScreenEvents.OnAppThemeChange -> { onAppThemeChange(event.newTheme) }
            is NoteListScreenEvents.OnAppFontSizeChange -> { onAppFontSizeChange(event.newFontSize) }
            is NoteListScreenEvents.OnAppNotesOrderChange -> { onAppNotesOrderChange(event.newOrder) }
            is NoteListScreenEvents.OnHighlightItemClick -> { onHighlightItemClick(event.highlightItem) }
            is NoteListScreenEvents.OnNoteColorChange -> { onHighlightNoteColorChange(event.newColor) }
            is NoteListScreenEvents.OnNotePriorityChange -> { onHighlightNotePriorityChange(event.newPriority) }
            is NoteListScreenEvents.OnDialogDismiss -> { onDismissDialog() }
            is NoteListScreenEvents.OnUnDoClick -> {}
            is NoteListScreenEvents.OnNavigationConsumed -> { onNavigationConsumed() }
        }
    }

    private fun onNoteClick(note: Note) {
        if(note.isHighlighted) {
            _noteListScreenState.update { it.copy(
                notesList = it.notesList.map { n ->
                    if(n.id == note.id) note.copy(isHighlighted = false) else n
                }
            ) }
        } else if (_noteListScreenState.value.notesList.any { it.isHighlighted }) {
            _noteListScreenState.update { it.copy(
                notesList = it.notesList.map { n ->
                    if(n.id == note.id) note.copy(isHighlighted = true) else n
                }
            ) }
        } else {
            _noteListScreenState.update {
                it.copy(
                    noteIdToNavigate = note.id,
                    canNavigateForward = true
                )
            }
        }
    }

    private fun onNoteLongClick(note: Note) {
        _noteListScreenState.update { it.copy(
            notesList = it.notesList.map { n ->
                if(n.id == note.id) note.copy(isHighlighted = !note.isHighlighted) else n
            }
        ) }
    }

    private fun onNewNoteClick() {
        _noteListScreenState.update {
            it.copy(
                noteIdToNavigate = -1L,
                canNavigateForward = true
            )
        }
    }

    private fun onSearchStringChange(newSearchString: String) {
        _noteListScreenState.update { it.copy(searchString = newSearchString) }
    }

    private fun onChangeNotesLayout() {
        _noteListScreenState.update {
            it.copy(
                notesLayout = if (it.notesLayout == LayoutStyle.LIST) {
                    LayoutStyle.GRID
                } else {
                    LayoutStyle.LIST
                }
            )
        }
    }

    private fun onMenuClick() {
        _noteListScreenState.update { it.copy(isMenuVisible = !it.isMenuVisible) }
    }

    private fun onMenuItemClick(menuItem: NoteListMenuAction) {
        when (menuItem) {
            NoteListMenuAction.CHANGE_THEME -> {
                _noteListScreenState.update { it.copy(
                    isThemeDialogVisible = true,
                    isMenuVisible = false
                ) }
            }
            NoteListMenuAction.CHANGE_FONT -> {
                _noteListScreenState.update { it.copy(
                    isFontSizeDialogVisible = true,
                    isMenuVisible = false
                ) }
            }
            NoteListMenuAction.CHANGE_ORDER -> {
                _noteListScreenState.update { it.copy(
                    isNotesOrderDialogVisible = true,
                    isMenuVisible = false
                ) }
            }
            NoteListMenuAction.DISMISS -> {
                _noteListScreenState.update { it.copy(isMenuVisible = false) }
            }
        }
    }

    private fun onAppThemeChange(newTheme: ThemeMode) {
        // preferences call
    }

    private fun onAppFontSizeChange(newFontSize: FontSize) {

    }

    private fun onAppNotesOrderChange(newOrder: SortOrder) {

    }

    private fun onHighlightItemClick(highlightItem: HighlightTopBarItems) {
        when (highlightItem) {
            HighlightTopBarItems.DELETE_NOTES -> {
                onHighlightDeleteNotes()
            }
            HighlightTopBarItems.CHANGE_NOTE_PIN -> {
                onHighlightNotesPinChange()
            }
            HighlightTopBarItems.CHANGE_NOTE_PRIORITY -> {
                _noteListScreenState.update { it.copy( isNotesPriorityDialogVisible = true) }
            }
            HighlightTopBarItems.CHANGE_NOTE_COLOR -> {
                _noteListScreenState.update { it.copy( isNotesColorDialogVisible = true) }
            }
            HighlightTopBarItems.DISMISS -> {
                _noteListScreenState.update { it.copy(
                    notesList = it.notesList.map { n ->
                        if(n.isHighlighted) n.copy(isHighlighted = false) else n
                    }
                ) }
            }
        }
    }

    private fun onHighlightNoteColorChange(newColor: Int) {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.updateNote(_noteListScreenState.value.notesList.first { n -> n.isHighlighted }
                .copy(noteTheme = newColor, isHighlighted = false))
            _noteListScreenState.update { it.copy(
                isLoading = false,
                isNotesColorDialogVisible = false,
                notesList = it.notesList.map { n ->
                    if(n.isHighlighted) {
                        n.copy(isHighlighted = false)
                    } else n
                }
            ) }
        }
    }

    private fun onHighlightNotePriorityChange(newPriority: Int) {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.updateNote(_noteListScreenState.value.notesList.first { n -> n.isHighlighted }
                .copy(priority = newPriority, isHighlighted = false))
            _noteListScreenState.update { it.copy(
                isLoading = false,
                isNotesColorDialogVisible = false,
            ) }
        }
    }

    private fun onHighlightNotesPinChange() {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.updateNotes(_noteListScreenState.value.notesList.filter { n -> n.isHighlighted }.map {
                n -> n.copy(isPinned = !n.isPinned, isHighlighted = false)
            })
            _noteListScreenState.update { it.copy(
                isLoading = false,
            ) }
        }
    }

    private fun onHighlightDeleteNotes() {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.deleteNotes(_noteListScreenState.value.notesList.filter { n -> n.isHighlighted } )
            _noteListScreenState.update { it.copy(isLoading = false) }
        }
    }

    private fun onDismissDialog() {
        _noteListScreenState.update { it.copy(
            isThemeDialogVisible = false,
            isFontSizeDialogVisible = false,
            isNotesOrderDialogVisible = false,
            isNotesColorDialogVisible = false,
            isNotesPriorityDialogVisible = false
        ) }
    }

    private fun onNavigationConsumed() {
        clearHighlightNotes()
        _noteListScreenState.update { it.copy(canNavigateForward = false) }
    }

    private fun clearHighlightNotes() {
        _noteListScreenState.update { it.copy(
            notesList = it.notesList.map { n -> n.copy(isHighlighted = false) }
        ) }
    }

    private fun updateSortOrder(newList: List<Note>) {
        val pinnedList = newList.filter { n -> n.isPinned }
        val notPinnedList = newList.filter { n -> !n.isPinned }

        val shortedList = sortNotesBy(pinnedList, _noteListScreenState.value.notesOrder) +
                sortNotesBy(notPinnedList, _noteListScreenState.value.notesOrder)

        _noteListScreenState.update { it.copy(
            notesList = shortedList
        ) }
    }

    private fun sortNotesBy(list: List<Note>, order: SortOrder) : List<Note> {
        return list
    }

    // **************** NoteDetailScreen ******************* //

    private val _noteDetailScreenState = MutableStateFlow(NoteDetailScreenState())
    val noteDetailScreenState: StateFlow<NoteDetailScreenState> = _noteDetailScreenState

    fun onNoteDetailScreenEvent(event: NoteDetailScreenEvents) {
        when (event) {
            is NoteDetailScreenEvents.OnNoteTextsChange -> { onNoteTextsChange(event.title, event.body) }
            is NoteDetailScreenEvents.OnNoteSaveClick -> { onSaveNote() }
            is NoteDetailScreenEvents.OnBackClick -> { onBackClick() }
            is NoteDetailScreenEvents.OnMenuClick -> { onDetailScreenMenuClick() }
            is NoteDetailScreenEvents.OnMenuItemClick -> { onDetailScreenMenuItemClick(event.menuItem) }
            is NoteDetailScreenEvents.OnNotePriorityChange -> { onNotePriorityChange(event.newPriority) }
            is NoteDetailScreenEvents.OnDialogDismiss -> { onNoteDetailScreenDialogDismiss() }
            is NoteDetailScreenEvents.OnNavigationConsumed -> { onDetailScreenNavigationConsumed() }
        }
    }

    private fun onNoteTextsChange(newTitle: String, newBody: String) {
        currentTitleEdited = newTitle
        currentBodyEdited = newBody
    }

    private fun onSaveNote() {
        viewModelScope.launch {
            print("New note id: ${noteDetailScreenState.value.note!!.id}")
            if(noteDetailScreenState.value.note!!.id == -1L) {
                repository.addNote(
                    noteDetailScreenState.value.note!!.copy(
                        id = _noteListScreenState.value.notesList.size.toLong()+1L,
                        title = currentTitleEdited,
                        body = currentBodyEdited
                    )
                )
            } else {
                repository.updateNote(
                    noteDetailScreenState.value.note!!.copy(
                        title = currentTitleEdited,
                        body = currentBodyEdited
                    )
                )
            }
            _noteDetailScreenState.update {
                it.copy(
                    isSaved = true,
                    canNavigateBackward = true
                )
            }
        }
    }

    private fun onBackClick() {
        onSaveNote()
    }
    private fun onDetailScreenMenuClick() {
        _noteDetailScreenState.update { it.copy(isMenuVisible = !it.isMenuVisible) }
    }

    private fun onDetailScreenMenuItemClick(menuItem: NoteDetailMenuAction) {
        when (menuItem) {
            NoteDetailMenuAction.DELETE_NOTE -> {
                deleteDetailedNote()
            }
            NoteDetailMenuAction.CHANGE_NOTE_PIN -> {
                _noteDetailScreenState.update { it.copy(
                    note = it.note!!.copy(isPinned = !it.note.isPinned),
                    isMenuVisible = false
                ) }
            }
            NoteDetailMenuAction.CHANGE_NOTE_PRIORITY -> {
                _noteDetailScreenState.update { it.copy(
                    isNotePriorityDialogVisible = true,
                    isMenuVisible = false
                ) }
            }
            NoteDetailMenuAction.DISMISS -> {
                _noteDetailScreenState.update { it.copy(isMenuVisible = false) }
            }
        }
    }

    private fun onNotePriorityChange(newPriority: Int) {
        _noteDetailScreenState.update { it.copy(
            note = it.note!!.copy(priority = newPriority),
            isNotePriorityDialogVisible = false
        ) }
    }

    private fun onNoteDetailScreenDialogDismiss() {
        _noteDetailScreenState.update { it.copy(isNotePriorityDialogVisible = false,) }
    }

    private fun onDetailScreenNavigationConsumed() {
        _noteDetailScreenState.update { it.copy(canNavigateBackward = false) }
        resetDetailScreenState()
    }

    private fun resetDetailScreenState() {
        _noteDetailScreenState.update {
            it.copy(
                note = null,
            )
        }
        currentTitleEdited = ""
        currentBodyEdited = ""
    }

    private fun deleteDetailedNote() {
        viewModelScope.launch {
            _noteDetailScreenState.update { it.copy(
                isMenuVisible = false,
                isLoading = true
            ) }
            repository.deleteNotes(listOf(_noteDetailScreenState.value.note!!))
            _noteDetailScreenState.update {
                it.copy(
                    isSaved = true,
                    canNavigateBackward = true
                )
            }
        }
    }


    // **************** Common functions ******************* //

    private fun loadNotes() {
        _noteListScreenState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            repository.getList().collect { noteList ->
                updateSortOrder(noteList)
            }
        }
    }

    fun loadNoteById(noteId: Long) {
        _noteDetailScreenState.update { it.copy(isLoading = true) }

        print("Note id: $noteId")

        if(noteId == -1L) {
            loadEmptyNote()
            return
        }

        viewModelScope.launch {
            val note = repository.getNoteById(noteId)
            _noteDetailScreenState.update {
                it.copy(
                    note = note,
                    isLoading = false,
                    isSaved = false,
                )
            }
            currentTitleEdited = note?.title ?: ""
            currentBodyEdited = note?.body ?: ""
        }
    }

    private fun loadEmptyNote() {
        _noteDetailScreenState.update {
            it.copy(
                note = getEmptyNote(),
                isLoading = false,
                isSaved = false,
            )
        }
        currentTitleEdited = ""
        currentBodyEdited = ""
    }

    private fun getEmptyNote() : Note {
        return Note(
            id = -1L,
            title = "",
            body = "",
            creationDate = LocalDate(2025, 5, 5),
            modificationDate = LocalDate(2025, 5, 5),
            isPinned = false,
            isPrivate = false,
            isHighlighted = false,
            priority = 0,
            noteTheme = 0
        )
    }

    private fun deleteNotes(notes: List<Note>) : Boolean {
        viewModelScope.launch {
            repository.deleteNotes(notes)
        }
        return true
    }

    init {
        loadNotes()
    }

}