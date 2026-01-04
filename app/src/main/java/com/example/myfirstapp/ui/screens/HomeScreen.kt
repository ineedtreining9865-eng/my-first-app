package com.example.myfirstapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.viewmodel.MainViewModel

/**
 * Home screen that displays distinct categories of todos.
 * Clicking a category navigates to the DetailScreen.
 */
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onCategorySelected: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Categories") })
        }
    ) { innerPadding ->
        val categories = viewModel.todoList
            .map { it.category }
            .distinct()
            .sorted()
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(categories) { category ->
                Text(
                    text = category,
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { onCategorySelected(category) }
                        .padding(16.dp)
                )
            }
        }
    }
}
