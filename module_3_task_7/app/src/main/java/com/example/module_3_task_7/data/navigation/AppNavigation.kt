package com.example.module_3_task_7.data.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module_3_task_7.presentation.ui.screen.TodoDetailScreen
import com.example.module_3_task_7.presentation.ui.screen.TodoListScreen
import com.example.module_3_task_7.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(viewModel: TodoViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TodoListScreen(
                onItemClick = { id ->
                    navController.navigate("detail/$id")
                },
                viewModel = viewModel
            )
        }
        composable("detail/{itemId}") { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")?.toIntOrNull()
            val todos by viewModel.todos.collectAsState()
            val todo = todos.find { it.id == itemId }

            if (todo != null) {
                TodoDetailScreen(
                    title = todo.title,
                    description = todo.description,
                    isCompleted = todo.isCompleted,
                    onBackClick = { navController.popBackStack() }
                )
            } else {
                // Если задача не найдена (например, при перезагрузке)
                TodoDetailScreen("Ошибка", "Задача не найдена", false) { navController.popBackStack() }
            }
        }
    }
}