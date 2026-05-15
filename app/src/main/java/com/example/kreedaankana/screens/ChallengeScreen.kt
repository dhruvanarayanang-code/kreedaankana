package com.example.kreedaankana.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengeScreen(
    navController: NavController,
    userName: String?,
    arena: String?,
    date: String?,
    time: String?
) {
    val context = LocalContext.current
    val currentUser = DummyData.currentUserName

    // --- STATE ---
    val isFromBooking = !userName.isNullOrEmpty() && !arena.isNullOrEmpty()
    var showPopup by remember { mutableStateOf(isFromBooking) }
    var teamName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var selectedSport by remember { mutableStateOf("Cricket") }
    var loading by remember { mutableStateOf(false) }

    // Suggestion states
    var isPromptsExpanded by remember { mutableStateOf(false) }
    var isKannadaExpanded by remember { mutableStateOf(false) }

    val customPrompts = listOf(
        "Hey! up for quick match today? let's see who got the skills.",
        "Think you can beat me? Let's find out on the field.",
        "Come Play! I need an easy win today.",
        "Planning a game this evening, want to come?"
    )

    val kannadaPrompts = listOf(
        "Aye maga, ivattu match ide... bartiya illa?🔥",
        "Naanu ready... neenu ready na? Ground alli settle madona 😎",
        "Nin vs nan... yaaru boss nodona 🏆",
        "Baa guru, excuses beda... ivattu game fix 💪",
        "Ivattu match compulsory... dodge madbeda maga 😂"
    )

    if (isFromBooking) {
        LaunchedEffect(Unit) { delay(5000); showPopup = false }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Monochromatic background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF0D0D0D), Color(0xFF181818), Color(0xFF0A0A0A))
                    )
                )
        )

        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
            Text("POST A CHALLENGE", color = Color(0xFFFF7A00), fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(20.dp))

            Text("TEAM NAME", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = teamName, onValueChange = { teamName = it },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = Color(0xFFFF7A00))
            )

            Spacer(Modifier.height(20.dp))

            Text("SELECT SPORT", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Cricket", "Volleyball", "Football").forEach { sport ->
                    val isSelected = selectedSport == sport
                    Surface(
                        modifier = Modifier.weight(1f).height(45.dp).clickable { selectedSport = sport },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) Color(0xFFFF7A00) else Color.White.copy(0.1f),
                        border = BorderStroke(1.dp, if (isSelected) Color.Transparent else Color.White.copy(0.2f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(sport, color = if (isSelected) Color.Black else Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text("CHALLENGE MESSAGE", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = message, onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth().height(100.dp).padding(top = 8.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = Color(0xFFFF7A00))
            )

            Spacer(Modifier.height(12.dp))

            // --- ENGLISH QUICK SUGGESTIONS ---
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { isPromptsExpanded = !isPromptsExpanded },
                color = Color.White.copy(0.2f),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.White.copy(0.3f))
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Use Quick Suggestions", color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Icon(imageVector = if (isPromptsExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.White)
                }
            }

            AnimatedVisibility(visible = isPromptsExpanded) {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    customPrompts.forEach { prompt ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable {
                                message = prompt
                                isPromptsExpanded = false
                            },
                            color = Color.White.copy(0.15f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(prompt, color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // --- KANNADA SLANG SUGGESTIONS ---
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { isKannadaExpanded = !isKannadaExpanded },
                color = Color.White.copy(0.2f),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.White.copy(0.3f))
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Kannada Slang Suggestions", color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Icon(imageVector = if (isKannadaExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.White)
                }
            }

            AnimatedVisibility(visible = isKannadaExpanded) {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    kannadaPrompts.forEach { prompt ->
                        Surface(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable {
                                message = prompt
                                isKannadaExpanded = false
                            },
                            color = Color.White.copy(0.15f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(prompt, color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = {
                    if (teamName.isEmpty() || message.isEmpty()) {
                        Toast.makeText(context, "Fill all details", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    loading = true

                    val today = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
                    val challengeDate = date ?: today

                    val challengeId = "c${System.currentTimeMillis()}"
                    val newChallenge = DummyData.DummyChallenge(
                        id = challengeId,
                        teamName = teamName,
                        message = message,
                        sport = selectedSport,
                        arena = arena ?: "Hampi Arena",
                        date = challengeDate,
                        time = time ?: "",
                        creatorId = DummyData.currentUserId,
                        creatorName = userName ?: currentUser
                    )

                    DummyData.challenges.add(newChallenge)
                    loading = false
                    navController.navigate("challengeList") { popUpTo("challenge") { inclusive = true } }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6D00)),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (loading) CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(24.dp))
                else Text("POST CHALLENGE", fontWeight = FontWeight.Bold, color = Color.Black)
            }
        }

        if (isFromBooking) {
            AnimatedVisibility(visible = showPopup, enter = slideInVertically { -it } + fadeIn(), exit = slideOutVertically { -it } + fadeOut(), modifier = Modifier.align(Alignment.TopCenter).padding(top = 20.dp)) {
                Card(modifier = Modifier.fillMaxWidth(0.92f).padding(8.dp).clickable { showPopup = false }, colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)), shape = RoundedCornerShape(16.dp)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(40.dp).background(Color(0xFF4CAF50).copy(0.2f), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) { Text("📅") }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Slot Booked ✅", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("$arena | $time", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}