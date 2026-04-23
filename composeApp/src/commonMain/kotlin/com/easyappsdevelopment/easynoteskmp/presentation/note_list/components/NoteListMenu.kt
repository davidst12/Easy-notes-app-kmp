package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_MENU_ORDER_OPTION
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.menu_font_text
import easynoteskmp.composeapp.generated.resources.menu_order_text
import easynoteskmp.composeapp.generated.resources.menu_theme_text
import org.jetbrains.compose.resources.stringResource

enum class NoteListMenuAction {
    CHANGE_THEME, CHANGE_FONT, CHANGE_ORDER, DISMISS
}

@Composable
fun NoteListMenu(
    modifier: Modifier = Modifier,
    isVisible: Boolean,
    onItemClick: (NoteListMenuAction) -> Unit = {},
    colorScheme: AppColorScheme
) {

    val isMenuVisible = remember { mutableStateOf(isVisible) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 75.dp, end = 12.dp)
            .background(Color.Transparent)
        ,
        contentAlignment = Alignment.CenterEnd
    ){
        Row (
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.background(Color.Transparent)
        ) {
            DropdownMenu(
                expanded = isVisible,
                onDismissRequest = {
                    onItemClick(NoteListMenuAction.DISMISS)
                },
                modifier = Modifier
                    .background(colorScheme.noteBackground)
            ) {
                DropdownMenuItem(
                    content = {
                        Text(
                            stringResource(Res.string.menu_theme_text),
                            color = colorScheme.noteTitle)
                    },
                    onClick = {
                        onItemClick(NoteListMenuAction.CHANGE_THEME)
                        isMenuVisible.value = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text(
                            stringResource(Res.string.menu_font_text),
                            color = colorScheme.noteTitle)
                    },
                    onClick = {
                        onItemClick(NoteListMenuAction.CHANGE_FONT)
                        isMenuVisible.value = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text(
                            stringResource(Res.string.menu_order_text),
                            color = colorScheme.noteTitle)
                    },
                    onClick = {
                        onItemClick(NoteListMenuAction.CHANGE_ORDER)
                        isMenuVisible.value = false
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                        .testTag(LIST_MENU_ORDER_OPTION)
                )
            }
        }
    }
}