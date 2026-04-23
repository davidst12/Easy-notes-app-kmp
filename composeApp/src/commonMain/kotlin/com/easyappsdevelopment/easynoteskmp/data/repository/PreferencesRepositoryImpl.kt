package com.easyappsdevelopment.easynoteskmp.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.easyappsdevelopment.easynoteskmp.data.repository.PreferencesRepositoryImpl.Keys.FONT_SIZE
import com.easyappsdevelopment.easynoteskmp.data.repository.PreferencesRepositoryImpl.Keys.LAYOUT
import com.easyappsdevelopment.easynoteskmp.data.repository.PreferencesRepositoryImpl.Keys.ORDER
import com.easyappsdevelopment.easynoteskmp.data.repository.PreferencesRepositoryImpl.Keys.THEME
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PreferencesRepositoryImpl(private val pref: DataStore<Preferences>) : IPreferencesRepository {
    override val preferencesFlow: Flow<UserPreferences>
        get() = pref.data
            .map { prefs ->
                UserPreferences(
                    theme =       prefs[THEME]?.let     { ThemeMode.entries[it] }   ?: ThemeMode.SYSTEM,
                    fontSize =    prefs[FONT_SIZE]?.let { FontSize.entries[it] }    ?: FontSize.MEDIUM,
                    notesOrder =  prefs[ORDER]?.let     { SortOrder.entries[it] }   ?: SortOrder.DATE_NEWEST_FIRST,
                    layoutStyle = prefs[LAYOUT]?.let    { LayoutStyle.entries[it] } ?: LayoutStyle.LIST
                )
            }

    private object Keys {
        val THEME = intPreferencesKey("theme")
        val FONT_SIZE = intPreferencesKey("font_size")
        val ORDER = intPreferencesKey("sort_order")
        val LAYOUT = intPreferencesKey("layout_style")
    }

    override suspend fun updateTheme(theme: ThemeMode) : Boolean {
        return try {
            pref.edit { dataStore -> dataStore[THEME] = theme.ordinal }
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun updateFontSize(fontSize: FontSize) : Boolean {
        return try {
            pref.edit { dataStore -> dataStore[FONT_SIZE] = fontSize.ordinal }
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun updateSortOrder(sortOrder: SortOrder) : Boolean {
        return try {
            pref.edit { dataStore -> dataStore[ORDER] = sortOrder.ordinal }
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun updateLayoutStyle(layoutStyle: LayoutStyle) : Boolean {
        return try {
            pref.edit { dataStore -> dataStore[LAYOUT] = layoutStyle.ordinal }
            true
        } catch (e: Exception) {
            false
        }
    }
}