package com.example.kreedaankana.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.kreedaankana.DataStoreManager
import com.example.kreedaankana.data.DummyData
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavHostController) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val dataStore = DataStoreManager(context)

    // State
    var nameInput by remember { mutableStateOf("") }
    var emailInput by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition()

    val glowAlpha by infiniteTransition.animateFloat(
        0.2f, 0.6f,
        infiniteRepeatable(tween(1500), RepeatMode.Reverse)
    )

    val buttonScale by infiniteTransition.animateFloat(
        1f, 1.08f,
        infiniteRepeatable(tween(900), RepeatMode.Reverse)
    )

    //////////////////////////////////////////
    // UI
    //////////////////////////////////////////
    Box(modifier = Modifier.fillMaxSize()) {

        // Monochromatic gradient background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0D0D0D),
                            Color(0xFF1A1A1A),
                            Color(0xFF111111)
                        )
                    )
                )
        )

        // Subtle radial glow
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .align(Alignment.BottomCenter)
                .offset(y = (-80).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFF8C00).copy(alpha = glowAlpha),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            // Title
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("KreedaAnkana", color = Color.White, fontSize = 46.sp, fontWeight = FontWeight.ExtraBold)
                Text(
                    "PLAY. COMPETE. WIN.",
                    color = Color(0xFFFF8C00),
                    fontSize = 15.sp
                )
            }

            // Tagline
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("YOUR GAME", color = Color.White, fontSize = 30.sp)
                Text(
                    "YOUR WAY",
                    color = Color(0xFFFF8C00),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            // Sign-in form
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFFF8C00),
                        unfocusedBorderColor = Color.White.copy(0.3f),
                        focusedLabelColor = Color(0xFFFF8C00),
                        unfocusedLabelColor = Color.Gray,
                        cursorColor = Color(0xFFFF8C00)
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = emailInput,
                    onValueChange = { emailInput = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFFF8C00),
                        unfocusedBorderColor = Color.White.copy(0.3f),
                        focusedLabelColor = Color(0xFFFF8C00),
                        unfocusedLabelColor = Color.Gray,
                        cursorColor = Color(0xFFFF8C00)
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        val name = nameInput.ifEmpty { "Demo Player" }
                        val email = emailInput.ifEmpty { "demo@kreeda.app" }

                        isLoading = true
                        DummyData.currentUserName = name
                        DummyData.currentUserEmail = email
                        DummyData.isLoggedIn = true

                        scope.launch {
                            dataStore.saveLoginState(true)
                            dataStore.saveUser(email = email, name = name)
                        }

                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier
                        .scale(buttonScale)
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonDefaults.buttonColors(Color(0xFFFF8C00))
                ) {
                    Text("SIGN IN", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}