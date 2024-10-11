package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDate
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.Theme.ColorScheme
import org.example.easynoteskmp.UI.dialogs.priorityDialog

@Composable
fun DetailedHeader(
    navToHome : () -> Unit,
    editedDate: LocalDate,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){

    var menuVisible by remember { mutableStateOf(false) }
    var priorityMenuVisible by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 32.dp,
                bottom = 0.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            imageVector = Icons.Filled.ArrowBack,
            "",
            modifier = Modifier
                .wrapContentSize()
                .size(32.dp)
                .clickable {
                    detailedViewModel.saveNote()
                    navToHome()
                },
            tint = colorFactory.icons
        )
        Box(modifier = Modifier
            .wrapContentSize()
        ){
            Text(
                text = "Edited: " + detailedViewModel.refactorDateString(editedDate),
                color = colorFactory.noteDate
            )
        }
        Icon(
            imageVector = Icons.Filled.MoreVert,
            "",
            modifier = Modifier
                .wrapContentSize()
                .size(32.dp)
                .clickable {
                    menuVisible = true
                },
            tint = colorFactory.icons
        )
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(end = 12.dp),
        contentAlignment = Alignment.CenterEnd,
    ){
        Row (
            horizontalArrangement = Arrangement.End,
            ) {
            DropdownMenu(
                expanded = menuVisible,
                onDismissRequest = {
                    menuVisible = false
                },
            modifier = Modifier
                .background(colorFactory.noteBackground)
            ) {
                DropdownMenuItem(
                    content = {
                        Text("Delete", color = colorFactory.noteTitle)
                    },
                    onClick = {
                        detailedViewModel.deleteNote()
                        menuVisible = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        if(detailedViewModel.isPinned()){
                            Text("Unpin", color = colorFactory.noteTitle)
                        }else{
                            Text("Pin", color = colorFactory.noteTitle)
                        }
                    },
                    onClick = {
                        if(detailedViewModel.isPinned()){
                            detailedViewModel.unpinNote()
                        }else{
                            detailedViewModel.pinNote()
                        }
                        menuVisible = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text("Priority", color = colorFactory.noteTitle)
                    },
                    onClick = {
                        priorityMenuVisible = true
                        menuVisible = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
            }
        }
    }
    if(priorityMenuVisible){
        priorityDialog(
            {priorityMenuVisible = false },
            {prioritySelected: Int -> detailedViewModel.updateHighlightedNotePriority(prioritySelected) },
            detailedViewModel.currentNoteSelected.note!!.priority
        )
    }
}
