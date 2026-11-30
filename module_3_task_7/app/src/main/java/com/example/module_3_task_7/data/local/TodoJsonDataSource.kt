package com.example.module_3_task_7.data.local

import android.content.Context
import com.example.module_3_task_7.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()
    // Храним список в памяти, чтобы при клике на чекбокс состояние менялось
    private var cachedTodos: List<TodoItemDto>? = null

    fun getTodos(): List<TodoItemDto> {
        if (cachedTodos == null) {
            val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<TodoItemDto>>() {}.type
            cachedTodos = gson.fromJson(json, type)
        }
        return cachedTodos ?: emptyList()
    }

    // Обновляем статус в памяти
    fun toggleTodo(id: Int) {
        cachedTodos = cachedTodos?.map {
            if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
        }
    }
}