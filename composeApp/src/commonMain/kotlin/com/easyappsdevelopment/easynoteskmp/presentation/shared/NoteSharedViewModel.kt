package com.easyappsdevelopment.easynoteskmp.presentation.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.NoteUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.UpdateNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.PreferencesUseCases
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.NoteDetailScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.NoteDetailScreenState
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailMenuAction
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenState
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.HighlightTopBarItems
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteListMenuAction
import com.easyappsdevelopment.easynoteskmp.presentation.utils.EMPTY_DATE_TIME
import com.easyappsdevelopment.easynoteskmp.presentation.utils.PROCESS_BEFORE_APP_STARTS
import com.easyappsdevelopment.easynoteskmp.presentation.utils.getCurrentTimeDate
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.snackbar_exception_text
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.getString

class NoteSharedViewModel(
    private val notesUseCase: NoteUseCases,
    private val preferencesUseCase: PreferencesUseCases
) : ViewModel()
{
    // **************** Common attributes ******************* //
    private var currentTitleEdited: String = ""
    private var currentBodyEdited : String = ""
    private var lastNotesDeleted : List<Note> = emptyList()


    // **************** Splash screen ******************* //
    private val _isInitialized = MutableStateFlow(false)
    val isInitialized: StateFlow<Boolean> = _isInitialized
    private var processDoneBeforeStartingApp = 0


    // **************** Preferences ******************* //
    private val _preferencesState = MutableStateFlow(PreferencesState())
    val preferencesState: StateFlow<PreferencesState> = _preferencesState


    // **************** NoteListScreen ******************* //

    private val _noteListScreenState = MutableStateFlow(NoteListScreenState())
    val noteListScreenState: StateFlow<NoteListScreenState> = _noteListScreenState

    fun onNoteListScreenEvent(event: NoteListScreenEvents) {
        when (event) {
            is NoteListScreenEvents.OnNoteClick -> { onNoteClick(event.note) }
            is NoteListScreenEvents.OnNoteLongClick -> { onNoteLongClick(event.note) }
            is NoteListScreenEvents.OnNewNoteClick -> { onNewNoteClick() }
            is NoteListScreenEvents.OnDeleteNoteBySwipe -> { onDeleteNoteBySwipe(event.note) }
            is NoteListScreenEvents.OnSaveLastDetailedNote -> { onSaveLastDetailedNote() }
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
            is NoteListScreenEvents.OnUnDoClick -> { restoreLastDeletedNotes(event.restoreDeletedNotes) }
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

    private fun onDeleteNoteBySwipe(note: Note) {
        _noteListScreenState.update { it.copy(isLoading = true) }
        lastNotesDeleted = listOf(note)
        viewModelScope.launch {
            val succeed = notesUseCase.deleteNotes(listOf(note))
            _noteListScreenState.update { it.copy(
                isLoading = false,
                recentlyDeletedNote = true)
            }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onSaveLastDetailedNote() {
        if(!_noteListScreenState.value.isLastDetailedNoteSaved
            && _noteDetailScreenState.value.note != null) {
            viewModelScope.launch {
                var succeed = true
                if(hasDetailNoteChange()) {
                    succeed = if(noteDetailScreenState.value.note!!.id == -1L) {
                        notesUseCase.addNotes(listOf(
                            noteDetailScreenState.value.note!!.copy(
                                id = 0L,
                                title = currentTitleEdited,
                                body = currentBodyEdited,
                                modificationDate = getCurrentTimeDate()
                            ))
                        )
                    } else {
                        notesUseCase.updateNotes( listOf(
                            noteDetailScreenState.value.note!!.copy(
                                title = currentTitleEdited,
                                body = currentBodyEdited,
                                modificationDate = getCurrentTimeDate()
                            )
                        ))
                    }
                }
                _noteDetailScreenState.update {
                    it.copy(
                        note = null,
                    )
                }
                _noteListScreenState.update { it.copy(isLastDetailedNoteSaved = true) }
                if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
            }
        }
    }

    private fun onSearchStringChange(newSearchString: String) {
        _noteListScreenState.update { it.copy(
            searchString = newSearchString,
        ) }
    }

    private fun onChangeNotesLayout() {
        val newLayout =
            if (_preferencesState.value.userPreferences.layoutStyle == LayoutStyle.LIST) LayoutStyle.GRID
            else LayoutStyle.LIST
        viewModelScope.launch {
            val succeed = preferencesUseCase.updateLayoutStyle(newLayout)
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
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
        viewModelScope.launch {
            val succeed = preferencesUseCase.updateTheme(newTheme)
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onAppFontSizeChange(newFontSize: FontSize) {
        viewModelScope.launch {
            val succeed = preferencesUseCase.updateFontSize(newFontSize)
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onAppNotesOrderChange(newOrder: SortOrder) {
        viewModelScope.launch {
            val succeed = preferencesUseCase.updateSortOrder(newOrder)
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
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
            val succeed = notesUseCase.updateNotes(listOf(
                _noteListScreenState.value.notesList.first { n -> n.isHighlighted }
                    .copy(noteTheme = newColor, isHighlighted = false)
            ))
            _noteListScreenState.update { it.copy(
                isLoading = false,
                isNotesColorDialogVisible = false,
                notesList = it.notesList.map { n ->
                    if(n.isHighlighted) {
                        n.copy(isHighlighted = false)
                    } else n
                }
            ) }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onHighlightNotePriorityChange(newPriority: Int) {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val succeed = notesUseCase.updateNotes(listOf(
                _noteListScreenState.value.notesList.first { n -> n.isHighlighted }
                    .copy(priority = newPriority, isHighlighted = false)
            ))
            _noteListScreenState.update { it.copy(
                isLoading = false,
                isNotesColorDialogVisible = false,
            ) }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onHighlightNotesPinChange() {
        _noteListScreenState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val succeed = notesUseCase.updateNotes(_noteListScreenState.value.notesList.filter { n -> n.isHighlighted }.map {
                n -> n.copy(isPinned = !n.isPinned, isHighlighted = false)
            })
            _noteListScreenState.update { it.copy(
                isLoading = false,
            ) }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    private fun onHighlightDeleteNotes() {
        _noteListScreenState.update { it.copy(isLoading = true) }
        lastNotesDeleted = _noteListScreenState.value.notesList.filter { n -> n.isHighlighted }
        viewModelScope.launch {
            val succeed = notesUseCase.deleteNotes(lastNotesDeleted)
            _noteListScreenState.update { it.copy(
                isLoading = false,
                recentlyDeletedNote = true)
            }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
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
        clearNoteListState()
        restoreLastDeletedNotes(false)
        _noteListScreenState.update { it.copy(canNavigateForward = false) }
    }

    private fun clearNoteListState() {
        _noteListScreenState.update { it.copy(
            notesList = it.notesList.map { n -> n.copy(isHighlighted = false) },
            searchString = "",
        ) }
    }

    private fun updateSortOrder(newList: List<Note>) {
        val pinnedList = newList.filter { n -> n.isPinned }
        val notPinnedList = newList.filter { n -> !n.isPinned }

        val shortedList = sortNotesBy(pinnedList, _preferencesState.value.userPreferences.notesOrder) +
                sortNotesBy(notPinnedList, _preferencesState.value.userPreferences.notesOrder)

        _noteListScreenState.update { it.copy(
            notesList = shortedList
        ) }
    }

    private fun sortNotesBy(list: List<Note>, order: SortOrder) : List<Note> {
        return when (order) {
            SortOrder.DATE_NEWEST_FIRST -> list.sortedByDescending { it.creationDate }
            SortOrder.DATE_OLDEST_FIRST -> list.sortedBy { it.creationDate }
            SortOrder.PRIORITY_HIGH_FIRST -> list.sortedByDescending { it.priority }
            SortOrder.PRIORITY_LOW_FIRST -> list.sortedBy { it.priority }
        }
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
            var succeed = true
            if(hasDetailNoteChange()) {
                succeed = if(noteDetailScreenState.value.note!!.id == -1L) {
                    notesUseCase.addNotes(listOf(
                        noteDetailScreenState.value.note!!.copy(
                            id = 0L,
                            title = currentTitleEdited,
                            body = currentBodyEdited,
                            modificationDate = getCurrentTimeDate()
                        ))
                    )
                } else {
                    notesUseCase.updateNotes( listOf(
                        noteDetailScreenState.value.note!!.copy(
                            title = currentTitleEdited,
                            body = currentBodyEdited,
                            modificationDate = getCurrentTimeDate()
                        )
                    ))
                }
            }
            _noteDetailScreenState.update {
                it.copy(
                    note = null,
                    canNavigateBackward = true
                )
            }
            _noteListScreenState.update { it.copy(isLastDetailedNoteSaved = true) }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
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
        lastNotesDeleted = listOf(_noteDetailScreenState.value.note!!)
        viewModelScope.launch {
            _noteDetailScreenState.update { it.copy(
                isMenuVisible = false,
                isLoading = true
            ) }
            val succeed = notesUseCase.deleteNotes(listOf(_noteDetailScreenState.value.note!!))
            _noteDetailScreenState.update {
                it.copy(
                    note = null,
                    canNavigateBackward = true
                )
            }
            if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
            else _noteListScreenState.update { it.copy(
                recentlyDeletedNote = true,
                isLastDetailedNoteSaved = true
            ) }
        }
    }

    private fun hasDetailNoteChange() : Boolean {
        return currentTitleEdited != _noteDetailScreenState.value.note?.title ||
                currentBodyEdited != _noteDetailScreenState.value.note?.body
    }


    // **************** Common functions ******************* //

    private fun loadNotes() {
        _noteListScreenState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            notesUseCase.getNotes()?.collect { noteList ->
                updateSortOrder(noteList)
                incrementProcessDoneBeforeStartingApp()
            } ?: showErrorMessage(getString(Res.string.snackbar_exception_text))
        }
    }

    fun loadNoteById(noteId: Long) {
        _noteDetailScreenState.update { it.copy(isLoading = true) }
        _noteListScreenState.update { it.copy(isLastDetailedNoteSaved = false) }

        print("Note id: $noteId")

        if(noteId == -1L) {
            loadEmptyNote()
            return
        }

        viewModelScope.launch {
            val note = notesUseCase.getNoteById(noteId)
            _noteDetailScreenState.update {
                it.copy(
                    note = note,
                    isLoading = false,
                )
            }
            currentTitleEdited = note?.title ?: ""
            currentBodyEdited = note?.body ?: ""

            if(note == null) {
                showErrorMessage(getString(Res.string.snackbar_exception_text))
                _noteDetailScreenState.update {
                    it.copy(
                        canNavigateBackward = true,
                    )
                }
            }
        }
    }

    private fun loadEmptyNote() {
        _noteDetailScreenState.update {
            it.copy(
                note = getEmptyNote(),
                isLoading = false,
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
            creationDate = getCurrentTimeDate(),
            modificationDate = getCurrentTimeDate(),
            isPinned = false,
            isPrivate = false,
            isHighlighted = false,
            priority = 0,
            noteTheme = 0
        )
    }

    private fun restoreLastDeletedNotes(restoreDeletedNotes : Boolean) {
        if(restoreDeletedNotes) {
            _noteListScreenState.update { it.copy(isLoading = true) }
            viewModelScope.launch {
                val succeed = notesUseCase.addNotes(lastNotesDeleted)
                _noteListScreenState.update { it.copy(
                    isLoading = false,
                    recentlyDeletedNote = false
                ) }
                lastNotesDeleted = emptyList()
                if(!succeed) showErrorMessage(getString(Res.string.snackbar_exception_text))
            }
        } else {
            lastNotesDeleted = emptyList()
            _noteListScreenState.update { it.copy(
                recentlyDeletedNote = false
            ) }
        }
    }

    private fun loadPreferences() {
        viewModelScope.launch {
            preferencesUseCase.getPreferences().collect { preferences ->
                _preferencesState.update {
                    it.copy(userPreferences = preferences)
                }
                incrementProcessDoneBeforeStartingApp()
                updateSortOrder(_noteListScreenState.value.notesList)
            }
        }
    }

    private fun showErrorMessage(message: String) {
        viewModelScope.launch {
            _noteListScreenState.update { it.copy(
                snackBarErrorText = message
            ) }
            delay(200)
            _noteListScreenState.update { it.copy(
                snackBarErrorText = ""
            ) }
        }
    }

    private fun incrementProcessDoneBeforeStartingApp() {
        if(processDoneBeforeStartingApp == PROCESS_BEFORE_APP_STARTS) return

        processDoneBeforeStartingApp++
        if(processDoneBeforeStartingApp == PROCESS_BEFORE_APP_STARTS) {
            _isInitialized.value = true
        }
    }

    init {
        loadNotes()
        loadPreferences()
    }

}