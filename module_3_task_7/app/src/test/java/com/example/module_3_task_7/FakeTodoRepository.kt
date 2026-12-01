package com.example.module_3_task_7

import com.example.module_3_task_7.domain.model.TodoItem
import com.example.module_3_task_7.domain.repository.TodoRepository

class FakeTodoRepository : TodoRepository {
    private val fakeList = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра", false),
        TodoItem(2, "Позвонить маме", "Спросить", true),
        TodoItem(3, "Сделать ДЗ", "Clean Architecture", false)
    )

    override suspend fun getTodos(): List<TodoItem> = fakeList

    override suspend fun toggleTodo(id: Int) {
        val index = fakeList.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = fakeList[index]
            fakeList[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}