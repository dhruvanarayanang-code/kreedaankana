package com.example.kreedaankana.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kreedaankana.data.ScoreRepository
import com.example.kreedaankana.models.*

data class PlayerEntry(var name: String = "", var score: String = "")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScoreWallScreen(navController: NavController) {
    val repo = remember { ScoreRepository() }
    val context = LocalContext.current
    val scores = remember { mutableStateListOf<MatchResult>() }
    val leaderboard = remember { mutableStateMapOf<String, Int>() }
    var selectedTab by remember { mutableStateOf(0) }
    var sport by remember { mutableStateOf("Cricket") }
    var loading by remember { mutableStateOf(false) }
    var teamA by remember { mutableStateOf("") }
    var teamB by remember { mutableStateOf("") }
    var aWickets by remember { mutableStateOf("") }
    var aOvers by remember { mutableStateOf("") }
    var bWickets by remember { mutableStateOf("") }
    var bOvers by remember { mutableStateOf("") }
    val playersA = remember { mutableStateListOf(PlayerEntry()) }
    val playersB = remember { mutableStateListOf(PlayerEntry()) }
    var aMainScore by remember { mutableStateOf("") }
    var bMainScore by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        repo.observeScores { list ->
            scores.clear(); scores.addAll(list)
            leaderboard.clear()
            list.forEach { val win = it.winner; if (win.isNotEmpty() && win != "Draw") leaderboard[win] = (leaderboard[win] ?: 0) + 1 }
        }
    }

    val sortedLeaderboard = leaderboard.toList().sortedByDescending { it.second }

    Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(0.85f), Color.Black.copy(0.95f))))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(40.dp))
            Text("SCORE WALL", color = Color(0xFFFF7A00), fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(24.dp))
            ModernTabRow(selectedTab) { selectedTab = it }
            Spacer(Modifier.height(24.dp))

            if (selectedTab == 0) {
                Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                    SportSelector(sport) { sport = it }
                    Spacer(Modifier.height(24.dp))
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            TeamCard(Modifier.weight(1f), "TEAM A", teamA, { teamA = it }, aMainScore, { aMainScore = it }, aWickets, { aWickets = it }, aOvers, { aOvers = it }, playersA, Color(0xFFFF7A00), sport)
                            TeamCard(Modifier.weight(1f), "TEAM B", teamB, { teamB = it }, bMainScore, { bMainScore = it }, bWickets, { bWickets = it }, bOvers, { bOvers = it }, playersB, Color(0xFFBB86FC), sport)
                        }
                        Surface(Modifier.size(42.dp).padding(top = 40.dp), shape = CircleShape, color = Color(0xFF222222), border = BorderStroke(2.dp, Color(0xFFFF7A00)), shadowElevation = 8.dp) {
                            Box(contentAlignment = Alignment.Center) { Text("VS", color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp) }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = {
                            if (teamA.isEmpty() || teamB.isEmpty()) return@Button
                            loading = true
                            val batsmenA = playersA.map { Batsman(it.name, it.score.toIntOrNull() ?: 0) }
                            val batsmenB = playersB.map { Batsman(it.name, it.score.toIntOrNull() ?: 0) }
                            val cricketData = if (sport == "Cricket") CricketDetails(aMainScore.toIntOrNull() ?: 0, aWickets.toIntOrNull() ?: 0, aOvers.toDoubleOrNull() ?: 0.0, bMainScore.toIntOrNull() ?: 0, bWickets.toIntOrNull() ?: 0, bOvers.toDoubleOrNull() ?: 0.0, batsmenA, batsmenB) else null
                            val matchId = "m${System.currentTimeMillis()}"
                            val match = MatchResult(matchId, sport, teamA, teamB, if (sport == "Cricket") "$aMainScore/$aWickets vs $bMainScore/$bWickets" else "$aMainScore - $bMainScore", if ((aMainScore.toIntOrNull() ?: 0) > (bMainScore.toIntOrNull() ?: 0)) teamA else teamB, System.currentTimeMillis(), MatchDetails(cricket = cricketData))
                            repo.addScore(match)
                            scores.clear(); scores.addAll(com.example.kreedaankana.data.DummyData.matchResults)
                            leaderboard.clear(); scores.forEach { val win = it.winner; if (win.isNotEmpty() && win != "Draw") leaderboard[win] = (leaderboard[win] ?: 0) + 1 }
                            loading = false
                            teamA = ""; teamB = ""; aMainScore = ""; bMainScore = ""; aWickets = ""; bWickets = ""; aOvers = ""; bOvers = ""
                            playersA.clear(); playersA.add(PlayerEntry()); playersB.clear(); playersB.add(PlayerEntry())
                            Toast.makeText(context, "Score Posted!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp).shadow(12.dp, RoundedCornerShape(18.dp)),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7A00)),
                        shape = RoundedCornerShape(18.dp)
                    ) { if (loading) CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(24.dp)) else Text("POST RESULT", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black) }
                    Spacer(Modifier.height(32.dp))
                    scores.reversed().forEach { HistoryItem(it) }
                    Spacer(Modifier.height(24.dp))
                }
            } else { LeaderboardSection(sortedLeaderboard) }
        }
    }
}

@Composable
fun TeamCard(modifier: Modifier, label: String, name: String, onNameChange: (String) -> Unit, mainScore: String, onScoreChange: (String) -> Unit, wickets: String, onWicketsChange: (String) -> Unit, overs: String, onOversChange: (String) -> Unit, players: MutableList<PlayerEntry>, accentColor: Color, sport: String) {
    Card(modifier, colors = CardDefaults.cardColors(Color.White.copy(0.06f)), shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, Color.White.copy(0.12f))) {
        Column(Modifier.padding(14.dp)) {
            Text(label, color = accentColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            BasicTextField(name, onNameChange, textStyle = TextStyle(Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp), cursorBrush = SolidColor(accentColor), modifier = Modifier.fillMaxWidth().background(Color.Black.copy(0.3f), RoundedCornerShape(8.dp)).padding(8.dp), decorationBox = { if (name.isEmpty()) Text("Name", color = Color.Gray, fontSize = 14.sp); it() })
            Spacer(Modifier.height(8.dp))
            if (sport == "Cricket") { Column(verticalArrangement = Arrangement.spacedBy(6.dp)) { StatInput("Runs", mainScore, onScoreChange, accentColor); StatInput("Wkts", wickets, onWicketsChange, accentColor); StatInput("Overs", overs, onOversChange, accentColor) } } else { StatInput("Score", mainScore, onScoreChange, accentColor) }
            Spacer(Modifier.height(16.dp))
            Text("PLAYERS", color = Color.White.copy(0.4f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider(Modifier.padding(vertical = 4.dp), color = Color.White.copy(0.1f))
            players.forEachIndexed { i, p ->
                Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    BasicTextField(p.name, { players[i] = players[i].copy(name = it) }, textStyle = TextStyle(Color.White, fontSize = 13.sp), cursorBrush = SolidColor(Color.White), modifier = Modifier.weight(1.5f), decorationBox = { if (p.name.isEmpty()) Text("Player", color = Color.DarkGray, fontSize = 13.sp); it() })
                    BasicTextField(p.score, { players[i] = players[i].copy(score = it) }, textStyle = TextStyle(accentColor, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End), cursorBrush = SolidColor(accentColor), modifier = Modifier.weight(1f), decorationBox = { if (p.score.isEmpty()) Text("0", color = Color.DarkGray, fontSize = 13.sp, textAlign = TextAlign.End); it() })
                }
            }
            TextButton({ players.add(PlayerEntry()) }, Modifier.fillMaxWidth()) { Icon(Icons.Default.AddCircle, null, tint = accentColor, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(6.dp)); Text("Add Player", color = accentColor, fontSize = 12.sp) }
        }
    }
}

@Composable
fun StatInput(label: String, value: String, onValueChange: (String) -> Unit, accentColor: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.width(45.dp))
        BasicTextField(value, onValueChange, textStyle = TextStyle(Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp), cursorBrush = SolidColor(accentColor), modifier = Modifier.fillMaxWidth().background(Color.Black.copy(0.3f), RoundedCornerShape(4.dp)).padding(4.dp), decorationBox = { if (value.isEmpty()) Text("0", color = Color.DarkGray, fontSize = 14.sp); it() })
    }
}

@Composable
fun ModernTabRow(selected: Int, onTabSelected: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth().height(50.dp).background(Color.White.copy(0.05f), RoundedCornerShape(25.dp)).padding(4.dp)) {
        listOf("SCORES", "LEADERBOARD").forEachIndexed { i, title ->
            Box(Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(22.dp)).background(if (selected == i) Color(0xFFFF7A00) else Color.Transparent).clickable { onTabSelected(i) }, contentAlignment = Alignment.Center) { Text(title, color = if (selected == i) Color.Black else Color.Gray, fontWeight = FontWeight.Bold, fontSize = 14.sp) }
        }
    }
}

@Composable
fun SportSelector(current: String, onSelect: (String) -> Unit) {
    val sports = listOf("Cricket" to Icons.Default.SportsCricket, "Football" to Icons.Default.SportsSoccer, "Volleyball" to Icons.Default.SportsVolleyball)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        sports.forEach { (name, icon) ->
            val isActive = current == name
            Surface(Modifier.weight(1f).height(48.dp).clickable { onSelect(name) }, shape = RoundedCornerShape(12.dp), color = if (isActive) Color(0xFFFF7A00) else Color(0xFF252525)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) { Icon(icon, null, tint = if (isActive) Color.Black else Color.Gray, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(8.dp)); Text(name, fontSize = 12.sp, color = if (isActive) Color.Black else Color.White.copy(0.7f)) }
            }
        }
    }
}

@Composable
fun HistoryItem(m: MatchResult) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(Color.White.copy(0.07f)), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text("${m.teamA} vs ${m.teamB}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp); Text("Winner: ${m.winner}", color = Color(0xFF4CAF50), fontSize = 13.sp) }
            Text(m.score, color = Color(0xFFFF7A00), fontWeight = FontWeight.Black, fontSize = 20.sp)
        }
    }
}

@Composable
fun LeaderboardSection(sorted: List<Pair<String, Int>>) {
    LazyColumn(Modifier.fillMaxSize()) {
        itemsIndexed(sorted) { index, (team, wins) ->
            val isTop3 = index < 3
            Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(if (isTop3) Color(0xFFFF7A00).copy(0.12f) else Color.White.copy(0.05f)), shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, if (isTop3) Color(0xFFFF7A00).copy(0.3f) else Color.Transparent)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) { Text("#${index + 1}", color = if (isTop3) Color(0xFFFF7A00) else Color.Gray, fontWeight = FontWeight.Black, fontSize = 18.sp, modifier = Modifier.width(45.dp)); Text(team, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f)); Text("$wins WINS", color = Color(0xFFFF7A00), fontWeight = FontWeight.Black, fontSize = 14.sp) }
            }
        }
    }
}