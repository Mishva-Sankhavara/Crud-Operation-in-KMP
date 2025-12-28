package com.example.crudk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.crudk.db.DatabaseDriverFactory
import com.example.crudk.db.TaskRepository

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = TaskRepository(DatabaseDriverFactory(this))

        setContent {
            MainScreen(repo)
        }
    }
}
