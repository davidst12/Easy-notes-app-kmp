package org.example.easynoteskmp.UI.dialogs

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
import easynoteskmp.composeapp.generated.resources.dialog_order_newest_first_option
import easynoteskmp.composeapp.generated.resources.dialog_order_newest_last_option
import easynoteskmp.composeapp.generated.resources.dialog_order_priority_first_option
import easynoteskmp.composeapp.generated.resources.dialog_order_priority_last_option
import easynoteskmp.composeapp.generated.resources.dialog_order_title
import easynoteskmp.composeapp.generated.resources.dialog_priority_high_option
import easynoteskmp.composeapp.generated.resources.dialog_theme_light_option
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.Theme.getColorScheme
import org.example.easynoteskmp.Utils.OrderValues
import org.jetbrains.compose.resources.stringResource

@Composable
fun orderDialog(
    closeDialog: () -> Unit,
    updateOrder: (updateOrder: OrderValues) -> Unit,
){
    println("PriorityDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getTheme()
    val colorFactory = getColorScheme(appTheme)
    val currentOrder = perfsHandler.getNoteOrder()

    var selectedOption by remember { mutableStateOf(currentOrder) }

    val priorityListText = listOf(
        stringResource(Res.string.dialog_order_newest_first_option),
        stringResource(Res.string.dialog_order_newest_last_option),
        stringResource(Res.string.dialog_order_priority_first_option),
        stringResource(Res.string.dialog_order_priority_last_option))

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
                    text = stringResource(Res.string.dialog_order_title),
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )
                priorityListText.forEachIndexed() { i, text ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedOption == OrderValues.entries[i]),
                            onClick = {
                                selectedOption = OrderValues.entries[i]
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
                                    selectedOption = OrderValues.entries[i]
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
                                println("Selected order = "+selectedOption.name)
                                perfsHandler.saveNotesOrder(selectedOption)
                                updateOrder(selectedOption)
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}