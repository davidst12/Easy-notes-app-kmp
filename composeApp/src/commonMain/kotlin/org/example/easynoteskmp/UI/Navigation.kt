package org.example.easynoteskmp.UI

import androidx.compose.runtime.Composable
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.Logic.NoteDetailedViewModel
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.detailedDisplay.DetailedScreen
import org.example.easynoteskmp.UI.homeDisplay.HomeScreen

@Composable
fun Navigation(viewModel: NoteViewModel,
               detailedViewModel: NoteDetailedViewModel,
){

    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = "homeScreen") {

        composable("homeScreen"){
            HomeScreen(
                navToDetailedNote = { noteId ->
                    navController.navigate("detailedScreen/${noteId}")
                },
                viewModel,
                detailedViewModel,
            )
        }

        composable(
            route = "detailedScreen/{noteId}",
            arguments = listOf(navArgument("noteId") {type = NavType.IntType})
        ){ nav ->
            val noteId = nav.arguments?.getInt("noteId")
            DetailedScreen(
                navToHome = {
                    navController.popBackStack()
                },
                noteId!!,
                detailedViewModel,
            )
        }

    }
}