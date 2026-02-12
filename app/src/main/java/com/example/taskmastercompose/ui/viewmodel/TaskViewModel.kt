package com.example.taskmastercompose.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmastercompose.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class TaskViewModel: ViewModel() {
    private val repository = TaskRepository()

    private val _uiState = MutableStateFlow(TaskUiState())

    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true )}
            try {
                val tasks = repository.getTasks()
                _uiState.update { it.copy(tasks = tasks, isLoading = false)}
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error: ${e.message}", isLoading = false)}
            }
        }
    }

    fun addTask(title: String, imageUri: String? = null) {
        if (title.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.addTask(title, imageUri)
            loadTasks()
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            repository.deleteTask(taskId)
            loadTasks()
        }
    }

    fun toggleTask(taskId: String) {
        viewModelScope.launch {
            repository.toggleTask(taskId)
            loadTasks()
        }
    }

}