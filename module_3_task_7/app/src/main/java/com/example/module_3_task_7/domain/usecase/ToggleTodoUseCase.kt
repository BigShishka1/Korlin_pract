package com.example.module_3_task_7.domain.usecase

import com.example.module_3_task_7.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}