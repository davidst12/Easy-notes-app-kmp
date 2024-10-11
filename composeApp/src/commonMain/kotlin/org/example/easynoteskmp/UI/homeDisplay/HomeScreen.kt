package org.example.easynoteskmp.UI.homeDisplay

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.init_icon_playstore
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.Theme.getColorScheme
import org.example.easynoteskmp.UI.initialLoadingDisplay.InitialLoadingScreen
import org.jetbrains.compose.resources.imageResource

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

    val perfsHandler = PreferencesHandler.getInstance()
    val colorFactory = getColorScheme(perfsHandler.getTheme())
    val everythingLoaded = perfsHandler.initialDataBaseEvent
    val everythingLoadedEvent = viewModel.initLoading
    if(everythingLoaded) viewModel.startMainScreen()

    println("HomeScreen created -> pref theme: "+perfsHandler.getTheme())

    if(everythingLoadedEvent){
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
                    HomeHeader(viewModel, colorFactory)
                    Divider(
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp),
                        color = colorFactory.noteBackground)
                    HomeBody(navToDetailedNote, viewModel, colorFactory)
                }
            }
        )
    }else{
        InitialLoadingScreen()
    }

}