package com.example.taskmastercompose.data

import kotlinx.coroutines.delay

class TaskRepository {

    private val _localTasks = mutableListOf<Task>()

    suspend fun getTasks(): List<Task> {
        delay(1500)
        return _localTasks.toList()
    }

    suspend fun addTask(title: String, imageUri: String? = null) {
        delay(500)
        _localTasks.add(Task(title = title, imageUri = imageUri))
    }

    suspend fun deleteTask(taskId: String) {
        delay(300)
        _localTasks.removeAll { it.id == taskId }
    }

    suspend fun toggleTask(taskId: String) {
        val index = _localTasks.indexOfFirst { it.id == taskId }
        if (index != -1) {
            val task = _localTasks[index]
            _localTasks[index] = task.copy(isCompleted = !task.isCompleted)
        }
    }
}