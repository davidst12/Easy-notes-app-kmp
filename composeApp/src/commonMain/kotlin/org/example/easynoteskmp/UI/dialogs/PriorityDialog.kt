package org.example.easynoteskmp.UI.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.dialog_accept
import easynoteskmp.composeapp.generated.resources.dialog_cancel
import easynoteskmp.composeapp.generated.resources.dialog_priority_high_option
import easynoteskmp.composeapp.generated.resources.dialog_priority_low_option
import easynoteskmp.composeapp.generated.resources.dialog_priority_m_high_option
import easynoteskmp.composeapp.generated.resources.dialog_priority_m_low_option
import easynoteskmp.composeapp.generated.resources.dialog_priority_title
import easynoteskmp.composeapp.generated.resources.dialog_theme_light_option
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.Theme.getColorScheme
import org.jetbrains.compose.resources.stringResource

@Composable
fun priorityDialog(
    closeDialog: () -> Unit,
    updatePriority: (prioritySelected: Int) -> Unit,
    currentPriority: Int
){
    println("PriorityDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getTheme()
    val colorFactory = getColorScheme(appTheme)

    var selectedOption by remember { mutableStateOf(3-currentPriority) }

    val priorityListText = listOf(
        stringResource(Res.string.dialog_priority_high_option),
        stringResource(Res.string.dialog_priority_m_high_option),
        stringResource(Res.string.dialog_priority_m_low_option),
        stringResource(Res.string.dialog_priority_low_option))

    val colorList = listOf(
        Color.Red,
        Color(0xFFFFA500),
        Color.Yellow,
        Color.Transparent,
    )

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
                    text = stringResource(Res.string.dialog_priority_title),
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )
                priorityListText.forEachIndexed() { i, text ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedOption == i),
                            onClick = {
                                selectedOption = i
                            },
                            colors = RadioButtonDefaults.colors(
                                unselectedColor = colorFactory.icons,
                                selectedColor = colorFactory.icons
                            )
                        )
                        Text(
                            text = text,
                            fontSize = 16.sp,
                            color = colorFactory.popupText,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    selectedOption = i
                                },
                        )
                        Spacer(
                            modifier = Modifier
                                .padding(4.dp)
                        )
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(shape = CircleShape)
                                .background(colorList[i])
                                .border(width = 2.dp, shape = CircleShape, color = colorFactory.icons)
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
                        color = colorFactory.icons,
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .clickable {
                                closeDialog()
                            }
                    )
                    Text(
                        text = stringResource(Res.string.dialog_accept),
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
                                updatePriority(3-selectedOption)
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}