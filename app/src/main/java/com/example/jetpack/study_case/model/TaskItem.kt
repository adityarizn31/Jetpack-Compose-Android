package com.example.jetpack.study_case.model

enum class TaskPriority {
    HIGH, MEDIUM, LOW
}

data class TaskItem(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val priority: TaskPriority,
    val isCompleted: Boolean = false
)