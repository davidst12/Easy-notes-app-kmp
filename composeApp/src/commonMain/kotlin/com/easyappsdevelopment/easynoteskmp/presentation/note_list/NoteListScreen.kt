package com.easyappsdevelopment.easynoteskmp.presentation.note_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.Theme.lightColorScheme
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.HomeFloatingButton
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeBody.HomeBody
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeHeader.HomeHeader
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.FloatingAddNoteButton
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NotesLazyColumn
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.SearchTopBar
import com.easyappsdevelopment.easynoteskmp.presentation.note_shared.NoteSharedViewModel

@Composable
fun NoteListScreenRoot(
    viewModel: NoteSharedViewModel
) {

}

@Composable
fun NoteListScreen(
    state: NoteListScreenState,
    onEvent: (NoteListScreenEvents) -> Unit
) {
    Scaffold(
        topBar = {
            SearchTopBar()
        } ,
        //snackbarHost = { SnackbarHost(hostState = snackbarHostState)  },
        floatingActionButton = {
            FloatingAddNoteButton(
                onClick = {},
                colorFactory = lightColorScheme
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    //.background(colorFactory.screenBackground)
            ) {
                Divider(
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp),
                    // color = colorFactory.noteBackground
                )
                NotesLazyColumn(
                    pinnedNotesList = emptyList(),
                    notesList = emptyList(),
                    onNoteClick = {},
                    onNoteLongClick = {},
                    preferences = UserPreferences(),
                    colorFactory = lightColorScheme,
                )
            }
        }
    )
}