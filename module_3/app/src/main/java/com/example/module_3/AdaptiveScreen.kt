package com.example.module_3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

@Composable
fun AdaptiveScreen(windowSize: WindowWidthSizeClass,modifier: Modifier = Modifier) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            // Узкий экран
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Компактный режим (1 колонка)", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                ListContent()
                Spacer(modifier = Modifier.height(16.dp))
                DetailsContent()
            }
        }
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // Средний и широкий экран
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) { ListContent() }
                Box(modifier = Modifier.weight(1f)) { DetailsContent() }
            }
        }
        else -> {
            Text(text = "Неизвестный размер окна")
        }
    }
}

@Composable
fun ListContent() {
    Text(text = "Список элементов", style = MaterialTheme.typography.titleMedium)
}

@Composable
fun DetailsContent() {
    Text(text = "Детали", style = MaterialTheme.typography.titleMedium)
}