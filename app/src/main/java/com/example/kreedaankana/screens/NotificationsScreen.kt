package com.example.kreedaankana.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.models.AppNotification

@Composable
fun NotificationsScreen(navController: NavController) {
    val notificationList = remember {
        mutableStateListOf<AppNotification>().apply { addAll(DummyData.notifications) }
    }
    var selectedNotif by remember { mutableStateOf<AppNotification?>(null) }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF121212))) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("← Back", color = Color.White, modifier = Modifier.clickable { navController.popBackStack() })
            Spacer(Modifier.height(20.dp))
            Text("NOTIFICATIONS", color = Color(0xFFFF7A00), fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Spacer(Modifier.height(16.dp))

            if (notificationList.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("No notifications yet", color = Color.Gray) }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(notificationList.sortedByDescending { it.timestamp }) { item ->
                    Card(Modifier.fillMaxWidth().clickable { selectedNotif = item }, colors = CardDefaults.cardColors(containerColor = Color.White.copy(0.08f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(item.type.uppercase(), color = Color(0xFFFF7A00), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                Text(item.message, color = Color.White, fontSize = 14.sp, maxLines = 1)
                            }
                            IconButton(onClick = {
                                notificationList.remove(item)
                                DummyData.notifications.removeAll { it.id == item.id }
                            }) { Icon(Icons.Default.Delete, null, tint = Color.Red.copy(0.5f)) }
                        }
                    }
                }
            }
        }

        if (selectedNotif != null) {
            Dialog(onDismissRequest = { selectedNotif = null }) {
                Card(Modifier.fillMaxWidth(0.95f).wrapContentHeight(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFFF7A00))) {
                    Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) { Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.clickable { selectedNotif = null }) }
                        val title = when (selectedNotif!!.type.uppercase()) { "BOOKING" -> "Booking Confirmed ✅"; "CHALLENGE" -> "Challenge Accepted ⚔️"; "ARRIVING" -> "On My Way! 🏃"; "MESSAGE" -> "New Message 💬"; else -> "Update" }
                        Text(title, color = Color.White.copy(0.8f), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(Modifier.height(12.dp))
                        Text(selectedNotif!!.message, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider(color = Color.White.copy(0.3f))
                        Spacer(Modifier.height(16.dp))
                        when (selectedNotif!!.type.uppercase()) {
                            "BOOKING" -> { DetailItem("Player", selectedNotif!!.username); DetailItem("Date", selectedNotif!!.date); DetailItem("Slot", selectedNotif!!.slotTime) }
                            "CHALLENGE" -> { DetailItem("Opponent", selectedNotif!!.username); DetailItem("Status", "Accepted") }
                            "ARRIVING" -> { DetailItem("Player", selectedNotif!!.username); DetailItem("ETA", selectedNotif!!.arrivalTime) }
                            else -> { DetailItem("From", selectedNotif!!.username) }
                        }
                        Spacer(Modifier.height(24.dp))
                        Button(onClick = { selectedNotif = null }, colors = ButtonDefaults.buttonColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp)) { Text("CLOSE", color = Color(0xFFFF7A00), fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    if (value.isNotEmpty()) {
        Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = Color.White.copy(0.7f), fontSize = 14.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}