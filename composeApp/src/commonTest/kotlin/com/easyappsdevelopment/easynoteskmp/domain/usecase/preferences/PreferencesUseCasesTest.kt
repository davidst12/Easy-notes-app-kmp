package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.data.repository.FakePreferencesRepository

private val preferencesRepository = FakePreferencesRepository()

val preferencesUseCases = PreferencesUseCases(
    getPreferences = GetUserPreferencesUseCase(preferencesRepository),
    updateTheme = UpdateThemeUseCase(preferencesRepository),
    updateFontSize = UpdateFontSizeUseCase(preferencesRepository),
    updateSortOrder = UpdateSortOrderUseCase(preferencesRepository),
    updateLayoutStyle = UpdateLayoutStyleUseCase(preferencesRepository)
)