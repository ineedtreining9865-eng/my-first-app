package com.example.myfirstapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.viewmodel.MainViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue

/**
 * Detail screen showing todos belonging to a specific category.
 * Users can add new todos and toggle completion state.
 */
@Composable
fun DetailScreen(
    category: String,
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    var newTodoText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("$category Todos") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_media_previous),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(16.dp)) {

            // Input field for adding a new todo
            Row(modifier = Modifier.fillMaxWidth()) {
                TextField(
                    value = newTodoText,
                    onValueChange = { newTodoText = it },
                    placeholder = { Text("New todo title") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Button(
                    onClick = {
                        if (newTodoText.isNotBlank()) {
                            viewModel.addTodo(newTodoText, category)
                            newTodoText = ""
                        }
                    }
                ) {
                    Text("Add")
                }
            }

            Spacer(modifier = Modifier.size(16.dp))

            // List of todos for the selected category
            val todos = viewModel.todoList.filter { it.category == category }
            LazyColumn {
                items(todos) { todo ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Checkbox(
                            checked = todo.isDone,
                            onCheckedChange = { viewModel.toggleTodoDone(todo.id) }
                        )
                        Text(
                            text = todo.title,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
