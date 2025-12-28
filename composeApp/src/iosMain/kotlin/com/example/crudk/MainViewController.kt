package com.example.crudk

import androidx.compose.ui.window.ComposeUIViewController
import com.example.crudk.db.DatabaseDriverFactory
import com.example.crudk.db.TaskRepository
import platform.UIKit.UIViewController

fun mainViewController(): UIViewController {
    val repo = TaskRepository(DatabaseDriverFactory(context = null))
    return ComposeUIViewController { MainScreen(repo) }
}
