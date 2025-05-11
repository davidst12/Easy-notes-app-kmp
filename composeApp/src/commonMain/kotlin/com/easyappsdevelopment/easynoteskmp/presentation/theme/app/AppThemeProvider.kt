package com.easyappsdevelopment.easynoteskmp.presentation.theme.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onPrimaryContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onPrimaryContainerLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onPrimaryDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onPrimaryLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSecondaryContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSecondaryContainerLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSecondaryDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSurfaceDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.onSurfaceLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.outlineDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.outlineLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.outlineVariantLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryContainerLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.primaryLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.secondaryContainerLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.secondaryDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceContainerDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceContainerHighLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceDark
import com.easyappsdevelopment.easynoteskmp.presentation.theme.surfaceLight
import com.easyappsdevelopment.easynoteskmp.presentation.theme.tertiaryContainerDark
import com.easyappsdevelopment.easynoteskmp.Utils.ThemeValue
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode

object AppThemeProvider {
    private val lightColorScheme = AppColorScheme(
        screenBackground = surfaceLight,
        noteBackground = surfaceContainerHighLight,
        noteTitle = primaryLight,
        noteBody = onSecondaryContainerLight,
        noteHintText = outlineLight,
        noteDate = onSurfaceLight,
        icons = primaryLight,
        popupBackground = primaryContainerLight,
        popupText = onPrimaryContainerLight,
        fabButton = primaryLight,
        fabText = onPrimaryLight,
        searchBarBackground = primaryContainerLight,
        searchBarHintText = outlineVariantLight,
        searchBarText = onPrimaryContainerLight,
        noteBorderHighlighted = onSecondaryContainerLight,
        noteBackgroundHighlighted = secondaryContainerLight
    )

    private val darkColorScheme = AppColorScheme(
        screenBackground = surfaceDark,
        noteBackground = surfaceContainerDark,
        noteTitle = primaryDark,
        noteBody = onSecondaryContainerDark,
        noteHintText = outlineDark,
        noteDate = onSurfaceDark,
        icons = primaryDark,
        popupBackground = primaryContainerDark,
        popupText = onPrimaryContainerDark,
        fabButton = primaryDark,
        fabText = onPrimaryDark,
        searchBarBackground = onSecondaryDark,
        searchBarHintText = outlineLight,
        searchBarText = secondaryDark,
        noteBorderHighlighted = Color.Yellow,
        noteBackgroundHighlighted = tertiaryContainerDark
    )

    @Composable
    fun getAppColorScheme(themeValue: ThemeMode): AppColorScheme {
        val isDark = isSystemInDarkTheme()
        return when(themeValue){
            ThemeMode.LIGHT -> lightColorScheme
            ThemeMode.DARK -> darkColorScheme
            else -> if(isDark) darkColorScheme else lightColorScheme
        }
    }
}