package com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.SortOrder
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository

class UpdateSortOrderUseCase(
    private val repository: IPreferencesRepository
) {
    suspend operator fun invoke(order: SortOrder) : Boolean {
        return repository.updateSortOrder(order)
    }
}