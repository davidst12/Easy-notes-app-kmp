package com.easyappsdevelopment.easynoteskmp

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview

import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.presentation.navigation.AppNavigation

@Composable
@Preview
fun App() {
    MaterialTheme {
        AppNavigation()
    }
}

//expect fun isIosSystem(): Boolean