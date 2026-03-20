package com.pedrobasilio.tasktracker.viewmodel

import androidx.lifecycle.ViewModel
import com.pedrobasilio.tasktracker.data.repository.TaskRepository
import com.pedrobasilio.tasktracker.model.Task
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    val tasks: StateFlow<List<Task>> = repository.tasks

    fun addSampleTask() {
        repository.addTask(
            title = "New sample task",
            description = "Task added from the ViewModel"
        )
    }

    fun toggleTaskCompletion(taskId: Int) {
        repository.toggleTaskCompletion(taskId)
    }
}