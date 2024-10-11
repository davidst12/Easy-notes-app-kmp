package org.example.easynoteskmp.UI

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import onPrimaryContainerDark
import onPrimaryContainerLight
import onPrimaryDark
import onPrimaryLight
import onSecondaryContainerDark
import onSecondaryContainerLight
import onSecondaryDark
import onSurfaceDark
import onSurfaceLight
import org.example.easynoteskmp.UI.homeDisplay.dialogs.ThemeValue
import outlineDark
import outlineLight
import outlineVariantLight
import primaryContainerDark
import primaryContainerLight
import primaryDark
import primaryLight
import secondaryContainerLight
import secondaryDark
import surfaceContainerDark
import surfaceContainerHighLight
import surfaceDark
import surfaceLight
import tertiaryContainerDark

open class ColorScheme(
    val screenBackground: Color,
    val noteBackground: Color,
    val noteTitle: Color,
    val noteBody: Color,
    val noteHintText: Color,
    val noteDate: Color,
    val icons: Color,
    val popupBackground: Color,
    val popupText: Color,
    val fabButton: Color,
    val fabText: Color,
    val searchBarBackground: Color,
    val searchBarHintText: Color,
    val searchBarText: Color,
    val noteBorderHighlighted: Color,
    val noteBackgroundHighlighted: Color
)

val lightColorScheme = ColorScheme(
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

val darkColorScheme = ColorScheme(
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
fun getColorScheme(themeValue: ThemeValue): ColorScheme{
    val isDark = isSystemInDarkTheme()
    return when(themeValue){
        ThemeValue.LIGHT -> lightColorScheme
        ThemeValue.DARK -> darkColorScheme
        else -> if(isDark) darkColorScheme else lightColorScheme
    }
}

