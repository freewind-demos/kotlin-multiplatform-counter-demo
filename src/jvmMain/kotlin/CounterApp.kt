package com.example

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.singleWindowApplication

fun main() = singleWindowApplication(
    title = "Counter - Kotlin Multiplatform"
) {
    CounterApp()
}

@Composable
fun CounterApp() {
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Click the button to increase:",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Surface(
            modifier = Modifier.padding(horizontal = 40.dp, vertical = 20.dp),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primaryContainer,
            tonalElevation = 2.dp
        ) {
            Text(
                text = "$count",
                modifier = Modifier.padding(horizontal = 40.dp, vertical = 20.dp),
                fontSize = 72.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { count++ },
            modifier = Modifier.padding(horizontal = 32.dp, vertical = 16.dp)
        ) {
            Text("Add", fontSize = 18.sp)
        }
    }
}