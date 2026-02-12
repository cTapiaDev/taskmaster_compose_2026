package com.example.taskmastercompose.ui.viewmodel

import com.example.taskmastercompose.data.Task

data class TaskUiState (
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)