package com.example.homework5

sealed class Screen(val route: String, val title: String) {
    object ListTask : Screen("List_Task", "List Task")
    object AddTask : Screen("Add_Task", "Add Task")
    object UpdateTask : Screen("Update_task", "Update Task")
    object DeleteTask : Screen("Delete_task", "Delete Task")
}