package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.FontSizeDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.NoteItemColorsDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.OrderDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.PriorityDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.ThemeDialog
import com.easyappsdevelopment.easynoteskmp.presentation.snackbar.ErrorSnackBar
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.FloatingAddNoteButton
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.HighlightTopBar
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteListMenu
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NotesLazyColumn
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NotesLazyGridColumn
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.SearchTopBar
import com.easyappsdevelopment.easynoteskmp.presentation.snackbar.UnDoSnackBar
import com.easyappsdevelopment.easynoteskmp.presentation.shared.NoteSharedViewModel
import com.easyappsdevelopment.easynoteskmp.presentation.shared.PreferencesState
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider

@Composable
fun NoteListScreenRoot(
    viewModel: NoteSharedViewModel,
    navigateForward: (Long) -> Unit,
) {
    val state = viewModel.noteListScreenState.collectAsStateWithLifecycle()
    val preferencesState = viewModel.preferencesState.collectAsStateWithLifecycle()

    NoteListScreen(
        state = state.value,
        preferencesState = preferencesState.value,
        onEvent = viewModel::onNoteListScreenEvent,
        navigateForward = navigateForward,
    )
}

@Composable
fun NoteListScreen(
    state: NoteListScreenState,
    preferencesState: PreferencesState,
    onEvent: (NoteListScreenEvents) -> Unit,
    navigateForward: (Long) -> Unit,
) {

    val colorScheme = AppThemeProvider.getAppColorScheme(preferencesState.userPreferences.theme)

    val snackBarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        backgroundColor = colorScheme.screenBackground,
        modifier = Modifier.statusBarsPadding().imePadding(),
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = {
            if(state.notesList.any {it -> it.isHighlighted }) {
                HighlightTopBar(
                    highlightNoteList = state.notesList.filter { it.isHighlighted },
                    onItemClick = {
                        onEvent(NoteListScreenEvents.OnHighlightItemClick(it))
                    },
                    colorScheme = colorScheme
                )
            }else {
                SearchTopBar(
                    searchString = state.searchString,
                    onSearchStringChange = {
                        onEvent(NoteListScreenEvents.OnSearchStringChange(it))
                    },
                    notesLayout = preferencesState.userPreferences.layoutStyle,
                    onChangeLayoutClick = {
                        onEvent(NoteListScreenEvents.OnChangeNotesLayout)
                    },
                    onMenuClick = {
                        onEvent(NoteListScreenEvents.OnMenuClick)
                    },
                    colorScheme = colorScheme
                )
            }
        },
        floatingActionButton = {
            FloatingAddNoteButton(
                onClick = { onEvent(NoteListScreenEvents.OnNewNoteClick) },
                colorScheme = colorScheme
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorScheme.screenBackground)
            ) {
                Divider(
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp),
                    color = colorScheme.noteBackground
                )
                val listToShow = if(state.searchString.isEmpty()) state.notesList
                    else state.notesList.filter {
                        it.title.contains(state.searchString, true)
                                || it.body.contains(state.searchString, true)
                    }
                if(preferencesState.userPreferences.layoutStyle == LayoutStyle.LIST){
                    NotesLazyColumn(
                        notesList = listToShow,
                        onNoteClick = {
                            onEvent(NoteListScreenEvents.OnNoteClick(it))
                                      },
                        onNoteLongClick = { onEvent(NoteListScreenEvents.OnNoteLongClick(it)) },
                        onDeleteNote = { onEvent(NoteListScreenEvents.OnDeleteNoteBySwipe(it)) },
                        preferences = preferencesState.userPreferences,
                    )
                } else {
                    NotesLazyGridColumn(
                        notesList = listToShow,
                        onNoteClick = {
                            onEvent(NoteListScreenEvents.OnNoteClick(it)) }
                        ,
                        onNoteLongClick = { onEvent(NoteListScreenEvents.OnNoteLongClick(it)) },
                        preferences = preferencesState.userPreferences,
                    )
                }
            }
        }
    )

    // **************** Navigation ******************* //
    LaunchedEffect(state.canNavigateForward, state.noteIdToNavigate){
        if(state.canNavigateForward) {
            navigateForward(state.noteIdToNavigate)
            onEvent(NoteListScreenEvents.OnNavigationConsumed)
        }
    }

    // **************** Menus and Dialogs ******************* //
    if(state.isMenuVisible) {
        NoteListMenu(
            isVisible = state.isMenuVisible,
            onItemClick = {
                onEvent(NoteListScreenEvents.OnMenuItemClick(it))
            },
            colorScheme = colorScheme
        )
    }

    if(state.isThemeDialogVisible) {
        ThemeDialog(
            currentAppTheme = preferencesState.userPreferences.theme,
            onAccept = {
                onEvent(NoteListScreenEvents.OnAppThemeChange(it))
            },
            closeDialog = {
                onEvent(NoteListScreenEvents.OnDialogDismiss)
            },
            colorScheme = colorScheme
        )

    }

    if(state.isFontSizeDialogVisible) {
        FontSizeDialog(
            currentAppFontSize = preferencesState.userPreferences.fontSize,
            onAccept = {
                onEvent(NoteListScreenEvents.OnAppFontSizeChange(it))
            },
            closeDialog = {
                onEvent(NoteListScreenEvents.OnDialogDismiss)
            },
            colorScheme = colorScheme
        )
    }

    if(state.isNotesOrderDialogVisible) {
        OrderDialog(
            currentAppNotesOrder = preferencesState.userPreferences.notesOrder,
            onAccept = {
                onEvent(NoteListScreenEvents.OnAppNotesOrderChange(it))
            },
            closeDialog = {
                onEvent(NoteListScreenEvents.OnDialogDismiss)
            },
            colorScheme = colorScheme
        )
    }

    if(state.isNotesPriorityDialogVisible) {
        PriorityDialog(
            currentNotePriorityPriority = state.notesList.find { n -> n.isHighlighted }?.priority ?: 0,
            onAccept = { onEvent(NoteListScreenEvents.OnNotePriorityChange(it)) },
            closeDialog = { onEvent(NoteListScreenEvents.OnDialogDismiss) },
            colorScheme = colorScheme
        )
    }

    if(state.isNotesColorDialogVisible) {
        NoteItemColorsDialog(
            currentAppTheme = preferencesState.userPreferences.theme,
            currentNoteTheme = state.notesList.find { n -> n.isHighlighted }?.noteTheme ?: 0,
            onAccept = { onEvent(NoteListScreenEvents.OnNoteColorChange(it)) },
            closeDialog = { onEvent(NoteListScreenEvents.OnDialogDismiss) },
            colorScheme = colorScheme
        )
    }

    // **************** SnackBar ******************* //
    LaunchedEffect(state.recentlyDeletedNote) {
        if(state.recentlyDeletedNote) {
            UnDoSnackBar(
                coroutineScope = coroutineScope,
                snackBarHostState = snackBarHostState,
                onAction = {
                    onEvent(NoteListScreenEvents.OnUnDoClick(it))
                }
            )
        }
    }

    LaunchedEffect(state.snackBarErrorText) {
        if(state.snackBarErrorText.isNotEmpty()) {
            ErrorSnackBar(
                coroutineScope = coroutineScope,
                snackBarHostState = snackBarHostState,
                message = state.snackBarErrorText
            )
        }
    }

    // **************** Handle back button from detail screen ******************* //
    LaunchedEffect(true) {
        if(!state.isLastDetailedNoteSaved) {
            onEvent(NoteListScreenEvents.OnSaveLastDetailedNote)
        }
    }

}