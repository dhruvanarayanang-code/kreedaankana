package com.example.kreedaankana.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.kreedaankana.data.DummyData
import java.text.SimpleDateFormat
import java.util.*

data class Message(
    val senderId: String = "",
    val text: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false
)

@Composable
fun ChallengeChatScreen(navController: NavController, challengeId: String) {
    val userId = DummyData.currentUserId
    val chatData = DummyData.chatMessages.getOrPut(challengeId) { mutableListOf() }
    val messages = remember {
        mutableStateListOf<Message>().apply {
            chatData.forEach { add(Message(it.senderId, it.text, it.timestamp, it.isRead)) }
        }
    }
    var replyText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    var isEngExpanded by remember { mutableStateOf(false) }
    var isKndExpanded by remember { mutableStateOf(false) }

    val engPrompts = listOf(
        "Challenge accepted 😎 Don't cry when I steal the win today.",
        "Easy win? That confidence is dangerous 😂 See you on the field!",
        "I'm in! Hope your skills are as strong as your trash talk 😁.",
        "Perfect 😏 See you on the field!"
    )
    val kndPrompts = listOf(
        "Baa maga 😎 ivattu yaaru real player anta gothagutte.",
        "Ready guru 🔥 but match aadmele excuse kodbeda aytha? 😂",
        "Nan level ge baroke swalpa practice madko maga 😏🏆",
        "Dodge aa? Naan bartini maga 🔥 ground alli settle madona 💪"
    )

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.size - 1)
    }

    fun sendMsg(text: String) {
        val msg = Message(userId, text, System.currentTimeMillis(), false)
        messages.add(msg)
        chatData.add(DummyData.DummyChatMessage(userId, text, msg.timestamp, false))
    }

    Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF0D0D0D), Color(0xFF181818), Color(0xFF0A0A0A))))) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("← Back", color = Color.White, modifier = Modifier.clickable { navController.popBackStack() })
                Spacer(Modifier.width(16.dp))
                Text("MATCH CHAT", color = Color(0xFFFF7A00), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(16.dp))

            LazyColumn(state = listState, modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(messages) { msg ->
                    val isMe = msg.senderId == userId
                    val tf = SimpleDateFormat("hh:mm a", Locale.getDefault())
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start) {
                        Box(Modifier.background(if (isMe) Color(0xFFFF7A00) else Color(0xFF2B2B2B), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 8.dp)) {
                            Column {
                                Text(msg.text, color = Color.White, fontSize = 15.sp)
                                Row(Modifier.align(Alignment.End).padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(tf.format(Date(msg.timestamp)), color = Color.White.copy(0.6f), fontSize = 10.sp)
                                    if (isMe) { Spacer(Modifier.width(4.dp)); Icon(Icons.Default.DoneAll, null, Modifier.size(14.dp), tint = if (msg.isRead) Color(0xFF00E5FF) else Color.White.copy(0.6f)) }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            // English suggestions
            Surface(Modifier.fillMaxWidth().clickable { isEngExpanded = !isEngExpanded }, color = Color.White.copy(0.2f), shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, Color.White.copy(0.3f))) {
                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) { Text("English Suggestions", color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f)); Icon(if (isEngExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.White) }
            }
            AnimatedVisibility(isEngExpanded) { Column(Modifier.fillMaxWidth().padding(top = 4.dp)) { engPrompts.forEach { p -> Surface(Modifier.fillMaxWidth().padding(vertical = 2.dp).clickable { sendMsg(p); isEngExpanded = false }, color = Color.White.copy(0.15f), shape = RoundedCornerShape(8.dp)) { Text(p, color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(12.dp)) } } } }
            Spacer(Modifier.height(8.dp))
            // Kannada suggestions
            Surface(Modifier.fillMaxWidth().clickable { isKndExpanded = !isKndExpanded }, color = Color.White.copy(0.2f), shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, Color.White.copy(0.3f))) {
                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) { Text("Kannada Suggestions", color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f)); Icon(if (isKndExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.White) }
            }
            AnimatedVisibility(isKndExpanded) { Column(Modifier.fillMaxWidth().padding(top = 4.dp)) { kndPrompts.forEach { p -> Surface(Modifier.fillMaxWidth().padding(vertical = 2.dp).clickable { sendMsg(p); isKndExpanded = false }, color = Color.White.copy(0.15f), shape = RoundedCornerShape(8.dp)) { Text(p, color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(12.dp)) } } } }
            Spacer(Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(Modifier.weight(1f), color = Color.White, shape = RoundedCornerShape(25.dp)) {
                    BasicTextField(replyText, { replyText = it }, Modifier.padding(horizontal = 16.dp, vertical = 12.dp), textStyle = LocalTextStyle.current.copy(color = Color.Black))
                }
                Spacer(Modifier.width(8.dp))
                IconButton(onClick = { if (replyText.trim().isNotEmpty()) { sendMsg(replyText.trim()); replyText = "" } }, Modifier.background(Color(0xFFFF7A00), RoundedCornerShape(50)).size(48.dp)) {
                    Icon(androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_send), "Send", tint = Color.White)
                }
            }
        }
    }
}