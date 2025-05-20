package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences

@Composable
fun NotesLazyGridColumn(
    notesList: List<Note>,
    onNoteClick: (note: Note) -> Unit,
    onNoteLongClick: (note: Note) -> Unit,
    preferences: UserPreferences,
) {

    LazyVerticalStaggeredGrid(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 8.dp)
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = null,
                onClick = {}
            ),
        columns = StaggeredGridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ){
        if(notesList.isNotEmpty()){
            items(notesList) { note ->
                NoteItemCard(
                    note = note,
                    onNoteClick = {onNoteClick(note)},
                    onNoteLongClick = {onNoteLongClick(note)},
                    preferences = preferences,
                )
            }
        }
    }
}