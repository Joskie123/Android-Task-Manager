package com.example.homework5

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items


@Composable
fun ListTasksScreen(viewModel: TaskViewModel) {
    val taskList by viewModel.allTasks.collectAsState(initial = emptyList())

    LazyColumn {
        items(taskList) { task ->
            Column {
                Text("ID: ${task.id}")
                Text("Title: ${task.title}")

            }
        }
    }
}

@Composable
fun AddTaskScreen(viewModel: TaskViewModel) {
    var taskTitle by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Add New Task", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = taskTitle,
            onValueChange = {

                taskTitle = it
            },
            label = { Text("Task Title") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            if (taskTitle.isNotBlank()) {
                viewModel.insert(Task(title = taskTitle))
                taskTitle = ""
            }
        }) {
            Text("Add Task")
        }
    }
}

@Composable
fun UpdateTaskScreen(viewModel: TaskViewModel) {
    var id by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Update Task")
        TextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("Task ID") }
        )
        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("New Title") }
        )
        Button(onClick = {
            val taskId = id.toIntOrNull()
            if (taskId != null) {
                val updatedTask = Task(id = taskId, title = title)
                viewModel.update(updatedTask)
            }
        }) {
            Text("Update")
        }
    }
}

@Composable
fun DeleteTaskScreen(viewModel: TaskViewModel) {
    var id by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Delete Task")
        TextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("Task ID") }
        )
        Button(onClick = {
            val taskId = id.toIntOrNull()
            if (taskId != null) {
                val taskToDelete = Task(id = taskId, title = "", isCompleted = false)
                viewModel.delete(taskToDelete)
            }
        }) {
            Text("Delete")
        }
    }
}
