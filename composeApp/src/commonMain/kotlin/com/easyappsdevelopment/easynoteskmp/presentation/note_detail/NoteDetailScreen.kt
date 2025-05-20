package com.easyappsdevelopment.easynoteskmp.presentation.note_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.dialogs.PriorityDialog
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.FloatingSaveNoteButton
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailContent
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailFooter
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailHeader
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components.NoteDetailMenu
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreen
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenEvents
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenState
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.FloatingAddNoteButton
import com.easyappsdevelopment.easynoteskmp.presentation.note_shared.NoteSharedViewModel
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider
import kotlinx.datetime.LocalDate

@Composable
fun NoteDetailScreenRoot(
    noteId: Long,
    viewModel: NoteSharedViewModel,
    navigateBackward: () -> Unit,
    preferences: UserPreferences
) {
    val state = viewModel.noteDetailScreenState.collectAsStateWithLifecycle()

    LaunchedEffect(noteId) {
        viewModel.loadNoteById(noteId)
    }

    NoteDetailScreen(
        state = state.value,
        onEvent = viewModel::onNoteDetailScreenEvent,
        navigateBackward = navigateBackward,
        preferences = preferences
    )
}

@Composable
fun NoteDetailScreen(
    state: NoteDetailScreenState,
    onEvent: (NoteDetailScreenEvents) -> Unit,
    navigateBackward: () -> Unit,
    preferences: UserPreferences
) {

    val appColorScheme = AppThemeProvider.getAppColorScheme(preferences.theme)

    Scaffold(
        floatingActionButton = {
            FloatingSaveNoteButton(
                onClick = { onEvent(NoteDetailScreenEvents.OnNoteSaveClick) },
                colorScheme = appColorScheme
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(appColorScheme.screenBackground),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                if(state.note != null) {
                    NoteDetailHeader(
                        onBackClick = { onEvent(NoteDetailScreenEvents.OnNoteSaveClick) },
                        onMenuClick = { onEvent(NoteDetailScreenEvents.OnMenuClick) },
                        editedDate = state.note.modificationDate,
                        colorScheme = appColorScheme
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    NoteDetailContent(
                        modifier = Modifier.weight(1f),
                        note = state.note,
                        onNoteTextsChange = { newTitle, newBody ->
                            onEvent(NoteDetailScreenEvents.OnNoteTextsChange(newTitle, newBody)) },
                        preferences = preferences,
                        colorScheme = appColorScheme
                    )
                    NoteDetailFooter(
                        creationDate = state.note.creationDate,
                        colorScheme = appColorScheme
                    )
                }
            }
        }
    )

    // **************** Navigation ******************* //
    LaunchedEffect(state.canNavigateBackward){
        if(state.canNavigateBackward) {
            navigateBackward()
            onEvent(NoteDetailScreenEvents.OnNavigationConsumed)
        }
    }

    // **************** Menus and Dialogs ******************* //
    if(state.isMenuVisible) {
        NoteDetailMenu(
            isMenuVisible = true,
            isNotePinned = state.note?.isPinned ?: false,
            onItemClick = { onEvent(NoteDetailScreenEvents.OnMenuItemClick(it)) },
            colorScheme = appColorScheme
        )
    }

    if(state.isNotePriorityDialogVisible) {
        PriorityDialog(
            currentNotePriorityPriority = state.note?.priority ?: 0,
            onAccept = { onEvent(NoteDetailScreenEvents.OnNotePriorityChange(it)) },
            closeDialog = { onEvent(NoteDetailScreenEvents.OnDialogDismiss) },
            colorScheme = appColorScheme
        )
    }
}