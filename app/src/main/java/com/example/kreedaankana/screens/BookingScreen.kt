package com.example.kreedaankana.screens

import android.app.DatePickerDialog
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.utils.NotificationHelper
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun BookingScreen(navController: NavController) {
    val context = LocalContext.current
    val userName = DummyData.currentUserName

    // --- STATE ---
    var selectedDate by remember { mutableStateOf(SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())) }
    var selectedSlots by remember { mutableStateOf(listOf<String>()) }
    var selectedDuration by remember { mutableStateOf(1) }
    var isLoading by remember { mutableStateOf(false) }

    val bookedByMap = remember { mutableStateMapOf<String, String>() }

    val slots = listOf(
        "06:00 AM", "07:00 AM", "08:00 AM", "09:00 AM",
        "10:00 AM", "11:00 AM", "12:00 PM", "01:00 PM",
        "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM",
        "06:00 PM", "07:00 PM", "08:00 PM", "09:00 PM"
    )

    fun sanitizeKey(key: String) = key.replace("/", "-").replace(":", "").replace(" ", "")

    // Load dummy booked slots for the selected date
    LaunchedEffect(selectedDate) {
        bookedByMap.clear()
        val dateKey = sanitizeKey(selectedDate)
        DummyData.bookedSlots[dateKey]?.forEach { (slot, name) ->
            bookedByMap[slot] = name
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Monochromatic background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0A0A0A),
                            Color(0xFF151515),
                            Color(0xFF0D0D0D)
                        )
                    )
                )
        )

        Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {

            // Header
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(28.dp).clickable { navController.popBackStack() })
                IconButton(onClick = {
                    val cal = Calendar.getInstance()
                    DatePickerDialog(context, { _, y, m, d ->
                        val c = Calendar.getInstance().apply { set(y, m, d) }
                        selectedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(c.time)
                        selectedSlots = emptyList()
                    }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
                }) {
                    Icon(Icons.Default.CalendarMonth, null, tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("BOOK YOUR SLOT", style = TextStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic, fontSize = 24.sp, color = Color.White))

            // --- 1. DATE SELECTOR ---
            Spacer(Modifier.height(16.dp))
            WeekDateSelector(selectedDate) {
                selectedDate = it
                selectedSlots = emptyList()
            }

            // --- 2. DURATION SELECTOR ---
            SlotHeader(title = "SELECT DURATION")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(1, 2, 3).forEach { hr ->
                    SelectableBox(
                        label = "$hr ${if(hr==1) "Hr" else "Hrs"}",
                        isSelected = selectedDuration == hr,
                        modifier = Modifier.weight(1f),
                        onSelect = { selectedDuration = hr; selectedSlots = emptyList() }
                    )
                }
            }

            // --- 3. TIME SLOTS GRID ---
            SlotHeader(title = "SELECT START TIME", showLegend = true)
            Column {
                slots.chunked(4).forEach { row ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { time ->
                            val bookedUser = bookedByMap[sanitizeKey(time)]
                            val isBooked = bookedUser != null
                            val isSelected = selectedSlots.contains(time)

                            val displayLabel = if (isBooked) "Booked by\n$bookedUser" else time

                            SelectableBox(
                                label = displayLabel,
                                subLabel = if(isBooked) null else "Available",
                                isSelected = isSelected,
                                isBooked = isBooked,
                                modifier = Modifier.weight(1f),
                                onSelect = {
                                    val idx = slots.indexOf(time)
                                    if (idx + selectedDuration <= slots.size) {
                                        val range = slots.subList(idx, idx + selectedDuration)
                                        if (!range.any { bookedByMap.containsKey(sanitizeKey(it)) }) {
                                            selectedSlots = range
                                        } else {
                                            Toast.makeText(context, "Conflict in slot range", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // --- 4. PROCEED BUTTON ---
            Button(
                onClick = {
                    if (selectedSlots.isEmpty()) {
                        Toast.makeText(context, "Select a slot", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    isLoading = true

                    // Book slots in dummy data
                    val dateKey = sanitizeKey(selectedDate)
                    val dateSlotsMap = DummyData.bookedSlots.getOrPut(dateKey) { mutableMapOf() }
                    selectedSlots.forEach { slot ->
                        val slotKey = sanitizeKey(slot)
                        dateSlotsMap[slotKey] = userName
                        bookedByMap[slotKey] = userName
                    }

                    val timeRange = "${selectedSlots.first()} - ${selectedSlots.last()}"

                    NotificationHelper.sendNotification(
                        userId = DummyData.currentUserId,
                        message = "Confirming your booking at Hampi Arena.",
                        type = "BOOKING",
                        slotTime = timeRange,
                        date = selectedDate,
                        username = userName
                    )

                    isLoading = false

                    val name = Uri.encode(userName)
                    val arena = Uri.encode("Hampi Arena")
                    val time = Uri.encode(timeRange)
                    val date = selectedDate.replace("/", "-")

                    val finalRoute = "challenge?userName=$name&arena=$arena&date=$date&time=$time"

                    navController.navigate(finalRoute) {
                        popUpTo("booking") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6D00)),
                shape = RoundedCornerShape(8.dp),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                } else {
                    Text("PROCEED TO BOOKING", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

// --- SUB-COMPOSABLES ---

@Composable
fun WeekDateSelector(selectedDate: String, onDateChange: (String) -> Unit) {
    val days = remember {
        val cal = Calendar.getInstance()
        val sdfFull = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val sdfDayName = SimpleDateFormat("EEE", Locale.getDefault())
        val sdfDayNum = SimpleDateFormat("dd", Locale.getDefault())
        (0..6).map {
            val res = Triple(sdfDayName.format(cal.time), sdfDayNum.format(cal.time), sdfFull.format(cal.time))
            cal.add(Calendar.DATE, 1)
            res
        }
    }

    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
        items(days) { (name, num, full) ->
            val isSelected = selectedDate == full
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) Color(0xFFFF6D00) else Color(0xFF1A1A1A).copy(0.7f))
                    .clickable { onDateChange(full) }
                    .padding(vertical = 12.dp, horizontal = 16.dp)
            ) {
                Text(name, color = if (isSelected) Color.White else Color.Gray, fontSize = 11.sp)
                Text(num, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SelectableBox(label: String, subLabel: String? = null, isSelected: Boolean, isBooked: Boolean = false, modifier: Modifier, onSelect: () -> Unit) {
    val stateColor = when {
        isBooked -> Color.Red
        isSelected -> Color(0xFFFF6D00)
        else -> Color.Green
    }
    Surface(
        modifier = modifier.height(65.dp).clip(RoundedCornerShape(8.dp)).clickable(enabled = !isBooked) { onSelect() },
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected || isBooked) stateColor else Color.White.copy(0.2f)),
        color = if (isSelected) stateColor.copy(0.2f) else Color(0xFF1A1A1A).copy(0.7f)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text(
                text = label,
                color = if(isBooked) Color.White else stateColor,
                fontSize = if(isBooked) 10.sp else 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 12.sp
            )
            subLabel?.let { Text(it, color = if (isBooked) Color.Red.copy(0.6f) else Color.Gray, fontSize = 10.sp) }
        }
    }
}

@Composable
fun SlotHeader(title: String, showLegend: Boolean = false) {
    Row(Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(title, color = Color.LightGray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        if (showLegend) {
            Row {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(8.dp).background(Color.Green, RoundedCornerShape(50)))
                    Text(" Available", color = Color.Gray, fontSize = 10.sp)
                }
                Spacer(Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(8.dp).background(Color.Red, RoundedCornerShape(50)))
                    Text(" Booked", color = Color.Gray, fontSize = 10.sp)
                }
            }
        }
    }
}