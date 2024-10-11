package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import easynoteskmp.composeapp.generated.resources.palette_icon
import easynoteskmp.composeapp.generated.resources.priority_high
import org.example.easynoteskmp.Database.NoteForDisplay
import org.example.easynoteskmp.Logic.NoteDetailedViewModel
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme
import org.example.easynoteskmp.UI.homeDisplay.dialogs.noteItemColorsDialog
import org.example.easynoteskmp.UI.homeDisplay.dialogs.priorityDialog
import org.jetbrains.compose.resources.vectorResource

@Composable
fun DetailedScreen(
    navToHome : () -> Unit,
    noteId: Int,
    detailedViewModel: NoteDetailedViewModel,
){

    var showQuickSettings by remember { mutableStateOf(true) }

    println("DetailedScreen created")

    LaunchedEffect(true){
        println("Launched effect")
        detailedViewModel.getCurrentNode(noteId)
    }

    val perfsHandler = PreferencesHandler.getInstance()
    val colorFactory = getColorScheme(perfsHandler.getCurrentTheme())

    val note: NoteForDisplay? = detailedViewModel.currentNoteSelected.note
    println("DetailedScreen: note title: " + note?.title)

    val noteSaved = detailedViewModel.isNoteSaved
    val noteDeleted = detailedViewModel.isNoteDeleted

    if(noteSaved || noteDeleted){
        println("navToHome")
        detailedViewModel.resetNavigationVariables()
        navToHome()
    }

    Scaffold(
        topBar = { } ,
        floatingActionButton = {
            DetailedFloatingButton(navToHome, detailedViewModel, colorFactory)
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorFactory.screenBackground),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                if(note != null) {
                    DetailedHeader(navToHome, note.modificationDate, detailedViewModel, colorFactory)
                    DetailedBody(note, detailedViewModel, colorFactory)
                    DetailedBottom(note.creationDate, detailedViewModel, colorFactory)
                }
            }
            if(showQuickSettings) noteSettingsView(colorFactory) {showQuickSettings = false}
                else hidedNoteSettingsView(colorFactory) {showQuickSettings = true}
        }
    )
}

@Composable
fun hidedNoteSettingsView(
    colorFactory: ColorScheme,
    showQuickSettings: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .padding(8.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Column(
            modifier = Modifier
                .wrapContentSize()
                .background(Color.Transparent)
        ) {
            Card(
                modifier = Modifier.wrapContentSize(),
                elevation = 16.dp,
                shape = RoundedCornerShape(35.dp),
                contentColor = Color.Transparent
            ) {
                Column(
                    modifier = Modifier
                        .wrapContentSize()
                        .clip(RoundedCornerShape(35.dp))
                        .background(colorFactory.noteBackground)
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Text(
                            text = "<",
                            fontSize = 40.sp,
                            modifier = Modifier
                                .clickable {
                                    showQuickSettings()
                                },
                            color = colorFactory.icons,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun noteSettingsView(
    colorFactory: ColorScheme,
    hideQuickSettings: () -> Unit,
){

    var notePaletteMenuVisible by remember { mutableStateOf(false) }
    var priorityMenuVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .padding(8.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Column(
            modifier = Modifier
                .wrapContentSize()
                .background(Color.Transparent)
        ) {
            Spacer(modifier = Modifier.padding(top = 100.dp))
            Card(
                modifier = Modifier.wrapContentSize(),
                elevation = 16.dp,
                shape = RoundedCornerShape(35.dp),
                contentColor = Color.Transparent
            ) {
                Column(
                    modifier = Modifier
                        .wrapContentSize()
                        .clip(RoundedCornerShape(35.dp))
                        .background(colorFactory.noteBackground)
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Text(
                            text = ">",
                            fontSize = 40.sp,
                            modifier = Modifier
                                .clickable {
                                    hideQuickSettings()
                                },
                            color = colorFactory.icons,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    Spacer(modifier = Modifier.padding(8.dp))
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = vectorResource(Res.drawable.palette_icon),
                            "",
                            modifier = Modifier
                                .size(40.dp)
                                .clickable {
                                    notePaletteMenuVisible = true
                                },
                            tint = colorFactory.icons,
                        )
                    }
                    Spacer(modifier = Modifier.padding(12.dp))
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = vectorResource(Res.drawable.keep_icon),
                            "",
                            modifier = Modifier
                                .size(40.dp)
                                .clickable {
                                    notePaletteMenuVisible = true
                                }
                                .rotate(45.0f),
                            tint = colorFactory.icons,
                        )
                    }
                    Spacer(modifier = Modifier.padding(12.dp))
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = vectorResource(Res.drawable.priority_high),
                            "",
                            modifier = Modifier
                                .size(40.dp)
                                .clickable {
                                    notePaletteMenuVisible = true
                                },
                            tint = colorFactory.icons,
                        )
                    }
                    Spacer(modifier = Modifier.padding(12.dp))
                    Box(
                        modifier = Modifier
                            .wrapContentSize()
                            .clip(shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            "",
                            modifier = Modifier
                                .size(40.dp)
                                .clickable {
                                    notePaletteMenuVisible = true
                                },
                            tint = colorFactory.icons,
                        )
                    }
                }
            }
        }
    }

    if(notePaletteMenuVisible){
        /*noteItemColorsDialog(
            { notePaletteMenuVisible = false
                viewModel.clearHighlightedList()},
            viewModel
        )*/
    }
    if(priorityMenuVisible){
        /*priorityDialog(
            {priorityMenuVisible = false
                viewModel.clearHighlightedList()},
            {prioritySelected: Int -> viewModel.updateHighlightedNotePriority(prioritySelected)
                viewModel.clearHighlightedList()},
            viewModel.noteIdHighlighted.first().priority
        )*/
    }
}

