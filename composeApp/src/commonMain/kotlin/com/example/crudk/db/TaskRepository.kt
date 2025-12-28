package com.example.crudk.db

import app.cash.sqldelight.coroutines.asFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepository(driverFactory: DatabaseDriverFactory) {

    private val database = AppDatabase(driverFactory.createDriver())
    private val queries = database.taskQueries

    fun getTasks(): Flow<List<Task>> =
        queries.selectAll()
            .asFlow()
            .map { it.executeAsList() }

    fun addTask(title: String, date: String?) {
        queries.insertTask(title, date)
    }

    fun updateTask(id: Long, title: String, date: String?) {
        queries.updateTask(title, date, id)
    }

    fun deleteTask(id: Long) {
        queries.deleteTask(id)
    }
}


//fun getTasks(): List<Task> = queries.selectAll().executeAsList()
