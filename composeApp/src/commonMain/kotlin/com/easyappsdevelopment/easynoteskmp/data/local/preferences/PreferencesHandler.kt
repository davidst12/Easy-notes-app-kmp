package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import com.easyappsdevelopment.easynoteskmp.Theme.getColorScheme
import com.easyappsdevelopment.easynoteskmp.UI.dialogs.TextSizeValue
import com.easyappsdevelopment.easynoteskmp.Utils.OrderValues
import com.easyappsdevelopment.easynoteskmp.Utils.ThemeValue
import kotlin.concurrent.Volatile

class PreferencesHandler(preferences: DataStore<Preferences>?) {

    companion object {
        @Volatile
        private var instance: PreferencesHandler? = null

        fun getInstance(preferences: DataStore<Preferences>? = null) =
            instance ?: PreferencesHandler(preferences).also { instance = it }
    }

    // Attributes
    private val pref: DataStore<Preferences>? = preferences

    var initialDataBaseEvent by mutableStateOf(false)
        private set

    var preferencesChangeEvent by mutableStateOf(false)
        private set

    private val scope = CoroutineScope(Job() + Dispatchers.Main)

    private var preferencesData: PreferencesData = PreferencesData(
        null,
        null,
        null,
        null)


    init {
        scope.launch {
            pref?.data?.map { dataStore ->
                PreferencesData(
                    theme = ThemeValue.entries[dataStore[intPreferencesKey("ThemeApp")] ?: 2],
                    fontSize = TextSizeValue.entries[dataStore[intPreferencesKey("FontSize")] ?: 1],
                    normalNotesGrid = dataStore[booleanPreferencesKey("ColumGrid")] ?: true,
                    notesOrganization = OrderValues.entries[dataStore[intPreferencesKey("NoteOrder2")] ?: 0]
                )
            }?.collect{
                preferencesData = it
                onPreferencesValuesChange()
                println("bbb collect -> ${preferencesData.theme}")
            }
        }
    }

    private fun onPreferencesValuesChange(){
        if (!initialDataBaseEvent &&
            preferencesData.theme != null &&
            preferencesData.fontSize != null &&
            preferencesData.normalNotesGrid != null &&
            preferencesData.normalNotesGrid != null)
        {
            initialDataBaseEvent = true
        }else{
            preferencesChangeEvent = !preferencesChangeEvent
        }
    }

    // Setters
    fun saveTheme(theme: ThemeValue){
        scope.launch {
            pref?.edit { dataStore ->
                dataStore[intPreferencesKey("ThemeApp")] = theme.ordinal
            }
            preferencesData.theme = theme
            onPreferencesValuesChange()
        }
    }

    fun saveFontSize(fontSize: TextSizeValue){
        scope.launch {
            pref?.edit { dataStore ->
                dataStore[intPreferencesKey("FontSize")] = fontSize.ordinal
            }
            preferencesData.fontSize = fontSize
            onPreferencesValuesChange()
        }
    }

    fun saveNotesColumGrid(){
        scope.launch {
            preferencesData.normalNotesGrid = (preferencesData.normalNotesGrid)?.not()
            pref?.edit { dataStore ->
                dataStore[booleanPreferencesKey("ColumGrid")] = preferencesData.normalNotesGrid ?: false
            }
        }
    }

    fun saveNotesOrder(newNoteOrder: OrderValues){
        println("Save new order = "+newNoteOrder.name)
        scope.launch {
            pref?.edit { dataStore ->
                dataStore[intPreferencesKey("NoteOrder2")] = newNoteOrder.ordinal
            }
            preferencesData.notesOrganization = newNoteOrder
        }
    }

    // Getters
    fun getTheme(): ThemeValue {
        return preferencesData.theme ?: ThemeValue.LIGHT
    }

    fun getFontSize(): TextSizeValue {
        return preferencesData.fontSize ?: TextSizeValue.MEDIUM
    }

    fun getFontSizeMultiplier(): Double{
        return when(preferencesData.fontSize){
            TextSizeValue.SMALL -> 0.75
            TextSizeValue.LARGE -> 1.35
            else -> 1.0
        }
    }

    fun getIfIsNormalGrid(): Boolean {
        return preferencesData.normalNotesGrid ?: true
    }

    fun getNoteOrder(): OrderValues {
        return preferencesData.notesOrganization ?: OrderValues.TIME_NEW_TO_OLD
    }

    @Composable
    fun getColorFactory(): ColorScheme{
        return getColorScheme(getTheme())

    }
}