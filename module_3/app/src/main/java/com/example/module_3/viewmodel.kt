package com.example.module_3

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {
    // Состояние счетчика
    val count: MutableState<Int> = mutableStateOf(0)

    // Функция увеличения счетчика
    fun increment() {
        count.value++
    }
}