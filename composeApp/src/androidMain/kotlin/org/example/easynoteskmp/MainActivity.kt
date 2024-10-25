package org.example.easynoteskmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel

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
        var a = false

        /*runBlocking {
            launch(Dispatchers.IO) {
                delay(5000)
                a = true
            }
        }*/

        installSplashScreen().apply {
            setKeepOnScreenCondition {
                !(prefHandler.initialDataBaseEvent && homeViewModel.initialListEvent)
                //!a
            }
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