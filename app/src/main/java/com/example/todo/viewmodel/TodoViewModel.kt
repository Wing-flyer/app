package com.example.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todo.data.TodoEntity
import com.example.todo.repository.TodoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class FilterType {
    ALL, PENDING, COMPLETED
}

data class TodoUiState(
    val todos: List<TodoEntity> = emptyList(),
    val filterType: FilterType = FilterType.ALL,
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null,
    val isLoading: Boolean = false
)

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {

    private val _filterType = MutableStateFlow(FilterType.ALL)
    private val _selectedCategory = MutableStateFlow<String?>(null)

    val uiState: StateFlow<TodoUiState> = combine(
        _filterType,
        _selectedCategory,
        repository.getAllTodos()
    ) { filterType, selectedCategory, allTodos ->
        val filteredTodos = when (filterType) {
            FilterType.ALL -> allTodos
            FilterType.PENDING -> allTodos.filter { !it.isCompleted }
            FilterType.COMPLETED -> allTodos.filter { it.isCompleted }
        }

        val finalTodos = if (selectedCategory != null) {
            filteredTodos.filter { it.category == selectedCategory }
        } else {
            filteredTodos
        }

        val categories = allTodos.map { it.category }.filter { it.isNotEmpty() }.distinct()

        TodoUiState(
            todos = finalTodos,
            filterType = filterType,
            categories = categories,
            selectedCategory = selectedCategory,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TodoUiState(isLoading = true)
    )

    fun setFilter(filterType: FilterType) {
        _filterType.value = filterType
    }

    fun setCategory(category: String?) {
        _selectedCategory.value = category
    }

    fun addTodo(title: String, description: String, priority: Int, category: String) {
        viewModelScope.launch {
            val todo = TodoEntity(
                title = title,
                description = description,
                priority = priority,
                category = category
            )
            repository.insertTodo(todo)
        }
    }

    fun updateTodo(todo: TodoEntity) {
        viewModelScope.launch {
            repository.updateTodo(todo)
        }
    }

    fun deleteTodo(todo: TodoEntity) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }

    fun toggleTodoStatus(todo: TodoEntity) {
        viewModelScope.launch {
            repository.toggleTodoStatus(todo.id, !todo.isCompleted)
        }
    }

    suspend fun getTodoById(id: Int): TodoEntity? {
        return repository.getTodoById(id)
    }
}

class TodoViewModelFactory(private val repository: TodoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}