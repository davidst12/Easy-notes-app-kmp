package org.example.easynoteskmp.UI.homeDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.UI.homeDisplay.homeBody.HomeBody
import org.example.easynoteskmp.UI.homeDisplay.homeHeader.HomeHeader
import org.example.easynoteskmp.UI.initialLoadingDisplay.InitialLoadingScreen

@Composable
fun HomeScreen(
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    detailedViewModel: NoteDetailedViewModel,
){

    println("HomeScreen created")

    LaunchedEffect(true){
        println("HomeScreen - LaunchEffect")
        detailedViewModel.saveNote()
        detailedViewModel.resetNavigationVariables()
    }

    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()
    val everythingLoaded = preferencesHandler.initialDataBaseEvent

    Scaffold(
        topBar = { } ,
        floatingActionButton = {
            HomeFloatingButton(navToDetailedNote, viewModel, colorFactory)
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorFactory.screenBackground)
            ) {
                HomeHeader(viewModel)
                Divider(
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp),
                    color = colorFactory.noteBackground)
                HomeBody(navToDetailedNote, viewModel)
            }
        }
    )
}