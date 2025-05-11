package com.easyappsdevelopment.easynoteskmp

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview

import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import com.easyappsdevelopment.easynoteskmp.UI.Navigation
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler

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