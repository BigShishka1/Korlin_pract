package com.example.module_3_task_7.data.repository

import com.example.module_3_task_7.data.local.TodoJsonDataSource
import com.example.module_3_task_7.domain.model.TodoItem
import com.example.module_3_task_7.domain.repository.TodoRepository

class TodoRepositoryImpl(private val dataSource: TodoJsonDataSource) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> {
        // Превращаем DTO в Domain-модель
        return dataSource.getTodos().map { dto ->
            TodoItem(dto.id, dto.title, dto.description, dto.isCompleted)
        }
    }

    override suspend fun toggleTodo(id: Int) {
        dataSource.toggleTodo(id)
    }
}