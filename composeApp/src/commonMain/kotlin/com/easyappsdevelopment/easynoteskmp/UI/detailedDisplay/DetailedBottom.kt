package com.easyappsdevelopment.easynoteskmp.UI.detailedDisplay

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
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.detailed_created_text
import kotlinx.datetime.LocalDate
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import org.jetbrains.compose.resources.stringResource

@Composable
fun DetailedBottom(
    createdDate: LocalDate,
    viewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){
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
            if(createdDate != LocalDate(1999, 12, 31)){
                Text(
                    text = stringResource(Res.string.detailed_created_text) + viewModel.refactorDateString(createdDate),
                    color = colorFactory.noteDate
                )
            }
        }
    }
}