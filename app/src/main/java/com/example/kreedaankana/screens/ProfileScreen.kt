package com.example.kreedaankana.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.data.ScoreRepository
import com.example.kreedaankana.DataStoreManager
import kotlinx.coroutines.launch

data class UserBooking(val dateKey: String = "", val slotKey: String = "", val time: String = "")

@Composable
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val dataStore = DataStoreManager(context)
    val scope = rememberCoroutineScope()
    val repo = remember { ScoreRepository() }

    var userName by remember { mutableStateOf(DummyData.currentUserName) }
    var userEmail by remember { mutableStateOf(DummyData.currentUserEmail) }
    var matches by remember { mutableStateOf(0) }
    var wins by remember { mutableStateOf(0) }

    val userBookings = remember {
        mutableStateListOf<UserBooking>().apply {
            DummyData.userBookings.forEach { add(UserBooking(it.dateKey, it.slotKey, it.time)) }
        }
    }
    var bookingToDelete by remember { mutableStateOf<UserBooking?>(null) }

    LaunchedEffect(Unit) {
        dataStore.userData.collect { userName = it["name"].orEmpty().ifEmpty { DummyData.currentUserName }; userEmail = it["email"].orEmpty().ifEmpty { DummyData.currentUserEmail } }
    }

    LaunchedEffect(Unit) {
        repo.observeScores { list -> matches = list.size; wins = list.count { it.winner == userName } }
    }

    val winRate = if (matches == 0) 0 else (wins * 100) / matches

    if (bookingToDelete != null) {
        AlertDialog(
            onDismissRequest = { bookingToDelete = null },
            containerColor = Color(0xFF1E1E1E),
            title = { Text("Cancel Booking?", color = Color.White) },
            text = { Text("Are you sure you want to cancel your slot for ${bookingToDelete?.dateKey} at ${bookingToDelete?.time}?", color = Color.LightGray) },
            confirmButton = {
                TextButton(onClick = {
                    val b = bookingToDelete ?: return@TextButton
                    userBookings.remove(b)
                    DummyData.userBookings.removeAll { it.dateKey == b.dateKey && it.slotKey == b.slotKey }
                    Toast.makeText(context, "Cancelled successfully", Toast.LENGTH_SHORT).show()
                    bookingToDelete = null
                }) { Text("Confirm", color = Color.Red, fontWeight = FontWeight.Bold) }
            },
            dismissButton = { TextButton(onClick = { bookingToDelete = null }) { Text("Keep Booking", color = Color.White) } }
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF0D0D0D), Color(0xFF181818), Color(0xFF0A0A0A))))) {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(90.dp).background(Color.Gray.copy(0.3f), CircleShape).border(2.dp, Color(0xFFFF7A00), CircleShape), contentAlignment = Alignment.Center) { Text("👤", fontSize = 40.sp) }
                Spacer(Modifier.height(10.dp))
                Text(userName.ifEmpty { "Player" }, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(userEmail, color = Color.Gray, fontSize = 14.sp)
            }
            Spacer(Modifier.height(24.dp))
            Card(colors = CardDefaults.cardColors(Color.White.copy(0.1f)), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) { Text(matches.toString(), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold); Text("Matches", color = Color.Gray, fontSize = 12.sp) }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) { Text(wins.toString(), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold); Text("Wins", color = Color.Gray, fontSize = 12.sp) }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) { Text("$winRate%", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold); Text("Win Rate", color = Color.Gray, fontSize = 12.sp) }
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("Active Bookings", color = Color(0xFFFF7A00), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(10.dp))
            if (userBookings.isEmpty()) { Text("No upcoming matches.", color = Color.Gray, fontSize = 13.sp) }
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(userBookings) { booking ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(Color.White.copy(0.05f)), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                            Column { Text(booking.dateKey, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold); Text(booking.time, color = Color.LightGray, fontSize = 12.sp) }
                            IconButton(onClick = { bookingToDelete = booking }) { Icon(Icons.Default.Delete, "Cancel", tint = Color.Red.copy(0.7f)) }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    scope.launch { dataStore.logout() }
                    DummyData.isLoggedIn = false
                    navController.navigate("login") { popUpTo("home") { inclusive = true } }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(Color.Red.copy(0.8f)),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Logout", fontWeight = FontWeight.Bold) }
        }
    }
}