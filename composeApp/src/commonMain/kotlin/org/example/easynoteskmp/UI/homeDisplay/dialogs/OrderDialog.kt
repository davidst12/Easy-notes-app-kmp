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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme

@Composable
fun orderDialog(
    closeDialog: () -> Unit,
    updateOrder: (updateOrder: NoteViewModel.OrderValues) -> Unit,
){
    println("PriorityDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getCurrentTheme()
    val colorFactory = getColorScheme(appTheme)
    val currentOrder = perfsHandler.getNoteOrder()

    var selectedOption by remember { mutableStateOf(currentOrder) }

    val priorityListText = listOf("Newest first", "Newest last", "High priority first", "Low priority first")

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
                    text = "Choose order",
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )
                priorityListText.forEachIndexed() { i, text ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedOption == NoteViewModel.OrderValues.entries[i]),
                            onClick = {
                                selectedOption = NoteViewModel.OrderValues.entries[i]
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
                                    selectedOption = NoteViewModel.OrderValues.entries[i]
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