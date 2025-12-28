package com.example.crudk

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import com.example.crudk.db.Task
import com.example.crudk.db.TaskRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(repo: TaskRepository) {


    val taskList by repo.getTasks().collectAsState(initial = emptyList())

    var openDialog by remember { mutableStateOf(false) }
    var editTask by remember { mutableStateOf<Task?>(null) }

    var title by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("To Do List")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = {
                editTask = null
                title = ""
                date = ""
                openDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add task")
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            items(taskList) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title, style = MaterialTheme.typography.titleMedium)
                            task.date?.let { Text(it) }
                        }
                        IconButton(onClick = {
                            editTask = task
                            title = task.title
                            date = task.date ?: ""
                            openDialog = true
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                        IconButton(onClick = {
                            repo.deleteTask(task.id)
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }

        if (openDialog) {
            AlertDialog(
                onDismissRequest = { openDialog = false },
                confirmButton = {
                    Button(onClick = {
                        if (title.isNotBlank()) {
                            if (editTask == null) {
                                repo.addTask(title, date.ifBlank { null })
                            } else {
                                repo.updateTask(
                                    id = editTask!!.id,
                                    title = title,
                                    date = date.ifBlank { null }
                                )
                            }
                        }
                        openDialog = false
                    }) {
                        Text("Save")
                    }
                },
                dismissButton = {
                    Button(onClick = { openDialog = false }) {
                        Text("Cancel")
                    }
                },
                title = {
                    Text(if (editTask == null) "Add Task" else "Edit Task")
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("Task") }
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = date,
                            onValueChange = { date = it },
                            label = { Text("Date") }
                        )
                    }
                }
            )
        }
    }
}
