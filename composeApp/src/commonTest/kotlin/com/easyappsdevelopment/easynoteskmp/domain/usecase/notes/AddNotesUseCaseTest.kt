package com.easyappsdevelopment.easynoteskmp.domain.usecase.notes

import com.easyappsdevelopment.easynoteskmp.data.repository.FakeRepository
import com.easyappsdevelopment.easynoteskmp.testNotesList0
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertTrue

class AddNotesUseCaseTest {
    private val repository = FakeRepository()
    private val useCase = AddNotesUseCase(repository)

    @Test
    fun invokeTest() = runTest {
        val result = useCase.invoke(testNotesList0)

        assertTrue(result)
    }

}