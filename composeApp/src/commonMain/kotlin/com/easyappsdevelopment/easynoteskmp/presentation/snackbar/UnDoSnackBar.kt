package com.easyappsdevelopment.easynoteskmp.presentation.snackbar

import androidx.compose.material.SnackbarDuration
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.SnackbarResult
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.snackbar_deleted_action_text
import easynoteskmp.composeapp.generated.resources.snackbar_deleted_title_text
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

fun UnDoSnackBar(
    coroutineScope: CoroutineScope,
    snackBarHostState: SnackbarHostState,
    onAction: (Boolean) -> Unit
) {
    coroutineScope.launch {
        val result = snackBarHostState.showSnackbar(
            message = getString(Res.string.snackbar_deleted_title_text),
            actionLabel = getString(Res.string.snackbar_deleted_action_text),
            duration = SnackbarDuration.Short
        )
        when(result) {
            SnackbarResult.Dismissed -> {
                onAction(false)
            }
            SnackbarResult.ActionPerformed -> {
                onAction(true)
            }
        }
    }
}