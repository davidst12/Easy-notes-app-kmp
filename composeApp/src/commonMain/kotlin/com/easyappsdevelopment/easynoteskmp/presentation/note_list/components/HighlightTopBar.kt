package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_HIGHLIGHT_MENU_DELETE_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_HIGHLIGHT_MENU_PIN_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_MENU_ORDER_OPTION
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import easynoteskmp.composeapp.generated.resources.keep_off_icon
import easynoteskmp.composeapp.generated.resources.palette_icon
import easynoteskmp.composeapp.generated.resources.priority_high
import org.jetbrains.compose.resources.vectorResource

enum class HighlightTopBarItems {
    DELETE_NOTES, CHANGE_NOTE_PIN, CHANGE_NOTE_PRIORITY, CHANGE_NOTE_COLOR, DISMISS
}

@Composable
fun HighlightTopBar(
    modifier: Modifier = Modifier,
    highlightNoteList: List<Note>,
    onItemClick: (HighlightTopBarItems) -> Unit,
    colorScheme: AppColorScheme
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(colorScheme.screenBackground)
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
                        onItemClick(HighlightTopBarItems.DISMISS)
                    },
                tint = colorScheme.icons,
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
            if(highlightNoteList.size == 1){
                Icon(
                    imageVector = vectorResource(Res.drawable.palette_icon),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            onItemClick(HighlightTopBarItems.CHANGE_NOTE_COLOR)
                        }
                        .rotate(45.0f),
                    tint = colorScheme.icons,
                )
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.priority_high),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            onItemClick(HighlightTopBarItems.CHANGE_NOTE_PRIORITY)
                        },
                    tint = colorScheme.icons,
                )
            }
            if(highlightNoteList.all { n -> n.isPinned } || highlightNoteList.all { n -> !n.isPinned }) {
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = if(highlightNoteList.all { n -> n.isPinned }) vectorResource(Res.drawable.keep_off_icon)
                    else vectorResource(Res.drawable.keep_icon),
                    contentDescription = "",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            onItemClick(HighlightTopBarItems.CHANGE_NOTE_PIN)
                        }
                        .rotate(45.0f)
                        .testTag(LIST_HIGHLIGHT_MENU_PIN_OPTION),
                    tint = colorScheme.icons,
                )
            }
            Spacer(modifier = Modifier.size(24.dp))
            Icon(
                imageVector = Icons.Filled.Delete,
                "",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        onItemClick(HighlightTopBarItems.DELETE_NOTES)
                    }
                    .testTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION),
                tint = colorScheme.icons,
            )
        }
    }
}