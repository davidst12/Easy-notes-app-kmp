package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.presentation.utils.EMPTY_DATE_TIME
import com.easyappsdevelopment.easynoteskmp.presentation.utils.formatDateTime
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.DETAIL_MENU_ICON
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.cancel_keyboard_text
import easynoteskmp.composeapp.generated.resources.detailed_created_text
import easynoteskmp.composeapp.generated.resources.detailed_edited_text
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import org.jetbrains.compose.resources.stringResource

@Composable
fun NoteDetailHeader(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onMenuClick: () -> Unit,
    editedDate: LocalDateTime,
    colorScheme: AppColorScheme
) {

    Row(
        modifier = modifier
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
                    onBackClick()
                },
            tint = colorScheme.icons
        )
        Box(modifier = Modifier
            .wrapContentSize()
        ){
            if(editedDate != EMPTY_DATE_TIME) {
                Text(
                    text = stringResource(Res.string.detailed_edited_text) +  formatDateTime(editedDate),
                    color = colorScheme.noteDate
                )
            }
        }
        Icon(
            imageVector = Icons.Filled.MoreVert,
            "",
            modifier = Modifier
                .wrapContentSize()
                .size(32.dp)
                .clickable {
                    onMenuClick()
                }
                .testTag(DETAIL_MENU_ICON),
            tint = colorScheme.icons
        )
    }
}