package com.example.kreedaankana.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.kreedaankana.DataStoreManager
import kotlinx.coroutines.launch

@Composable
fun TeamScreen(navController: NavController) {

    val context = LocalContext.current
    val dataStore = remember { DataStoreManager(context) }
    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var teamName by remember { mutableStateOf("") }
    var selectedSport by remember { mutableStateOf("Cricket") }

    // 🔥 Dynamic player list
    val players = remember { mutableStateListOf<String>() }
    var playerInput by remember { mutableStateOf("") }

    val sports = listOf("Cricket", "Football", "Volleyball")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F2027),
                        Color(0xFF203A43),
                        Color(0xFF2C5364)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "👥 Team Setup",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 👤 Your Name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = textFieldColors()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 👥 Team Name
            OutlinedTextField(
                value = teamName,
                onValueChange = { teamName = it },
                label = { Text("Team Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = textFieldColors()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🏏 Sport
            Text("Select Sport", color = Color.White)

            sports.forEach { sport ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedSport == sport,
                        onClick = { selectedSport = sport }
                    )
                    Text(sport, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 👥 Add Players
            Text("Add Players", color = Color.White)

            Row {
                OutlinedTextField(
                    value = playerInput,
                    onValueChange = { playerInput = it },
                    label = { Text("Player Name") },
                    modifier = Modifier.weight(1f),
                    colors = textFieldColors()
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (playerInput.isNotBlank()) {
                            players.add(playerInput)
                            playerInput = ""
                        }
                    }
                ) {
                    Text("+")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Player List
            players.forEach { player ->
                Text("• $player", color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🚀 SAVE & CONTINUE
            Button(
                onClick = {
                    if (name.isNotBlank() && teamName.isNotBlank()) {

                        scope.launch {
                            dataStore.saveTeamData(
                                name = name,
                                team = teamName,
                                sport = selectedSport,
                                players = players.joinToString(",")
                            )
                        }

                        navController.navigate("home") {
                            popUpTo("team") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Continue 🚀")
            }
        }
    }
}

// 🎨 Reusable colors
@Composable
fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedBorderColor = Color.White,
    unfocusedBorderColor = Color.LightGray,
    focusedLabelColor = Color.White,
    unfocusedLabelColor = Color.LightGray,
    cursorColor = Color.White
)