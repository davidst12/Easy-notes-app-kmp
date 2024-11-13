package com.easyappsdevelopment.easynoteskmp.UI.homeDisplay

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FloatingActionButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme

@Composable
fun HomeFloatingButton(
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
){
    FloatingActionButton(
        onClick = {
            viewModel.clearHighlightedList()
            navToDetailedNote(-1)
        },
        modifier = Modifier
            .padding(8.dp)
            .size(60.dp),
        shape = RoundedCornerShape(
            12.dp
        ),
        backgroundColor = colorFactory.fabButton,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 8.dp
        )
    ) {
        Icon(Icons.Filled.Add, "", tint = colorFactory.fabText)
    }
}