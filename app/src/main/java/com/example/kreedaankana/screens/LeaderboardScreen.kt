package com.example.kreedaankana.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.kreedaankana.data.ScoreRepository

@Composable
fun LeaderboardScreen(navController: NavController) {

    val repo = remember { ScoreRepository() }
    val leaderboard = remember { mutableStateMapOf<String, Int>() }

    LaunchedEffect(Unit) {
        repo.observeScores { list ->
            leaderboard.clear()
            list.forEach {
                val win = it.winner
                if (win.isNotEmpty() && win != "Draw") {
                    leaderboard[win] = (leaderboard[win] ?: 0) + 1
                }
            }
        }
    }

    val sorted = leaderboard.toList().sortedByDescending { it.second }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        Text(
            "← Back",
            color = Color.White,
            modifier = Modifier.clickable { navController.popBackStack() }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "🏆 LEADERBOARD",
            color = Color(0xFFFF7A00),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            itemsIndexed(sorted) { index, (team, wins) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(Color.DarkGray.copy(0.6f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${index + 1}. $team", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("$wins Wins", color = Color.Green)
                    }
                }
            }
        }
    }
}