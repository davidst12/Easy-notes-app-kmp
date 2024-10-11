package org.example.easynoteskmp.UI.homeDisplay

import androidx.compose.animation.fadeOut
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.init_icon_playstore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.example.easynoteskmp.Logic.NoteDetailedViewModel
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.vectorResource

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
    val colorFactory = getColorScheme(perfsHandler.getCurrentTheme())
    val everythingLoaded = perfsHandler.dataBaseEvent
    val everythingLoadedEvent = viewModel.initLoading
    if(everythingLoaded) viewModel.startMainScreen()

    println("HomeScreen created -> pref theme: "+perfsHandler.getCurrentTheme())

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0XFF112158)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                imageResource(Res.drawable.init_icon_playstore),
                "",
                modifier = Modifier.size(260.dp)
            )
            Spacer(modifier = Modifier.padding(60.dp))
            CircularProgressIndicator(
                modifier = Modifier
                    .width(42.dp),
                color = Color.White,
                strokeWidth = 6.dp,
                strokeCap = StrokeCap.Round
            )
        }
    }

}