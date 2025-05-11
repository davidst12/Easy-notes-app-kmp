package com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeHeader

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import easynoteskmp.composeapp.generated.resources.keep_off_icon
import easynoteskmp.composeapp.generated.resources.palette_icon
import easynoteskmp.composeapp.generated.resources.priority_high
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.UI.dialogs.noteItemColorsDialog
import com.easyappsdevelopment.easynoteskmp.UI.dialogs.priorityDialog
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import org.jetbrains.compose.resources.vectorResource

@Composable
fun highlightTopBar(
    viewModel: NoteViewModel,
){
    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()

    var notePaletteMenuVisible by remember { mutableStateOf(false) }
    var priorityMenuVisible by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 16.dp,
                bottom = 16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
            modifier = Modifier
                .wrapContentWidth()
                .size(40.dp)
                .background(color = Color.Transparent, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Clear,
                "",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        viewModel.clearHighlightedList()
                    },
                tint = colorFactory.icons,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .size(40.dp)
                .background(color = Color.Transparent, shape = CircleShape)
                .padding(end = 6.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if(viewModel.isJustOneNoteHighlighted()){
                Icon(
                    imageVector = vectorResource(Res.drawable.palette_icon),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            notePaletteMenuVisible = true
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.priority_high),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            priorityMenuVisible = true
                        },
                    tint = colorFactory.icons,
                )
            }
            if(viewModel.isAllHighlightedNotesPinned()){
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.keep_off_icon),
                    "",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            viewModel.unpinHighlightedNotes()
                            viewModel.clearHighlightedList()
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
            }else if(viewModel.isAllHighlightedNotesNotPinned()){
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.keep_icon),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            viewModel.pinHighlightedNotes()
                            viewModel.clearHighlightedList()
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
            }

            Spacer(modifier = Modifier.size(24.dp))
            Icon(
                imageVector = Icons.Filled.Delete,
                "",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        viewModel.deleteHighlightNotes()
                    },
                tint = colorFactory.icons,
            )
        }
    }
    if(notePaletteMenuVisible){
        noteItemColorsDialog(
            { notePaletteMenuVisible = false
                viewModel.clearHighlightedList()},
            viewModel
        )
    }
    if(priorityMenuVisible){
        priorityDialog(
            {priorityMenuVisible = false
                viewModel.clearHighlightedList()},
            {prioritySelected: Int -> viewModel.updateHighlightedNotePriority(prioritySelected)
                viewModel.clearHighlightedList()},
            viewModel.noteIdHighlighted.first().priority
        )
    }
}