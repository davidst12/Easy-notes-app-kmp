package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FloatingActionButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.Theme.ColorScheme

@Composable
fun DetailedFloatingButton(
    navToHome : () -> Unit,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){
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