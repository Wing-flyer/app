package com.example.todo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.todo.data.TodoEntity
import com.example.todo.ui.screens.AddEditScreen
import com.example.todo.ui.screens.TodoListScreen
import com.example.todo.viewmodel.TodoViewModel
import kotlinx.coroutines.launch

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: TodoViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    NavHost(
        navController = navController,
        startDestination = Screen.TodoList.route
    ) {
        composable(Screen.TodoList.route) {
            TodoListScreen(
                uiState = uiState,
                onAddClick = {
                    navController.navigate(Screen.AddEdit.createRoute())
                },
                onItemClick = { todo ->
                    navController.navigate(Screen.AddEdit.createRoute(todo.id))
                },
                onToggleStatus = { todo ->
                    viewModel.toggleTodoStatus(todo)
                },
                onDelete = { todo ->
                    viewModel.deleteTodo(todo)
                },
                onFilterChange = { filterType ->
                    viewModel.setFilter(filterType)
                }
            )
        }

        composable(
            route = Screen.AddEdit.route,
            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: -1
            var todo by remember { mutableStateOf<TodoEntity?>(null) }

            LaunchedEffect(todoId) {
                if (todoId > 0) {
                    todo = viewModel.getTodoById(todoId)
                }
            }

            AddEditScreen(
                todo = todo,
                onSave = { title, description, priority, category ->
                    if (todo != null) {
                        viewModel.updateTodo(
                            todo!!.copy(
                                title = title,
                                description = description,
                                priority = priority,
                                category = category
                            )
                        )
                    } else {
                        viewModel.addTodo(title, description, priority, category)
                    }
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}