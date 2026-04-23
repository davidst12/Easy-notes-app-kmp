package com.easyappsdevelopment.easynoteskmp.presentation.theme.note

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme1Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme1Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme2Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme2Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme3Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.backgroundNoteItemTheme3Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme1Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme1Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme2Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme2Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme3Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.bodyTextNoteItemTheme3Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSecondaryContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSecondaryContainerLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceContainerHighLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme1Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme1Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme2Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme2Light
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme3Dark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.titleNoteItemTheme3Light
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode

object NoteThemeProvider {
    private val noteThemeDefaultLight = NoteColorScheme(
        backgroundColor = surfaceContainerHighLight,
        titleColor = primaryLight,
        bodyTextColor = onSecondaryContainerLight
    )

    private val noteThemeDefaultDark = NoteColorScheme(
        backgroundColor = surfaceContainerDark,
        titleColor = primaryDark,
        bodyTextColor = onSecondaryContainerDark
    )

    private val noteTheme1Light = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme1Light,
        titleColor = titleNoteItemTheme1Light,
        bodyTextColor = bodyTextNoteItemTheme1Light
    )

    private val noteTheme1Dark = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme1Dark,
        titleColor = titleNoteItemTheme1Dark,
        bodyTextColor = bodyTextNoteItemTheme1Dark
    )

    private val noteTheme2Light = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme2Light,
        titleColor = titleNoteItemTheme2Light,
        bodyTextColor = bodyTextNoteItemTheme2Light
    )

    private val noteTheme2Dark = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme2Dark,
        titleColor = titleNoteItemTheme2Dark,
        bodyTextColor = bodyTextNoteItemTheme2Dark
    )

    private val noteTheme3Light = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme3Light,
        titleColor = titleNoteItemTheme3Light,
        bodyTextColor = bodyTextNoteItemTheme3Light
    )

    private val noteTheme3Dark = NoteColorScheme(
        backgroundColor = backgroundNoteItemTheme3Dark,
        titleColor = titleNoteItemTheme3Dark,
        bodyTextColor = bodyTextNoteItemTheme3Dark
    )

    @Composable
    private fun getBinaryTheme(appTheme: ThemeMode): ThemeMode {
        return when(appTheme){
            ThemeMode.LIGHT -> ThemeMode.LIGHT
            ThemeMode.DARK -> ThemeMode.DARK
            else -> if(isSystemInDarkTheme()) ThemeMode.DARK else ThemeMode.LIGHT
        }
    }

    @Composable
    fun getNoteColorScheme(noteColorIndex: Int, appTheme: ThemeMode): NoteColorScheme {
        val binaryAppTheme = getBinaryTheme(appTheme)
        return when (noteColorIndex) {
            0 -> {
                if (binaryAppTheme == ThemeMode.LIGHT) noteThemeDefaultLight
                else noteThemeDefaultDark
            }

            1 -> {
                if (binaryAppTheme == ThemeMode.LIGHT) noteTheme1Light
                else noteTheme1Dark
            }

            2 -> {
                if (binaryAppTheme == ThemeMode.LIGHT) noteTheme2Light
                else noteTheme2Dark
            }

            else -> {
                if (binaryAppTheme == ThemeMode.LIGHT) noteTheme3Light
                else noteTheme3Dark
            }
        }
    }

    @Composable
    fun getNoteColorOptionsList(appTheme: ThemeMode): List<NoteColorScheme> {
        val binaryAppTheme = getBinaryTheme(appTheme)
        return if(binaryAppTheme == ThemeMode.LIGHT) {
            listOf(
                noteThemeDefaultLight,
                noteTheme1Light,
                noteTheme2Light,
                noteTheme3Light)
        }else {
            listOf(
                noteThemeDefaultDark,
                noteTheme1Dark,
                noteTheme2Dark,
                noteTheme3Dark)
        }
    }
}