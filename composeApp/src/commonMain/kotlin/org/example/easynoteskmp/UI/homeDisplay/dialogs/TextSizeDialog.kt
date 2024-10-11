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
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme

enum class TextSizeValue {SMALL, MEDIUM, LARGE}

@Composable
fun fontSizeDialog(
    closeDialog: () -> Unit,
){
    println("FontSizeDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val colorFactory = getColorScheme(perfsHandler.getCurrentTheme())

    var event = perfsHandler.temporaryFontSizeValueChangeEvent
    var selectedOption = perfsHandler.getCurrentTemporaryFontSize()
    println("FontSizeDialog created: "+selectedOption.name)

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
                    text = "Choose font size",
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )
                TextSizeValue.entries.forEach { it ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedOption == it),
                            onClick = {
                                selectedOption = it
                                perfsHandler.updateTemporaryFontSizeSelected(selectedOption)
                            },
                            colors = RadioButtonDefaults.colors(
                                unselectedColor = colorFactory.icons,
                                selectedColor = colorFactory.icons
                            )
                        )
                        Text(
                            text = when(it){
                                TextSizeValue.SMALL -> "Small"
                                TextSizeValue.MEDIUM -> "Medium"
                                else -> "Large"
                            },
                            fontSize = 16.sp,
                            color = colorFactory.popupText,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    selectedOption = it
                                    perfsHandler.updateTemporaryFontSizeSelected(selectedOption)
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
                                perfsHandler.resetTemporaryFontSizeValue()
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
                                perfsHandler.saveFontSize()
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}