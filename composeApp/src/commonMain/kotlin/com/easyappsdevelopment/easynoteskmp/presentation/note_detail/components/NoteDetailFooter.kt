package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.presentation.utils.EMPTY_DATE_TIME
import com.easyappsdevelopment.easynoteskmp.presentation.utils.formatDate
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.detailed_created_text
import kotlinx.datetime.LocalDate
import org.jetbrains.compose.resources.stringResource

@Composable
fun NoteDetailFooter(
    modifier: Modifier = Modifier,
    creationDate: LocalDate,
    colorScheme: AppColorScheme
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 8.dp,
                bottom = 24.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(modifier = Modifier
            .wrapContentSize()
        ){
            if(creationDate != EMPTY_DATE_TIME){
                Text(
                    text = stringResource(Res.string.detailed_created_text) + formatDate(creationDate),
                    color = colorScheme.noteDate
                )
            }
        }
    }
}