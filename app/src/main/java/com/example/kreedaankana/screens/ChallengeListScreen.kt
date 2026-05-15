package com.example.kreedaankana.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData

//////////////////////////////////////////////////////
// DATA MODEL
//////////////////////////////////////////////////////
data class Challenge(
    val id: String = "",
    val teamName: String = "",
    val sport: String = "",
    val message: String = "",
    val status: String = "OPEN",
    val creatorId: String = "",
    val acceptedBy: String = ""
)

//////////////////////////////////////////////////////
// SCREEN
//////////////////////////////////////////////////////
@Composable
fun ChallengeListScreen(navController: NavController) {

    val context = LocalContext.current
    val userId = DummyData.currentUserId

    // Convert DummyData challenges to the Challenge model
    val challengeList = remember {
        mutableStateListOf<Challenge>().apply {
            DummyData.challenges.forEach { dc ->
                add(Challenge(
                    id = dc.id,
                    teamName = dc.teamName,
                    sport = dc.sport,
                    message = dc.message,
                    status = dc.status,
                    creatorId = dc.creatorId,
                    acceptedBy = dc.acceptedBy
                ))
            }
        }
    }

    // Refresh list when returning to this screen
    LaunchedEffect(DummyData.challenges.size) {
        challengeList.clear()
        DummyData.challenges.forEach { dc ->
            challengeList.add(Challenge(
                id = dc.id,
                teamName = dc.teamName,
                sport = dc.sport,
                message = dc.message,
                status = dc.status,
                creatorId = dc.creatorId,
                acceptedBy = dc.acceptedBy
            ))
        }
    }

    //////////////////////////////////////////////////////
    // UI
    //////////////////////////////////////////////////////
    Box(modifier = Modifier.fillMaxSize()) {

        // Monochromatic background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF0D0D0D), Color(0xFF1A1A1A), Color(0xFF0F0F0F))
                    )
                )
        )

        //////////////////////////////////////////
        // MAIN CONTENT
        //////////////////////////////////////////
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                "← Back",
                color = Color.White,
                modifier = Modifier.clickable { navController.popBackStack() }
            )

            Text(
                "CHALLENGE BOARD",
                color = Color(0xFFFF7A00),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                items(challengeList.reversed()) { challenge ->

                    val isMine = challenge.creatorId == userId
                    val isAccepted = challenge.status == "ACCEPTED"
                    val isAcceptor = challenge.acceptedBy == userId

                    val canChat =
                        isAccepted && (isMine || isAcceptor)

                    //////////////////////////////////////////
                    // CARD
                    //////////////////////////////////////////
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (canChat) {
                                    navController.navigate("chat/${challenge.id}")
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Wait until accepted",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color.DarkGray.copy(alpha = 0.6f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (!isAccepted) Color(0xFFFF7A00) else Color.Gray
                        )
                    ) {

                        Column(modifier = Modifier.padding(14.dp)) {

                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text(
                                    challenge.sport.uppercase(),
                                    color = Color(0xFFFF7A00),
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    challenge.status,
                                    color = if (!isAccepted) Color.Green else Color.Red
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                "Team: ${challenge.teamName}",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                challenge.message,
                                color = Color.LightGray
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            //////////////////////////////////////////
                            // ACTION
                            //////////////////////////////////////////
                            when {

                                isMine && !isAccepted -> {
                                    Text(
                                        "Waiting for opponent...",
                                        color = Color.Gray,
                                        modifier = Modifier.align(Alignment.End)
                                    )
                                }

                                isMine && isAccepted -> {
                                    Button(
                                        onClick = {
                                            navController.navigate("chat/${challenge.id}")
                                        },
                                        modifier = Modifier.align(Alignment.End)
                                    ) {
                                        Text("CHAT 💬")
                                    }
                                }

                                !isMine && !isAccepted -> {
                                    Button(
                                        onClick = {
                                            // Accept challenge in dummy data
                                            val idx = DummyData.challenges.indexOfFirst { it.id == challenge.id }
                                            if (idx >= 0) {
                                                DummyData.challenges[idx] = DummyData.challenges[idx].copy(
                                                    status = "ACCEPTED",
                                                    acceptedBy = userId
                                                )
                                            }

                                            // Update local list
                                            val localIdx = challengeList.indexOfFirst { it.id == challenge.id }
                                            if (localIdx >= 0) {
                                                challengeList[localIdx] = challengeList[localIdx].copy(
                                                    status = "ACCEPTED",
                                                    acceptedBy = userId
                                                )
                                            }

                                            Toast.makeText(
                                                context,
                                                "Accepted ⚔️",
                                                Toast.LENGTH_SHORT
                                            ).show()

                                            navController.navigate("chat/${challenge.id}")
                                        },
                                        modifier = Modifier.align(Alignment.End)
                                    ) {
                                        Text("ACCEPT & REPLY ⚔️")
                                    }
                                }

                                isAcceptor -> {
                                    Button(
                                        onClick = {
                                            navController.navigate("chat/${challenge.id}")
                                        },
                                        modifier = Modifier.align(Alignment.End)
                                    ) {
                                        Text("OPEN CHAT 💬")
                                    }
                                }

                                else -> {
                                    Text(
                                        "Match already taken",
                                        color = Color.White,
                                        modifier = Modifier.align(Alignment.End)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        //////////////////////////////////////////
        // FLOAT BUTTON
        //////////////////////////////////////////
        FloatingActionButton(
            onClick = {
                navController.navigate("challenge")
            },
            containerColor = Color(0xFFFF7A00),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
        ) {
            Text("+", color = Color.White, fontSize = 22.sp)
        }
    }
}