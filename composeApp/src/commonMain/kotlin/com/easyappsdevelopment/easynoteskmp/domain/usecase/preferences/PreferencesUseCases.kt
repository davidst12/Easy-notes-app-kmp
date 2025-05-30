package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

data class PreferencesUseCases(
    val getPreferences: GetUserPreferencesUseCase,
    val updateTheme: UpdateThemeUseCase,
    val updateFontSize: UpdateFontSizeUseCase,
    val updateSortOrder: UpdateSortOrderUseCase,
    val updateLayoutStyle: UpdateLayoutStyleUseCase
)
