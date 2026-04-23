package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository

class UpdateThemeUseCase(
    private val repository: IPreferencesRepository
) {
    suspend operator fun invoke(theme: ThemeMode) : Boolean {
        return repository.updateTheme(theme)
    }
}