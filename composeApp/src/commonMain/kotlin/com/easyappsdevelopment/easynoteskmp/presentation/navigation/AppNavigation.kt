package com.easyappsdevelopment.easynoteskmp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.note_detail.NoteDetailScreenRoot
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreen
import com.easyappsdevelopment.easynoteskmp.presentation.note_list.NoteListScreenRoot
import com.easyappsdevelopment.easynoteskmp.presentation.note_shared.NoteSharedViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
fun AppNavigation() {

    val navController: NavHostController = rememberNavController()
    val viewModel = koinViewModel<NoteSharedViewModel>()

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.NoteList.route,
        modifier = Modifier
    ) {
        // Lista de notas
        composable(ScreenRoutes.NoteList.route) {
            NoteListScreenRoot(
                viewModel = viewModel,
                navigateForward = { noteId ->
                    navController.navigate(ScreenRoutes.NoteDetail.createRoute(noteId))
                },
                preferences = UserPreferences()
            )
        }
        // Detalle de nota
        composable(
            route = ScreenRoutes.NoteDetail.route,
            arguments = listOf(navArgument("noteId") { type = NavType.LongType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: -1L

            NoteDetailScreenRoot(
                noteId = noteId,
                viewModel = viewModel,
                navigateBackward = {
                    navController.popBackStack()
                },
                preferences = UserPreferences()
            )
        }
    }

}