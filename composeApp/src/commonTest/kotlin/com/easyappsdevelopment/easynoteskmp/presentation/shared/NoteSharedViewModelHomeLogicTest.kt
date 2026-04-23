package com.easyappsdevelopment.easynoteskmp.presentation.shared

import app.cash.turbine.test
import com.easyappsdevelopment.easynoteskmp.data.repository.FakePreferencesRepository
import com.easyappsdevelopment.easynoteskmp.data.repository.FakeRepository
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.AddNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.DeleteNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.GetNoteByIdUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.GetNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.NoteUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.UpdateNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.noteUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.GetUserPreferencesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.PreferencesUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateFontSizeUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateLayoutStyleUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateSortOrderUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateThemeUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.preferencesUseCases
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class NoteSharedViewModelHomeLogicTest {
    private lateinit var viewModel: NoteSharedViewModel

    private val testDispatcher = StandardTestDispatcher()

    @OptIn(ExperimentalCoroutinesApi::class)
    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // **** onNoteClick event test **** //
    // **** OnNoteLongClick event test **** //

    // **** OnNewNoteClick event test **** //
    @Test
    fun onNoteClick() = runTest {
        viewModel = NoteSharedViewModel(noteUseCases, preferencesUseCases)

        viewModel.noteListScreenState.test {
            viewModel.onNoteListScreenEvent(NoteListScreenEvents.OnNewNoteClick)

            val state = awaitItem()
            assertEquals(-1L, state.noteIdToNavigate)

            cancelAndIgnoreRemainingEvents()
        }
    }

    // **** OnDeleteNoteBySwipe event test **** //
    // **** OnSaveLastDetailedNote event test **** //
    // **** OnSearchStringChange event test **** //
    // **** OnChangeNotesLayout event test **** //
    // **** OnMenuClick event test **** //
    // **** OnMenuItemClick event test **** //
    // **** OnAppThemeChange event test **** //
    // **** OnAppFontSizeChange event test **** //
    // **** OnAppNotesOrderChange event test **** //
    // **** OnHighlightItemClick event test **** //
    // **** OnNoteColorChange event test **** //
    // **** OnNotePriorityChange event test **** //
    // **** OnDialogDismiss event test **** //
    // **** OnUnDoClick event test **** //
    // **** OnNavigationConsumed event test **** //

    @Test
    fun onNewNoteClickEventTest() = runTest {
        viewModel = NoteSharedViewModel(noteUseCases, preferencesUseCases)

        viewModel.noteListScreenState.test {
            viewModel.onNoteListScreenEvent(NoteListScreenEvents.OnNewNoteClick)

            val state = awaitItem()
            assertEquals(-1L, state.noteIdToNavigate)

            cancelAndIgnoreRemainingEvents()
        }
    }

}