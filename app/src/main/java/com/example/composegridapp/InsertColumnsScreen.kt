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

data class InsertColumnsScreenState(
    val columnsText: String = ""
)

@Composable
fun InsertColumnsScreenContent(
    state: InsertColumnsScreenState,
    onColumnsTextChange: (String) -> Unit,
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
                AppTitle("Insert Columns")

                Text(
                    text = "Enter the number of columns for your grid",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                AppTextField(
                    value = state.columnsText,
                    onValueChange = onColumnsTextChange,
                    label = "Number of Columns"
                )

                AppButton(
                    text = "Create Grid",
                    onClick = onNavigateNext,
                    enabled = state.columnsText.isNotBlank() && state.columnsText.toIntOrNull() != null && state.columnsText.toInt() > 0
                )
            }
        }
    }
}

@Composable
fun InsertColumnsScreen(
    onNavigateNext: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var state by remember { mutableStateOf(InsertColumnsScreenState()) }

    InsertColumnsScreenContent(
        state = state,
        onColumnsTextChange = { state = state.copy(columnsText = it) },
        onNavigateNext = {
            val columns = state.columnsText.toIntOrNull() ?: 0
            if (columns > 0) {
                onNavigateNext(columns)
            }
        },
        modifier = modifier
    )
}