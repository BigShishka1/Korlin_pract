package com.example.module_3_task_7.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module_3_task_7.data.local.TodoJsonDataSource
import com.example.module_3_task_7.data.repository.TodoRepositoryImpl
import com.example.module_3_task_7.domain.model.TodoItem
import com.example.module_3_task_7.domain.usecase.GetTodosUseCase
import com.example.module_3_task_7.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Наш "Creator" (Инъектор зависимостей)
object AppModule {
    fun provideGetTodosUseCase(context: Context): GetTodosUseCase {
        val dataSource = TodoJsonDataSource(context)
        val repository = TodoRepositoryImpl(dataSource)
        return GetTodosUseCase(repository)
    }
    fun provideToggleTodoUseCase(context: Context): ToggleTodoUseCase {
        val dataSource = TodoJsonDataSource(context)
        val repository = TodoRepositoryImpl(dataSource)
        return ToggleTodoUseCase(repository)
    }
}

// Добавляем open перед class
open class TodoViewModel(context: Context) : ViewModel() {
    private val getTodosUseCase = AppModule.provideGetTodosUseCase(context)
    private val toggleTodoUseCase = AppModule.provideToggleTodoUseCase(context)

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())

    // Добавляем open перед val
    open val todos: StateFlow<List<TodoItem>> = _todos

    init {
        loadTodos()
    }

    // Добавляем open перед fun
    open fun loadTodos() {
        viewModelScope.launch {
            _todos.value = getTodosUseCase()
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            loadTodos()
        }
    }
}