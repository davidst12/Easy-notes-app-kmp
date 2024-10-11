package org.example.easynoteskmp.UI

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import backgroundNoteItemTheme1Dark
import backgroundNoteItemTheme1Light
import backgroundNoteItemTheme2Dark
import backgroundNoteItemTheme2Light
import backgroundNoteItemTheme3Dark
import backgroundNoteItemTheme3Light
import bodyTextNoteItemTheme1Dark
import bodyTextNoteItemTheme1Light
import bodyTextNoteItemTheme2Dark
import bodyTextNoteItemTheme2Light
import bodyTextNoteItemTheme3Dark
import bodyTextNoteItemTheme3Light
import onSecondaryContainerDark
import onSecondaryContainerLight
import org.example.easynoteskmp.UI.homeDisplay.dialogs.ThemeValue
import primaryDark
import primaryLight
import surfaceContainerDark
import surfaceContainerHighLight
import titleNoteItemTheme1Dark
import titleNoteItemTheme1Light
import titleNoteItemTheme2Dark
import titleNoteItemTheme2Light
import titleNoteItemTheme3Dark
import titleNoteItemTheme3Light

data class NotesItemTheme(
    val backgroundColor: Color,
    val titleColor: Color,
    val bodyTextColor: Color
)

val noteThemeDefaultLight = NotesItemTheme(
    backgroundColor = surfaceContainerHighLight,
    titleColor = primaryLight,
    bodyTextColor = onSecondaryContainerLight
)

val noteThemeDefaultDark = NotesItemTheme(
    backgroundColor = surfaceContainerDark,
    titleColor = primaryDark,
    bodyTextColor = onSecondaryContainerDark
)

val noteTheme1Light = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme1Light,
    titleColor = titleNoteItemTheme1Light,
    bodyTextColor = bodyTextNoteItemTheme1Light
)

val noteTheme1Dark = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme1Dark,
    titleColor = titleNoteItemTheme1Dark,
    bodyTextColor = bodyTextNoteItemTheme1Dark
)

val noteTheme2Light = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme2Light,
    titleColor = titleNoteItemTheme2Light,
    bodyTextColor = bodyTextNoteItemTheme2Light
)

val noteTheme2Dark = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme2Dark,
    titleColor = titleNoteItemTheme2Dark,
    bodyTextColor = bodyTextNoteItemTheme2Dark
)

val noteTheme3Light = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme3Light,
    titleColor = titleNoteItemTheme3Light,
    bodyTextColor = bodyTextNoteItemTheme3Light
)

val noteTheme3Dark = NotesItemTheme(
    backgroundColor = backgroundNoteItemTheme3Dark,
    titleColor = titleNoteItemTheme3Dark,
    bodyTextColor = bodyTextNoteItemTheme3Dark
)

@Composable
fun getBinaryTheme(appTheme: ThemeValue): ThemeValue{
    return when(appTheme){
        ThemeValue.LIGHT -> ThemeValue.LIGHT
        ThemeValue.DARK -> ThemeValue.DARK
        else -> if(isSystemInDarkTheme()) ThemeValue.DARK else ThemeValue.LIGHT
    }
}

@Composable
fun getNoteItemTheme(i: Int, appTheme: ThemeValue): NotesItemTheme {
    val binaryAppTheme = getBinaryTheme(appTheme)
    return when (i) {
        0 -> {
            if (binaryAppTheme == ThemeValue.LIGHT) noteThemeDefaultLight
            else noteThemeDefaultDark
        }
        1 -> {
            if (binaryAppTheme == ThemeValue.LIGHT) noteTheme1Light
            else noteTheme1Dark
        }
        2 -> {
            if (binaryAppTheme == ThemeValue.LIGHT) noteTheme2Light
            else noteTheme2Dark
        }
        else -> {
            if (binaryAppTheme == ThemeValue.LIGHT) noteTheme3Light
            else noteTheme3Dark
        }
    }
}

