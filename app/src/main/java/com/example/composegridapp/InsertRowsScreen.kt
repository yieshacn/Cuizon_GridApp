package com.example.composegridapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composegridapp.ui.theme.AppButton
import com.example.composegridapp.ui.theme.AppTextField
import com.example.composegridapp.ui.theme.AppTitle

data class InsertRowsScreenState(
    val rowsText: String = ""
)

@Composable
fun InsertRowsScreenContent(
    state: InsertRowsScreenState,
    onRowsTextChange: (String) -> Unit,
    onNavigateNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                AppTitle("Insert Rows")

                Text(
                    text = "Enter the number of rows for your grid",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                AppTextField(
                    value = state.rowsText,
                    onValueChange = onRowsTextChange,
                    label = "Number of Rows"
                )

                AppButton(
                    text = "Continue",
                    onClick = onNavigateNext,
                    enabled = state.rowsText.isNotBlank() && state.rowsText.toIntOrNull() != null && state.rowsText.toInt() > 0
                )
            }
        }
    }
}

@Composable
fun InsertRowsScreen(
    onNavigateNext: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var state by remember { mutableStateOf(InsertRowsScreenState()) }

    InsertRowsScreenContent(
        state = state,
        onRowsTextChange = { state = state.copy(rowsText = it) },
        onNavigateNext = {
            val rows = state.rowsText.toIntOrNull() ?: 0
            if (rows > 0) {
                onNavigateNext(rows)
            }
        },
        modifier = modifier
    )
}