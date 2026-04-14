package com.example.a211590_hadif_drnazatul_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Lab3Theme {
                GrammarlyStyleApp()
            }
        }
    }
}

@Composable

fun Lab3Theme(content: @Composable () -> Unit) {

    val colorScheme = lightColorScheme(
        primary = Color(0xFF00C853),
        onPrimary = Color.White,
        background = Color(0xFF0D1B2A),
        surface = Color(0xFF1B3B5F),
        onSurface = Color.White
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}

@Composable
fun GrammarlyStyleApp() {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = { BottomNavBar() }
    ) { padding ->
        MainContent(modifier = Modifier.padding(padding))
    }
}

@Composable
fun MainContent(modifier: Modifier = Modifier) {

    var titleInput by remember { mutableStateOf("") }
    var generatedText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ThesiSmart", color = Color.White, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Documents",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))


        Card(
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    "Enter Thesis Title",
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = titleInput,
                    onValueChange = { titleInput = it },
                    placeholder = { Text("e.g. AI in Education") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        generatedText = generateThesis(titleInput)
                        expanded = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Generate Thesis")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        if (generatedText.isNotEmpty()) {

            Card(
                onClick = { expanded = !expanded },
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        "Generated Thesis",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    AnimatedVisibility(visible = expanded) {
                        Text(
                            text = generatedText,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}


fun generateThesis(title: String): String {
    if (title.isBlank()) return "Please enter a title."

    return """
CHAPTER 1: INTRODUCTION

1.1 Background of Study
This study focuses on "$title". The purpose of this research is to explore and analyze the topic.

1.2 Problem Statement
Students often face difficulties understanding "$title", which affects their academic performance.

1.3 Objectives
- To study "$title"
- To identify challenges
- To propose solutions
    """.trimIndent()
}

@Composable
fun BottomNavBar() {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {

        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Edit, contentDescription = null) },
            label = { Text("Write") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text("Insights") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Account") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    Lab3Theme {
        GrammarlyStyleApp()
    }
}
