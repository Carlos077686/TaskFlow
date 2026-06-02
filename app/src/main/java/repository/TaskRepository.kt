package repository

import model.Task
import network.RetrofitInstance

class TaskRepository {

    private val api = RetrofitInstance.api

    suspend fun getTasks(): List<Task> {
        return api.getTasks()
    }

    suspend fun createTask(task: Task): Task {
        return api.createTask(task)
    }
}