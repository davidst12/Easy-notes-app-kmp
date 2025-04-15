package com.easyappsdevelopment.easynoteskmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.easyappsdevelopment.easynoteskmp.App
import com.easyappsdevelopment.easynoteskmp.Database.NotesRepository
import com.easyappsdevelopment.easynoteskmp.PreferencesDatastore.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = getDataBaseBuilder(this).build()
        val dao = db.notesDao()
        val repository = NotesRepository(dao)
        val homeViewModel = NoteViewModel(repository)
        val detailedViewModel = NoteDetailedViewModel(repository)

        val perfs = createDataStore(applicationContext)
        val prefHandler = PreferencesHandler.getInstance(perfs)

        try {
            installSplashScreen().apply {
                setKeepOnScreenCondition {
                    !(prefHandler.initialDataBaseEvent && homeViewModel.initialListEvent)
                }
            }
        } catch (e: Exception) {
            println("error: $e")
        }

        setContent {
            println("bbb starts: ${prefHandler.initialDataBaseEvent} and ${homeViewModel.initialListEvent}")
            App(
                homeViewModel,
                detailedViewModel
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    //App()
}

actual fun isIosSystem(): Boolean{
    return false
}