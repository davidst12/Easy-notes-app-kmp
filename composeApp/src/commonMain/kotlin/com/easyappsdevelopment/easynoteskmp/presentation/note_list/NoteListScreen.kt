package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.FontSizeDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.NoteItemColorsDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.OrderDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.PriorityDialog
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.ThemeDialog
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.FloatingAddNoteButton
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.HighlightTopBar
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteListMenu
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NotesLazyColumn
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NotesLazyGridColumn
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.SearchTopBar
import com.easyappsdevelopment.easynoteskmp.presentation.note_shared.NoteSharedViewModel
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider

@Composable
fun NoteListScreenRoot(
    viewModel: NoteSharedViewModel,
    navigateForward: (Long) -> Unit,
    preferences: UserPreferences
) {
    val state = viewModel.noteListScreenState.collectAsStateWithLifecycle()
    NoteListScreen(
        state = state.value,
        onEvent = viewModel::onNoteListScreenEvent,
        navigateForward = navigateForward,
        preferences = preferences
    )
}

@Composable
fun NoteListScreen(
    state: NoteListScreenState,
    onEvent: (NoteListScreenEvents) -> Unit,
    navigateForward: (Long) -> Unit,
    preferences: UserPreferences
) {

    val colorScheme = AppThemeProvider.getAppColorScheme(preferences.theme)

    Scaffold(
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
                    notesLayout = state.notesLayout,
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
                if(state.notesLayout == LayoutStyle.LIST){
                    NotesLazyColumn(
                        notesList = state.notesList,
                        onNoteClick = { onEvent(NoteListScreenEvents.OnNoteClick(it)) },
                        onNoteLongClick = { onEvent(NoteListScreenEvents.OnNoteLongClick(it)) },
                        preferences = preferences,
                    )
                } else {
                    NotesLazyGridColumn(
                        notesList = state.notesList,
                        onNoteClick = { onEvent(NoteListScreenEvents.OnNoteClick(it)) },
                        onNoteLongClick = { onEvent(NoteListScreenEvents.OnNoteLongClick(it)) },
                        preferences = preferences,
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
            currentAppTheme = preferences.theme,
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
            currentAppFontSize = preferences.fontSize,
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
            currentAppNotesOrder = preferences.notesOrder,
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
            currentAppTheme = preferences.theme,
            currentNoteTheme = state.notesList.find { n -> n.isHighlighted }?.noteTheme ?: 0,
            onAccept = { onEvent(NoteListScreenEvents.OnNoteColorChange(it)) },
            closeDialog = { onEvent(NoteListScreenEvents.OnDialogDismiss) },
            colorScheme = colorScheme
        )
    }
}