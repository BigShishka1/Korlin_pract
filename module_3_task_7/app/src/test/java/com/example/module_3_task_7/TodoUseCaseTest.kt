package com.example.module_3_task_7

import com.example.module_3_task_7.domain.usecase.GetTodosUseCase
import com.example.module_3_task_7.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCaseTest {
    private val fakeRepository = FakeTodoRepository()
    private val getTodosUseCase = GetTodosUseCase(fakeRepository)
    private val toggleTodoUseCase = ToggleTodoUseCase(fakeRepository)

    // ЗАДАНИЕ 1: GetTodosUseCase возвращает 3 задачи
    @Test
    fun `getTodos returns 3 items`() = runTest {
        val result = getTodosUseCase()
        assertEquals(3, result.size)
    }

    // ЗАДАНИЕ 2: toggleTodo меняет isCompleted
    @Test
    fun `toggleTodo changes isCompleted status`() = runTest {
        // Берем задачу с id=1, у нее изначально isCompleted = false
        toggleTodoUseCase(1)

        val updatedTasks = getTodosUseCase()
        val task1 = updatedTasks.find { it.id == 1 }

        // Проверяем, что статус стал true
        assertTrue(task1!!.isCompleted)
    }
}