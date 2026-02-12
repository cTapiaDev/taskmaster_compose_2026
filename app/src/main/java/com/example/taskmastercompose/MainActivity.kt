package com.example.taskmastercompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskmastercompose.ui.screens.TaskListScreen
import com.example.taskmastercompose.ui.theme.TaskMasterComposeTheme
import com.example.taskmastercompose.ui.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskMasterComposeTheme {
                val navController = rememberNavController()
                val taskViewModel: TaskViewModel = viewModel()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        TaskListScreen(
                            viewModel = taskViewModel,
                            onNavigateToDetail = { taskTitle ->
                                navController.navigate("detail/$taskTitle")
                            }
                        )
                    }

                    composable(
                        route = "detail/{taskTitle}",
                        arguments = listOf(navArgument("taskTitle") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val title = backStackEntry.arguments?.getString("taskTitle") ?: ""

                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = "Detalle de : $title", style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                }
            }
        }
    }
}