package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.lifecycle.viewmodel.compose.viewModel
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.cancel_keyboard_text
import easynoteskmp.composeapp.generated.resources.detailed_edited_text
import easynoteskmp.composeapp.generated.resources.dialog_theme_light_option
import easynoteskmp.composeapp.generated.resources.menu_delete_text
import easynoteskmp.composeapp.generated.resources.menu_pin_text
import easynoteskmp.composeapp.generated.resources.menu_priority_text
import easynoteskmp.composeapp.generated.resources.menu_theme_text
import easynoteskmp.composeapp.generated.resources.menu_unpin_text
import kotlinx.datetime.LocalDate
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.Theme.ColorScheme
import org.example.easynoteskmp.UI.dialogs.priorityDialog
import org.example.easynoteskmp.isIosSystem
import org.jetbrains.compose.resources.stringResource

@Composable
fun DetailedHeader(
    navToHome : () -> Unit,
    editedDate: LocalDate,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){
    var menuVisible by remember { mutableStateOf(false) }

    detailedTopBar(detailedViewModel, colorFactory, editedDate, navToHome) {menuVisible = true}
    detailedMenu(detailedViewModel, colorFactory, menuVisible) {menuVisible = false}
}

@Composable
fun detailedTopBar(
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme,
    editedDate: LocalDate,
    navToHome : () -> Unit,
    showMenu : () -> Unit,
){

    val titleEditTextIsFocused = detailedViewModel.titleEditTextIsFocused
    val bodyEditTextIsFocused = detailedViewModel.bodyEditTextIsFocused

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
                text = stringResource(Res.string.detailed_edited_text) + detailedViewModel.refactorDateString(editedDate),
                color = colorFactory.noteDate
            )
        }
        if(isIosSystem() && (titleEditTextIsFocused || bodyEditTextIsFocused)){
            Text(
                text = stringResource(Res.string.cancel_keyboard_text),
                color = colorFactory.icons,
                modifier = Modifier
                    .clickable {
                        detailedViewModel.keyboardMustBeClosed(true)
                    }
            )
        }
        Icon(
            imageVector = Icons.Filled.MoreVert,
            "",
            modifier = Modifier
                .wrapContentSize()
                .size(32.dp)
                .clickable {
                    showMenu()
                    detailedViewModel.keyboardMustBeClosed(true)
                },
            tint = colorFactory.icons
        )
    }
}

@Composable
fun detailedMenu(
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme,
    menuVisible: Boolean,
    dismissMenu : () -> Unit,
){

    var priorityMenuVisible by remember { mutableStateOf(false) }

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
                    dismissMenu()
                },
                modifier = Modifier
                    .background(colorFactory.noteBackground)
            ) {
                DropdownMenuItem(
                    content = {
                        Text(stringResource(Res.string.menu_delete_text), color = colorFactory.noteTitle)
                    },
                    onClick = {
                        detailedViewModel.deleteNote()
                        dismissMenu()
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        if(detailedViewModel.isPinned()){
                            Text(stringResource(Res.string.menu_unpin_text), color = colorFactory.noteTitle)
                        }else{
                            Text(stringResource(Res.string.menu_pin_text), color = colorFactory.noteTitle)
                        }
                    },
                    onClick = {
                        if(detailedViewModel.isPinned()){
                            detailedViewModel.unpinNote()
                        }else{
                            detailedViewModel.pinNote()
                        }
                        dismissMenu()
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text(stringResource(Res.string.menu_priority_text), color = colorFactory.noteTitle)
                    },
                    onClick = {
                        priorityMenuVisible = true
                        dismissMenu()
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
