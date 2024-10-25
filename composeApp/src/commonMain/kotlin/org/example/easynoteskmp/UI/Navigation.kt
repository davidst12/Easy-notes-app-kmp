package org.example.easynoteskmp.UI

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.UI.detailedDisplay.DetailedScreen
import org.example.easynoteskmp.UI.homeDisplay.HomeScreen
import org.example.easynoteskmp.UI.splashScreen.SplashScreenForIos
import org.example.easynoteskmp.isIosSystem

@Composable
fun Navigation(viewModel: NoteViewModel,
               detailedViewModel: NoteDetailedViewModel,
){

    val navController: NavHostController = rememberNavController()

    val initialDestination = /*if(isIosSystem()) "splashScreen" else*/ "homeScreen"

    NavHost(
        navController = navController,
        startDestination = initialDestination,
        modifier = Modifier
            .fillMaxSize(),
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(500)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(500)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(500)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(500)
            )
        }
    ) {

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

        composable("splashScreen"){
            SplashScreenForIos(
                true,
                navToHomeScreen = {
                    navController.navigate("homeScreen")
                },
                viewModel,
            )
        }
    }
}