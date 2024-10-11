package org.example.easynoteskmp.UI.homeDisplay.dialogs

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme


enum class ThemeValue {DARK, LIGHT, SYSTEM}

@Composable
fun themeDialog(
    closeDialog: () -> Unit,
    colorFactory: ColorScheme
){
    println("ThemeDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val event = perfsHandler.temporaryThemeValueChangeEvent
    val colorFactory = getColorScheme(perfsHandler.getCurrentTheme())

    var selectedOption = perfsHandler.getCurrentTemporaryTheme()
    println("themeDialog -> pref theme: "+perfsHandler.getCurrentTemporaryTheme())
    println("themeDialog2 -> pref theme: "+selectedOption)

    Dialog(onDismissRequest = {
        closeDialog()
    })
    {
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = 8.dp,
            backgroundColor = colorFactory.popupBackground,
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
                    text = "Choose theme",
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )
                ThemeValue.entries.forEach { it ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedOption == it),
                            onClick = {
                                selectedOption = it
                                perfsHandler.updateTemporaryThemeSelected(selectedOption)
                                      },
                            colors = RadioButtonDefaults.colors(
                                unselectedColor = colorFactory.icons,
                                selectedColor = colorFactory.icons
                            )
                        )
                        Text(
                            text = when(it){
                                ThemeValue.LIGHT -> "Light"
                                ThemeValue.DARK -> "Dark"
                                else -> "System theme"
                            },
                            fontSize = 16.sp,
                            color = colorFactory.popupText,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    selectedOption = it
                                    perfsHandler.updateTemporaryThemeSelected(selectedOption)
                                           },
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
                        text = "Cancel",
                        fontSize = 16.sp,
                        color = colorFactory.icons,
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .clickable {
                                perfsHandler.resetTemporaryThemeValue()
                                closeDialog()
                            }
                    )
                    Text(
                        text = "Accept",
                        fontSize = 16.sp,
                        color = colorFactory.icons,
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                end = 8.dp,
                                bottom = 8.dp,
                                top = 8.dp
                            )
                            .clickable {
                                perfsHandler.saveTheme()
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}