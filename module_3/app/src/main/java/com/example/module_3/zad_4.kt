package com.example.module_3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    // viewModel() автоматически сохранит состояние при повороте
    counterViewModel: CounterViewModel = viewModel()
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Отображаем значение из ViewModel
        Text(text = "Счетчик: ${counterViewModel.count.value}")

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка вызывает функцию из ViewModel
        Button(onClick = { counterViewModel.increment() }) {
            Text(text = "Увеличить")
        }
    }
}