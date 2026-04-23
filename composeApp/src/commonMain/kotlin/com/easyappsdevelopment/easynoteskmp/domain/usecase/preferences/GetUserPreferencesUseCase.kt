package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository
import kotlinx.coroutines.flow.Flow

class GetUserPreferencesUseCase(
    private val repository: IPreferencesRepository
) {
    operator fun invoke(): Flow<UserPreferences> {
        return repository.preferencesFlow
    }
}