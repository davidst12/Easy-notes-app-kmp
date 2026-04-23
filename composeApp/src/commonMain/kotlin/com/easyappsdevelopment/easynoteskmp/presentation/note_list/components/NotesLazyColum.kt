package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.NOTE_LIST

@Composable
fun NotesLazyColumn(
    notesList: List<Note>,
    onNoteClick: (note: Note) -> Unit,
    onNoteLongClick: (note: Note) -> Unit,
    onDeleteNote: (note: Note) -> Unit,
    preferences: UserPreferences,
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 8.dp)
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = null,
                onClick = {}
            )
            .testTag(NOTE_LIST),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ){
        if(notesList.isNotEmpty()){
            itemsIndexed(
                notesList,
                key = {i, it -> it.id}
            ){ i, note ->
                /*NoteItemCard(
                    note = note,
                    onNoteClick = {onNoteClick(note)},
                    onNoteLongClick = {onNoteLongClick(note)},
                    preferences = preferences,
                )*/
                SwipeNoteItemCard(
                    note = note,
                    onNoteClick = {onNoteClick(note)},
                    onNoteLongClick = {onNoteLongClick(note)},
                    onDeleteNote = {onDeleteNote(note)},
                    preferences = preferences,
                )
                if(notesList.lastIndex != i && note.isPinned && !notesList[i + 1].isPinned) {
                    Divider(
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
                        color = AppThemeProvider.getAppColorScheme(preferences.theme).noteBackground)
                }
            }
        }
    }
}