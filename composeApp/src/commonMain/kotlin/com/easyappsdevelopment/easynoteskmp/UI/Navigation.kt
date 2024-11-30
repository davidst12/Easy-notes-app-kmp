package com.easyappsdevelopment.easynoteskmp.UI

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import com.easyappsdevelopment.easynoteskmp.UI.detailedDisplay.DetailedScreen
import com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.HomeScreen
import com.easyappsdevelopment.easynoteskmp.UI.splashScreen.SplashScreenForIos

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
                noteId ?: 0,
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