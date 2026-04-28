package com.easyappsdevelopment.easynoteskmp

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview

import com.easyappsdevelopment.easynoteskmp.presentation.navigation.AppNavigation
import org.koin.compose.KoinContext

@Composable
@Preview
fun App() {
    KoinContext {
        MaterialTheme {
            AppNavigation()
        }
    }
}
