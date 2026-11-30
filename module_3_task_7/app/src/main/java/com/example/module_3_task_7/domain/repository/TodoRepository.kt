package com.example.module_3_task_7.domain.repository

import com.example.module_3_task_7.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}