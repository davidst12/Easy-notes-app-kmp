package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FloatingActionButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.SAVE_NOTE_BUTTON

@Composable
fun FloatingSaveNoteButton(
    onClick : () -> Unit,
    colorScheme: AppColorScheme
){
    FloatingActionButton(
        onClick = {
            onClick()
        },
        shape = RoundedCornerShape(
            12.dp
        ),
        backgroundColor = colorScheme.fabButton,
        modifier = Modifier
            .padding(8.dp)
            .size(60.dp)
            .testTag(SAVE_NOTE_BUTTON),
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 8.dp
        )
    ) {
        Icon(Icons.Filled.Check, "", tint = colorScheme.fabText)
    }
}