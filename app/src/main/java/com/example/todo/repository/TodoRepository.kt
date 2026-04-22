package com.example.todo.repository

import com.example.todo.data.TodoDao
import com.example.todo.data.TodoEntity
import kotlinx.coroutines.flow.Flow

class TodoRepository(private val todoDao: TodoDao) {
    fun getAllTodos(): Flow<List<TodoEntity>> = todoDao.getAllTodos()

    fun getPendingTodos(): Flow<List<TodoEntity>> = todoDao.getPendingTodos()

    fun getCompletedTodos(): Flow<List<TodoEntity>> = todoDao.getCompletedTodos()

    fun getTodosByCategory(category: String): Flow<List<TodoEntity>> =
        todoDao.getTodosByCategory(category)

    suspend fun getTodoById(id: Int): TodoEntity? = todoDao.getTodoById(id)

    suspend fun insertTodo(todo: TodoEntity): Long = todoDao.insertTodo(todo)

    suspend fun updateTodo(todo: TodoEntity) = todoDao.updateTodo(todo)

    suspend fun deleteTodo(todo: TodoEntity) = todoDao.deleteTodo(todo)

    suspend fun deleteTodoById(id: Int) = todoDao.deleteTodoById(id)

    suspend fun toggleTodoStatus(id: Int, isCompleted: Boolean) =
        todoDao.updateTodoStatus(id, isCompleted)
}