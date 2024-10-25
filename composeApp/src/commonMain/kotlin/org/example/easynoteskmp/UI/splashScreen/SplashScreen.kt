package org.example.easynoteskmp.UI.splashScreen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.init_icon_playstore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.jetbrains.compose.resources.imageResource

@Composable
fun SplashScreenForIos(
    isVisible: Boolean,
    navToHomeScreen : () -> Unit,
    viewModel: NoteViewModel,
){

    val preferencesHandler = PreferencesHandler.getInstance()
    val preferencesHandlerIsReady = preferencesHandler.initialDataBaseEvent
    val viewModelIsReady = viewModel.initialListEvent

    /*val scope = rememberCoroutineScope()
    val test = remember { mutableStateOf(false) }
    scope.launch {
        delay(3000)
        test.value = true
    }

    if(preferencesHandlerIsReady && viewModelIsReady && test.value) {
        navToHomeScreen()
    }*/

    AnimatedVisibility(
        visible = isVisible,
        exit = fadeOut(animationSpec = tween(durationMillis = 700))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF202020)),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .wrapContentSize(),
                backgroundColor = Color(0xFF112158),
                shape = CircleShape,
                elevation = 28.dp
            ){
                Image(
                    imageResource(Res.drawable.init_icon_playstore),
                    "",
                    modifier = Modifier.padding(20.dp)
                )
            }
        }
    }
}