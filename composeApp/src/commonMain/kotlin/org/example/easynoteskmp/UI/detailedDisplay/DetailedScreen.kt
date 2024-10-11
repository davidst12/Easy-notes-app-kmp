package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import org.example.easynoteskmp.Objects.NoteForDisplay
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.Theme.getColorScheme

@Composable
fun DetailedScreen(
    navToHome : () -> Unit,
    noteId: Int,
    detailedViewModel: NoteDetailedViewModel,
){
    println("DetailedScreen created")

    LaunchedEffect(true){
        println("Launched effect")
        detailedViewModel.getCurrentNode(noteId)
    }

    val perfsHandler = PreferencesHandler.getInstance()
    val colorFactory = getColorScheme(perfsHandler.getTheme())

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
        }
    )
}
