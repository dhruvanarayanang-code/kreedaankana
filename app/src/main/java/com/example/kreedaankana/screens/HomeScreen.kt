package com.example.kreedaankana.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.models.AppNotification
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// --- GROUNDS MODEL ---
data class Ground(val id: String, val name: String, val location: String, val accentColor: Color)

@Composable
fun HomeScreen(navController: NavController) {
    val userName = DummyData.currentUserName.ifEmpty { "Player" }
    val scope = rememberCoroutineScope()

    // --- NOTIFICATION STATES ---
    var showPopup by remember { mutableStateOf(false) }
    var latestPopupNotif by remember { mutableStateOf<AppNotification?>(null) }
    var unreadCount by remember { mutableIntStateOf(DummyData.notifications.size) }

    // Show a demo notification popup on first load
    LaunchedEffect(Unit) {
        if (DummyData.notifications.isNotEmpty()) {
            latestPopupNotif = DummyData.notifications.first()
            showPopup = true
            delay(5000)
            showPopup = false
        }
    }

    // --- GROUNDS DATA (monochromatic color-based) ---
    val grounds = remember {
        listOf(
            Ground("1", "HAMPI ARENA", "Hampi Village", Color(0xFF333333)),
            Ground("2", "VIJAYANAGAR TURF", "Hospet Central", Color(0xFF2A2A2A)),
            Ground("3", "RIVER SIDE GROUND", "Anegundi", Color(0xFF3A3A3A)),
            Ground("4", "EMPIRE FOOTBALL TURF", "Kamalapur Road", Color(0xFF252525))
        )
    }
    var selectedGround by remember { mutableStateOf(grounds[0]) }

    Box(modifier = Modifier.fillMaxSize()) {
        // MONOCHROMATIC BACKGROUND
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0D0D0D),
                            Color(0xFF1A1A1A),
                            Color(0xFF0F0F0F)
                        )
                    )
                )
        )

        // CONTENT LAYER
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

            // --- TOP NAVIGATION BAR ---
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("☰", color = Color.White, fontSize = 24.sp, modifier = Modifier.clickable { })
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row {
                        Text("    Kreeda-Ankana", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text("X", color = Color(0xFFFF7A00), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    }
                    Text("PLAY. COMPETE. WIN.", color = Color(0xFFFF7A00), fontSize = 10.sp)
                }
                Box(contentAlignment = Alignment.TopEnd) {
                    IconButton(
                        onClick = { unreadCount = 0; navController.navigate("notifications") },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Default.Notifications, "Notifications", tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                    if (unreadCount > 0) {
                        Box(modifier = Modifier.padding(top = 8.dp, end = 8.dp).size(10.dp).background(Color.Red, CircleShape).border(1.dp, Color.Black, CircleShape))
                    }
                }
            }

            // WELCOME HEADER
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text("Hello, $userName 👋", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("WIN MORE", style = TextStyle(color = Color(0xFFFF7A00), fontSize = 26.sp, fontWeight = FontWeight.Bold))
            }

            Spacer(Modifier.height(24.dp))

            // --- VERTICAL GROUNDS LIST ---
            Text("EXPLORE GROUNDS", color = Color.White, modifier = Modifier.padding(horizontal = 16.dp), fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                grounds.forEach { ground ->
                    val isSelected = selectedGround.id == ground.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedGround = ground },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFFF7A00) else Color(0xFF1A1A1A)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Monochromatic ground preview (color block instead of image)
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(
                                                ground.accentColor,
                                                ground.accentColor.copy(alpha = 0.5f)
                                            )
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    ground.name.take(2),
                                    color = Color.White.copy(0.6f),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 24.sp
                                )
                            }

                            Spacer(Modifier.width(16.dp))

                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = ground.name,
                                    color = if (isSelected) Color.Black else Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = ground.location,
                                    color = if (isSelected) Color.Black.copy(0.7f) else Color.Gray,
                                    fontSize = 12.sp
                                )
                            }

                            if (isSelected) {
                                Text("SELECTED", color = Color.Black, fontWeight = FontWeight.ExtraBold, fontSize = 10.sp)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(30.dp))

            // SELECTION ACTION CARD
            Card(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(Color(0xFF1A1A1A))
            ) {
                Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("SELECTED VENUE", color = Color(0xFFFF7A00), fontSize = 10.sp)
                        Text(selectedGround.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Button(
                        onClick = { navController.navigate("booking") },
                        colors = ButtonDefaults.buttonColors(Color(0xFFFF7A00)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("BOOK NOW", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(Modifier.height(100.dp))
        }

        // --- POP-UP NOTIFICATION ---
        AnimatedVisibility(
            visible = showPopup,
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 20.dp)
        ) {
            latestPopupNotif?.let { notif ->
                Card(
                    modifier = Modifier.fillMaxWidth(0.92f).clickable { showPopup = false; navController.navigate("notifications") },
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFF7A00)),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("🔔", fontSize = 20.sp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(notif.type.uppercase(), color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            Text(notif.message, color = Color.White, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}