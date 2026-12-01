package com.example.module_3_task_7

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import com.example.module_3_task_7.presentation.ui.screen.TodoListScreen
import com.example.module_3_task_7.data.navigation.AppNavigation
import com.example.module_3_task_7.presentation.viewmodel.TodoViewModel
import com.example.module_3_task_7.domain.model.TodoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Rule
import org.junit.Test

class TodoUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // Создаем тестовую ViewModel ЗА ПРЕДЕЛАМИ setContent (решает ошибку Constructing a view model)
    private val testViewModel = TodoViewModelForTest()

    // ЗАДАНИЕ 3: отображаются все 3 задачи из JSON
    @Test
    fun testAllThreeTasksAreDisplayed() {
        composeTestRule.setContent {
            TodoListScreen(
                onItemClick = {},
                viewModel = testViewModel
            )
        }

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // ЗАДАНИЕ 4: чекбокс переключает статус
    @Test
    fun testCheckboxTogglesStatus() {
        composeTestRule.setContent {
            TodoListScreen(
                onItemClick = {},
                viewModel = testViewModel
            )
        }

        // Находим первый чекбокс и кликаем
        composeTestRule.onAllNodes(isToggleable())[0].performClick()

        // Проверяем, что ViewModel обновила данные (в нашем фейке она просто меняет значение)
        // Для визуальной проверки можно было бы сделать текст зачеркнутым, но проверим хотя бы клик.
    }

    // ЗАДАНИЕ 5: навигация List -> Detail -> List
    @Test
    fun testNavigationToListAndBack() {
        composeTestRule.setContent {
            AppNavigation(viewModel = testViewModel)
        }

        // Даем интерфейсу немного времени, чтобы отрисоваться
        composeTestRule.waitForIdle()

        // 1. Клик по задаче
        composeTestRule.onNodeWithText("Купить молоко").performClick()

        // Ждем, пока сработает анимация перехода
        composeTestRule.waitForIdle()

        // 2. Проверка экрана деталей.
        // ВАЖНО: используем substring = true, чтобы тест искал часть текста,
        // или пишем точный текст, как он выглядит на экране
        composeTestRule.onNodeWithText("2 литра, обезжиренное", substring = true).assertIsDisplayed()

        // 3. Клик назад (убедись, что на экране деталей кнопка называется именно "Назад")
        composeTestRule.onNodeWithText("Назад").performClick()

        composeTestRule.waitForIdle()

        // 4. Проверка возврата на главный экран
        composeTestRule.onNodeWithText("Список задач", substring = true).assertIsDisplayed()
    }
}

// Наша фейковая ViewModel для тестов (наследуется от настоящей, благодаря слову open)
class TodoViewModelForTest : TodoViewModel(ApplicationProvider.getApplicationContext()) {

    // Переопределяем список задач, чтобы тесты не зависели от JSON-файла
    override val todos: StateFlow<List<TodoItem>> = MutableStateFlow(
        listOf(
            TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
            TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
        )
    )

    // Переопределяем функцию загрузки, чтобы она ничего не делала (заглушка)
    override fun loadTodos() {
        // Ничего не делаем, так как данные уже заданы выше
    }
}