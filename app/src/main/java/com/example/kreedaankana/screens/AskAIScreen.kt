package com.example.kreedaankana.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreedaankana.ai.KreedaAI

@Composable
fun AskAIScreen() {

    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Ask Kreeda AI 🤖", fontSize = 22.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // 🔥 Quick buttons
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            Button(onClick = { question = "How to book slot?" }) {
                Text("Book Slot")
            }

            Button(onClick = { question = "What is challenge?" }) {
                Text("Challenge")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = question,
            onValueChange = { question = it },
            placeholder = { Text("Ask something...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (question.isNotEmpty()) {
                    isLoading = true
                    KreedaAI.askAI(question) {
                        answer = it
                        isLoading = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ask AI")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else {
            Text(answer)
        }
    }
}