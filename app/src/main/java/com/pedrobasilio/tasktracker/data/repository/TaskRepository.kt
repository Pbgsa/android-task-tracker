package com.pedrobasilio.tasktracker.data.repository

import com.pedrobasilio.tasktracker.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskRepository {

    private val _tasks = MutableStateFlow(
        listOf(
            Task(
                id = 1,
                title = "Study Kotlin basics",
                description = "Review data classes, functions and collections"
            ),
            Task(
                id = 2,
                title = "Understand MVVM",
                description = "Map View, ViewModel and Repository responsibilities"
            ),
            Task(
                id = 3,
                title = "Run app in emulator",
                description = "Check first UI and interactions"
            )
        )
    )

    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun addTask(title: String, description: String) {
        val currentTasks = _tasks.value
        val nextId = (currentTasks.maxOfOrNull { it.id } ?: 0) + 1

        val newTask = Task(
            id = nextId,
            title = title,
            description = description
        )

        _tasks.value = currentTasks + newTask
    }

    fun toggleTaskCompletion(taskId: Int) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }
}