package com.easyappsdevelopment.easynoteskmp.data.repository

import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

class FakePreferencesRepository : IPreferencesRepository {
    override val preferencesFlow: Flow<UserPreferences>
        get() = emptyFlow<UserPreferences>()

    override suspend fun updateTheme(theme: ThemeMode): Boolean {
        return true
    }

    override suspend fun updateFontSize(fontSize: FontSize): Boolean {
        return true
    }

    override suspend fun updateSortOrder(sortOrder: SortOrder): Boolean {
        return true
    }

    override suspend fun updateLayoutStyle(layoutStyle: LayoutStyle): Boolean {
        return true
    }
}