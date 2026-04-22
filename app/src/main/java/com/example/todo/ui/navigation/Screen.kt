package com.example.todo.ui.navigation

sealed class Screen(val route: String) {
    data object TodoList : Screen("todo_list")
    data object AddEdit : Screen("add_edit?todoId={todoId}") {
        fun createRoute(todoId: Int? = null): String {
            return if (todoId != null) "add_edit?todoId=$todoId" else "add_edit"
        }
    }
}