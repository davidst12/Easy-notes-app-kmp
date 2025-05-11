package com.easyappsdevelopment.easynoteskmp.preview.note_list

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.easyappsdevelopment.easynoteskmp.Theme.lightColorScheme
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize.*
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.components.NoteItemCard
import kotlinx.datetime.LocalDate


@Preview(showBackground = true)
@Composable
fun NoteItemCardPreview() {
    val exampleNote = Note(
        id = 1,
        title = "Ejemplo de nota",
        body = "Este es el contenido simulado de una nota.",
        creationDate = LocalDate(2023, 10, 10),
        modificationDate = LocalDate(2023, 10, 10),
        isHighlighted = false,
        isPinned = true,
        priority = 0,
        isPrivate = false,
        noteTheme = 2
    )

    val examplePreferences = UserPreferences(
        theme = ThemeMode.LIGHT,
        fontSize = MEDIUM,
        layoutStyle = LayoutStyle.LIST,
    )

    MaterialTheme {
        NoteItemCard(
            note = exampleNote,
            onNoteClick = {},
            onNoteLongClick = {},
            preferences = examplePreferences,
            colorFactory = lightColorScheme
        )
    }
}