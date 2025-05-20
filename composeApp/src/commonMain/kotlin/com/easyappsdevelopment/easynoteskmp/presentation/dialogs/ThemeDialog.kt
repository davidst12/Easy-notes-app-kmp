package com.easyappsdevelopment.easynoteskmp.presentation.dialogs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.dialog_accept
import easynoteskmp.composeapp.generated.resources.dialog_cancel
import easynoteskmp.composeapp.generated.resources.dialog_theme_dark_option
import easynoteskmp.composeapp.generated.resources.dialog_theme_light_option
import easynoteskmp.composeapp.generated.resources.dialog_theme_system_option
import easynoteskmp.composeapp.generated.resources.dialog_theme_title
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import org.jetbrains.compose.resources.stringResource


@Composable
fun ThemeDialog(
    currentAppTheme : ThemeMode,
    onAccept: (ThemeMode) -> Unit,
    closeDialog: () -> Unit,
    colorScheme: AppColorScheme
){
    var currentThemeSelected by remember { mutableStateOf(currentAppTheme) }

    Dialog(onDismissRequest = {
        closeDialog()
    })
    {
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = 8.dp,
            backgroundColor = colorScheme.popupBackground,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
        ) {
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .padding(15.dp)
            ) {
                Text(
                    text = stringResource(Res.string.dialog_theme_title),
                    fontSize = 24.sp,
                    color = colorScheme.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )

                ThemeMode.entries.forEach { it ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (currentThemeSelected == it),
                            onClick = { currentThemeSelected = it },
                            colors = RadioButtonDefaults.colors(
                                unselectedColor = colorScheme.icons,
                                selectedColor = colorScheme.icons
                            )
                        )
                        Text(
                            text = when(it){
                                ThemeMode.LIGHT -> stringResource(Res.string.dialog_theme_light_option)
                                ThemeMode.DARK -> stringResource(Res.string.dialog_theme_dark_option)
                                else -> stringResource(Res.string.dialog_theme_system_option)
                            },
                            fontSize = 16.sp,
                            color = colorScheme.popupText,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable { currentThemeSelected = it },
                        )
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ){
                    Text(
                        text = stringResource(Res.string.dialog_cancel),
                        fontSize = 16.sp,
                        color = colorScheme.icons,
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .clickable {
                                closeDialog()
                            }
                    )
                    Text(
                        text = stringResource(Res.string.dialog_accept),
                        fontSize = 16.sp,
                        color = colorScheme.icons,
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                end = 8.dp,
                                bottom = 8.dp,
                                top = 8.dp
                            )
                            .clickable {
                                onAccept(currentThemeSelected)
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}