package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository

class UpdateFontSizeUseCase(
    private val repository: IPreferencesRepository
) {
    suspend operator fun invoke(fontSize: FontSize) : Boolean {
        return repository.updateFontSize(fontSize)
    }
}