package org.example.easynoteskmp.UI.homeDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarDuration
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.app_name
import easynoteskmp.composeapp.generated.resources.snackbar_deleted_action_text
import easynoteskmp.composeapp.generated.resources.snackbar_deleted_title_text
import easynoteskmp.composeapp.generated.resources.snackbar_exception_text
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.example.easynoteskmp.ExceptionHandler.ExceptionHandler
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.UI.homeDisplay.homeBody.HomeBody
import org.example.easynoteskmp.UI.homeDisplay.homeHeader.HomeHeader
import org.example.easynoteskmp.UI.initialLoadingDisplay.InitialLoadingScreen
import org.example.easynoteskmp.UI.splashScreen.SplashScreenForIos
import org.example.easynoteskmp.isIosSystem
import org.jetbrains.compose.resources.stringResource

@Composable
fun HomeScreen(
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    detailedViewModel: NoteDetailedViewModel,
){

    println("HomeScreen created")

    LaunchedEffect(true){
        println("HomeScreen bbb - LaunchEffect")
        detailedViewModel.saveNote()
        detailedViewModel.resetNavigationVariables()
    }

    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()
    val preferencesHandlerIsReady = preferencesHandler.initialDataBaseEvent
    val viewModelIsReady = viewModel.initialListEvent

    val exceptionHandler = ExceptionHandler.getInstance()
    exceptionHandler.isDetailedScreenOpen = false
    val exceptionEvent = exceptionHandler.exceptionEvent

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val snackbarText = stringResource(Res.string.snackbar_deleted_title_text)
    val snackbarActionText = stringResource(Res.string.snackbar_deleted_action_text)
    val noteHasBeenDeleted = {
        scope.launch {
            val result = snackbarHostState.showSnackbar(
                message = snackbarText,
                actionLabel = snackbarActionText,
                duration = SnackbarDuration.Short
            )
            when(result) {
                SnackbarResult.Dismissed -> {
                    viewModel.resetCachedNote()
                    detailedViewModel.resetCachedNote()
                }
                SnackbarResult.ActionPerformed -> {
                    viewModel.undoDeleteAction()
                    detailedViewModel.undoDeleteAction()
                    viewModel.resetCachedNote()
                    detailedViewModel.resetCachedNote()
                }
            }
        }
    }
    var exceptionSnackBarVisible by remember { mutableStateOf(false) }
    if(exceptionEvent && !exceptionSnackBarVisible){
        exceptionSnackBarVisible = true
        val snackbarExceptionText = stringResource(Res.string.snackbar_exception_text)
            scope.launch {
            delay(300)
            val result = snackbarHostState.showSnackbar(
                message = snackbarExceptionText,
                duration = SnackbarDuration.Short
            )
            when(result) {
                SnackbarResult.Dismissed -> {
                    exceptionSnackBarVisible = false
                }
                SnackbarResult.ActionPerformed -> {
                    exceptionSnackBarVisible = false
                }
            }
        }
    }

    val noteJustDeletedFromHomeScreen = viewModel.noteJustDeleted
    val noteJustDeletedFromDetailedScreen = detailedViewModel.noteJustDeleted

    if((noteJustDeletedFromHomeScreen || noteJustDeletedFromDetailedScreen) &&
        (!exceptionSnackBarVisible || !exceptionEvent)){
        println("QQQQQQQQQQQQQQ: $noteJustDeletedFromHomeScreen , $noteJustDeletedFromDetailedScreen")
        noteHasBeenDeleted()
        viewModel.resetDeletedNoteAction()
        detailedViewModel.resetDeletedNoteAction()
    }

    Scaffold(
        topBar = { } ,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState)  },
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

    if(isIosSystem()){
        val isVisible = remember { mutableStateOf(true) }
        if(preferencesHandlerIsReady && viewModelIsReady){
            isVisible.value = false
        }

        SplashScreenForIos(
            isVisible.value,
            {},
            viewModel
        )
    }
}