package com.example.composegridapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composegridapp.ui.theme.ComposeGridAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeGridAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SetupNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SetupNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var rows by remember { mutableStateOf(0) }
    var columns by remember { mutableStateOf(0) }

    NavHost(
        navController = navController,
        startDestination = "insertRows",
        modifier = modifier
    ) {
        composable("insertRows") {
            InsertRowsScreen(
                onNavigateNext = { numRows ->
                    rows = numRows
                    navController.navigate("insertColumns")
                }
            )
        }
        composable("insertColumns") {
            InsertColumnsScreen(
                onNavigateNext = { numColumns ->
                    columns = numColumns
                    navController.navigate("grid")
                }
            )
        }
        composable("grid") {
            GridScreen(
                rows = rows,
                columns = columns
            )
        }
    }
}