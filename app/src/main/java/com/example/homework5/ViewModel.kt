package com.example.homework5

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TaskDatabase.getDatabase(application).taskDao()

    val allTasks: StateFlow<List<Task>> = dao.getAllTasks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun insert(task: Task) = viewModelScope.launch {
        dao.insert(task)
    }

    fun update(task: Task) = viewModelScope.launch {
        dao.update(task)
    }

    fun delete(task: Task) = viewModelScope.launch {
        dao.delete(task)
    }
}
