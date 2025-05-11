package com.easyappsdevelopment.easynoteskmp.UI.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.dialog_accept
import easynoteskmp.composeapp.generated.resources.dialog_cancel
import easynoteskmp.composeapp.generated.resources.dialog_note_color_title
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.Theme.getColorScheme
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme1Dark
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme1Light
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme2Dark
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme2Light
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme3Dark
import com.easyappsdevelopment.easynoteskmp.Theme.noteTheme3Light
import com.easyappsdevelopment.easynoteskmp.Theme.noteThemeDefaultDark
import com.easyappsdevelopment.easynoteskmp.Theme.noteThemeDefaultLight
import com.easyappsdevelopment.easynoteskmp.Utils.ThemeValue
import org.jetbrains.compose.resources.stringResource

@Composable
fun noteItemColorsDialog(
    closeDialog: () -> Unit,
    viewModel: NoteViewModel
){
    println("ThemeDialog created")
    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getTheme()
    val colorFactory = getColorScheme(appTheme)
    val currentNoteTheme = viewModel.noteIdHighlighted.first().noteTheme

    var selectedOption by remember { mutableStateOf(currentNoteTheme) }

    val darkThemeList = listOf(noteThemeDefaultDark, noteTheme1Dark, noteTheme2Dark, noteTheme3Dark)
    val lightThemeList = listOf(noteThemeDefaultLight, noteTheme1Light, noteTheme2Light, noteTheme3Light)

    val noteThemesList = when(appTheme){
        ThemeValue.LIGHT -> lightThemeList
        ThemeValue.DARK -> darkThemeList
        else -> if(isSystemInDarkTheme()) darkThemeList else lightThemeList
    }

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
                    text = stringResource(Res.string.dialog_note_color_title),
                    fontSize = 24.sp,
                    color = colorFactory.popupText,
                    modifier = Modifier
                        .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(top = 8.dp)
                ) {
                    noteThemesList.forEachIndexed { i , noteTheme ->
                        Column(
                            modifier = Modifier
                                .wrapContentSize(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ){
                            Box(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(64.dp)
                                    .clip(shape = CircleShape)
                                    /*.border(
                                        width = 2.dp,
                                        color = noteTheme.backgroundColor,
                                        shape = CircleShape
                                    )*/
                                    .background(colorFactory.icons),
                                contentAlignment = Alignment.Center
                            ) {
                                Card(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(shape = CircleShape)
                                        .clickable {
                                            selectedOption = i
                                        },
                                    elevation = 16.dp,
                                    backgroundColor = noteTheme.backgroundColor
                                ) {}
                            }
                            Spacer(modifier = Modifier.padding(4.dp))
                            if(i == selectedOption){
                                Divider(
                                    modifier = Modifier
                                        .width(54.dp)
                                        .height(2.dp),
                                    color = colorFactory.icons)
                            }
                        }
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
                                viewModel.updateHighlightedNoteTheme(selectedOption)
                                closeDialog()
                            }
                    )
                }
            }
        }

    }
}