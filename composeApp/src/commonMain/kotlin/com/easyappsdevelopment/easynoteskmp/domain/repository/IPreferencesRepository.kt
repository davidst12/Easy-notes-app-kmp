package com.easyappsdevelopment.easynoteskmp.domain.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface IPreferencesRepository {
    val preferencesFlow: Flow<UserPreferences>

    suspend fun updateTheme(theme: ThemeMode) : Boolean

    suspend fun updateFontSize(fontSize: FontSize) : Boolean

    suspend fun updateSortOrder(sortOrder: SortOrder) : Boolean

    suspend fun updateLayoutStyle(layoutStyle: LayoutStyle) : Boolean
}