package org.example.easynoteskmp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.lifecycle.viewmodel.compose.viewModel
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.ic_launcher_round
import easynoteskmp.composeapp.generated.resources.init_icon_playstore
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.ui.tooling.preview.Preview

import org.example.easynoteskmp.Database.NoteDao
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.UI.Navigation
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.vectorResource

@Composable
@Preview
fun App(
    homeViewmodel: NoteViewModel,
    detailedViewModel: NoteDetailedViewModel,
) {
    MaterialTheme {
        val prefHandler = PreferencesHandler.getInstance()
        val event = prefHandler.preferencesChangeEvent

        Navigation(homeViewmodel, detailedViewModel)

    }
}

expect fun isIosSystem(): Boolean