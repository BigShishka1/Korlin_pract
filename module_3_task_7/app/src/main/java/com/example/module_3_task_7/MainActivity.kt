package com.example.module_3_task_7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.module_3_task_7.data.navigation.AppNavigation
import com.example.module_3_task_7.presentation.viewmodel.TodoViewModel
import com.example.module_3_task_7.presentation.viewmodel.TodoViewModelFactory

class MainActivity : ComponentActivity() {
    // Создаем ViewModel на уровне Activity, чтобы она переживала повороты
    private val viewModel: TodoViewModel by viewModels {
        // Передаем контекст для доступа к assets
        TodoViewModelFactory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}