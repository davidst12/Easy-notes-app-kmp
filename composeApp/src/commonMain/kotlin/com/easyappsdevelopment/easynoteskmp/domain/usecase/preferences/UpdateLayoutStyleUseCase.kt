package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository

class UpdateLayoutStyleUseCase(
    private val repository: IPreferencesRepository
) {
    suspend operator fun invoke(layout: LayoutStyle) : Boolean {
        return repository.updateLayoutStyle(layout)
    }
}