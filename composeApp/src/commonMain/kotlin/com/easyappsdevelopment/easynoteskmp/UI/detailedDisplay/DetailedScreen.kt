package com.easyappsdevelopment.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import easynoteskmp.composeapp.generated.resources.snackbar_exception_text
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.easyappsdevelopment.easynoteskmp.ExceptionHandler.ExceptionHandler
import com.easyappsdevelopment.easynoteskmp.Objects.NoteForDisplay
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import org.jetbrains.compose.resources.stringResource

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

    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()

    val note: NoteForDisplay? = detailedViewModel.currentNoteSelected.note

    val noteSaved = detailedViewModel.isNoteSaved
    val noteDeleted = detailedViewModel.isNoteDeleted

    if(noteSaved || noteDeleted){
        println("navToHome")
        detailedViewModel.resetNavigationVariables()
        navToHome()
    }

    val exceptionHandler = ExceptionHandler.getInstance()
    exceptionHandler.isDetailedScreenOpen = true
    val exceptionEvent = exceptionHandler.exceptionEvent

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var exceptionSnackBarVisible by remember { mutableStateOf(false) }
    val snackbarExceptionText = stringResource(Res.string.snackbar_exception_text)
    if(exceptionEvent && note==null && !exceptionSnackBarVisible){
        scope.launch {
            delay(300)
            exceptionSnackBarVisible = true
            val result = snackbarHostState.showSnackbar(
                message = snackbarExceptionText,
                duration = SnackbarDuration.Short
            )
            when(result) {
                SnackbarResult.Dismissed -> {
                    exceptionSnackBarVisible = false
                    if(exceptionHandler.isDetailedScreenOpen) navToHome()
                }
                SnackbarResult.ActionPerformed -> {
                    exceptionSnackBarVisible = false
                    if(exceptionHandler.isDetailedScreenOpen) navToHome()
                }
            }
        }
    }

    Scaffold(
        topBar = { } ,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState)  },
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
                    Spacer(modifier = Modifier.padding(4.dp))
                    DetailedBody(note, detailedViewModel, colorFactory, Modifier.weight(1f))
                    DetailedBottom(note.creationDate, detailedViewModel, colorFactory)
                }
            }
        }
    )
}
