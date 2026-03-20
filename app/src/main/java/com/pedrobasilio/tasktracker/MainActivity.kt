package com.pedrobasilio.tasktracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pedrobasilio.tasktracker.ui.theme.TaskTrackerTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pedrobasilio.tasktracker.ui.screens.TaskListScreen
import com.pedrobasilio.tasktracker.ui.theme.TaskTrackerTheme
import com.pedrobasilio.tasktracker.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TaskTrackerTheme {
                val taskViewModel: TaskViewModel = viewModel()
                TaskListScreen(viewModel = taskViewModel)
            }
        }
    }
}