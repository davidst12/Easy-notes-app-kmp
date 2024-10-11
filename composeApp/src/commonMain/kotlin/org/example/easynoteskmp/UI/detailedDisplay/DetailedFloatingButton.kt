package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FloatingActionButtonDefaults
import androidx.compose.material.FloatingActionButtonElevation
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import org.example.easynoteskmp.Logic.NoteDetailedViewModel
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.ColorScheme

@Composable
fun DetailedFloatingButton(
    navToHome : () -> Unit,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){

    val scope = rememberCoroutineScope()

    FloatingActionButton(
        onClick = {
            detailedViewModel.saveNote()
            navToHome()
        },
        shape = RoundedCornerShape(
            12.dp
        ),
        backgroundColor = colorFactory.fabButton,
        modifier = Modifier
            .padding(8.dp)
            .size(60.dp),
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 8.dp
        )
    ) {
        Icon(Icons.Filled.Check, "", tint = colorFactory.fabText)
    }
}