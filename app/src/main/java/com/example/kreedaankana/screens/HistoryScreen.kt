package com.example.kreedaankana.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreedaankana.data.DummyData

data class BookingModel(
    val userId: String = "",
    val slots: List<String> = emptyList(),
    val total: Int = 0
)

@Composable
fun HistoryScreen() {

    // Dummy booking history
    val bookings = remember {
        mutableStateListOf(
            BookingModel(DummyData.currentUserId, listOf("09:00 AM", "10:00 AM"), 500),
            BookingModel(DummyData.currentUserId, listOf("04:00 PM", "05:00 PM"), 500)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {

        Text("MY BOOKINGS", color = Color(0xFFFF8C00), fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(bookings) { booking ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1E1E1E)
                    )
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            "Slots: ${booking.slots.joinToString()}",
                            color = Color.White
                        )

                        Text(
                            "Total: ₹${booking.total}",
                            color = Color(0xFFFF8C00)
                        )
                    }
                }
            }
        }
    }
}