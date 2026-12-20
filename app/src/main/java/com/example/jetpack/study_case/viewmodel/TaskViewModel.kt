package com.example.jetpack.study_case.viewmodel

import androidx.lifecycle.ViewModel
import com.example.jetpack.state_management.UiState
import com.example.jetpack.study_case.model.TaskItem
import com.example.jetpack.study_case.model.TaskPriority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<TaskItem>>(
        listOf(
            TaskItem(1, "Perbaikan Server Database", "Restart service PostgreSQL di Server 01", "Server", TaskPriority.HIGH),
            TaskItem(2, "Maintenance Router Wi-Fi", "Update firmware Router Lantai 3", "Network", TaskPriority.MEDIUM),
            TaskItem(3, "Setup Laptop Mahasiswa", "Install OS & Tools laboratorium", "Hardware", TaskPriority.LOW),
            TaskItem(4, "Backup Data Server Lab", "Backup rutin mingguan data lab komputer", "Server", TaskPriority.HIGH)
        )
    )

    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<TaskItem>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<TaskItem>>> = _uiState.asStateFlow()

    val categories = listOf("Semua", "Server", "Network", "Hardware")

    init {
        updateFilteredTasks()
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
        updateFilteredTasks()
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        updateFilteredTasks()
    }

    fun toggleTaskCompletion(taskId: Int) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = !task.isCompleted) else task
        }
        updateFilteredTasks()
    }

    fun addTask(title: String, description: String, category: String, priority: TaskPriority) {
        val newTask = TaskItem(
            id = (_tasks.value.maxOfOrNull { it.id } ?: 0) + 1,
            title = title,
            description = description,
            category = category,
            priority = priority
        )
        _tasks.value = _tasks.value + newTask
        updateFilteredTasks()
    }

    private fun updateFilteredTasks() {
        val filtered = _tasks.value.filter { task ->
            (_selectedCategory.value == "Semua" || task.category.equals(_selectedCategory.value, ignoreCase = true)) &&
                    (_searchQuery.value.isEmpty() || task.title.contains(_searchQuery.value, ignoreCase = true) || task.description.contains(_searchQuery.value, ignoreCase = true))
        }

        _uiState.value = if (filtered.isEmpty()) {
            UiState.Empty
        } else {
            UiState.Success(filtered)
        }
    }
}