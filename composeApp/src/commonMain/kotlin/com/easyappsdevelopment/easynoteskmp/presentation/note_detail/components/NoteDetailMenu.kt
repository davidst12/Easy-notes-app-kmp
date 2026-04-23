package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.DETAIL_MENU_DELETE_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.DETAIL_MENU_PIN_OPTION
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.menu_delete_text
import easynoteskmp.composeapp.generated.resources.menu_pin_text
import easynoteskmp.composeapp.generated.resources.menu_priority_text
import easynoteskmp.composeapp.generated.resources.menu_unpin_text
import org.jetbrains.compose.resources.stringResource

enum class NoteDetailMenuAction {
    DELETE_NOTE, CHANGE_NOTE_PIN, CHANGE_NOTE_PRIORITY, DISMISS
}

@Composable
fun NoteDetailMenu(
    isMenuVisible: Boolean,
    isNotePinned: Boolean,
    onItemClick: (NoteDetailMenuAction) -> Unit,
    colorScheme: AppColorScheme,
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 75.dp, end = 12.dp),
        contentAlignment = Alignment.CenterEnd,
    ){
        Row (
            horizontalArrangement = Arrangement.End,
        ) {
            DropdownMenu(
                expanded = isMenuVisible,
                onDismissRequest = {
                    onItemClick(NoteDetailMenuAction.DISMISS)
                },
                modifier = Modifier.background(colorScheme.noteBackground)
            ) {
                DropdownMenuItem(
                    content = {
                        Text(stringResource(Res.string.menu_delete_text), color = colorScheme.noteTitle)
                    },
                    onClick = {
                        onItemClick(NoteDetailMenuAction.DELETE_NOTE)
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                        .testTag(DETAIL_MENU_DELETE_OPTION)
                )
                DropdownMenuItem(
                    content = {
                        if(isNotePinned){
                            Text(stringResource(Res.string.menu_unpin_text), color = colorScheme.noteTitle)
                        }else{
                            Text(stringResource(Res.string.menu_pin_text), color = colorScheme.noteTitle)
                        }
                    },
                    onClick = {
                        onItemClick(NoteDetailMenuAction.CHANGE_NOTE_PIN)
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                        .testTag(DETAIL_MENU_PIN_OPTION)
                )
                DropdownMenuItem(
                    content = {
                        Text(stringResource(Res.string.menu_priority_text), color = colorScheme.noteTitle)
                    },
                    onClick = {
                        onItemClick(NoteDetailMenuAction.CHANGE_NOTE_PRIORITY)
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
            }
        }
    }
}