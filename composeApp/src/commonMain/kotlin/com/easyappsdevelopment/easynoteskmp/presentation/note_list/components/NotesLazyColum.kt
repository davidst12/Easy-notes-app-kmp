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
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeBody.NoteItem
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeBody.swipe2
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences

@Composable
fun NotesLazyColumn(
    pinnedNotesList: List<Note>,
    notesList: List<Note>,
    onNoteClick: (note: Note) -> Unit,
    onNoteLongClick: (note: Note) -> Unit,
    preferences: UserPreferences,
    colorFactory: ColorScheme,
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
            ),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ){
        if(pinnedNotesList.isNotEmpty()){
            itemsIndexed(
                pinnedNotesList,
                key = {i, it -> it.id}
            ){ i, note ->
                // swipe2(note, navToDetailedNote, viewModel, colorFactory)
                NoteItemCard(
                    note = note,
                    onNoteClick = {onNoteClick(note)},
                    onNoteLongClick = {onNoteLongClick(note)},
                    preferences = preferences,
                    colorFactory = colorFactory
                )
            }
        }
    }
}