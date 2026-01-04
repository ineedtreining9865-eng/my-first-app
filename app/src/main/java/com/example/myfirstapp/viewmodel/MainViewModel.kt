package com.example.myfirstapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import java.util.UUID

/**
 * Simple data class representing a Todo item.
 */
data class TodoItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String,
    var isDone: Boolean = false
)

/**
 * ViewModel holding the list of todos and exposing functions to manipulate them.
 */
class MainViewModel : ViewModel() {
    // Backing list that Compose can observe for changes.
    private val _todoList = mutableStateListOf<TodoItem>()
    val todoList: List<TodoItem> get() = _todoList

    init {
        // Seed with some example data
        _todoList.addAll(
            listOf(
                TodoItem(title = "Buy groceries", category = "Shopping"),
                TodoItem(title = "Read Compose docs", category = "Learning"),
                TodoItem(title = "Call Mom", category = "Personal"),
                TodoItem(title = "Finish project report", category = "Work")
            )
        )
    }

    /** Adds a new todo under the given category. */
    fun addTodo(title: String, category: String) {
        _todoList.add(TodoItem(title = title, category = category))
    }

    /** Toggles the completion state of a todo identified by its id. */
    fun toggleTodoDone(id: String) {
        val index = _todoList.indexOfFirst { it.id == id }
        if (index != -1) {
            val todo = _todoList[index]
            _todoList[index] = todo.copy(isDone = !todo.isDone)
        }
    }
}
