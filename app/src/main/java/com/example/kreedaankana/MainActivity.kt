package com.example.kreedaankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.kreedaankana.data.DummyData
import com.example.kreedaankana.navigation.BottomNavigationBar
import com.example.kreedaankana.screens.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            // Always start at login (no Firebase auth check)
            val startDestination = if (DummyData.isLoggedIn) "home" else "login"

            Scaffold(
                bottomBar = {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    // Hide the bottom navigation bar on Login and Booking screens
                    if (currentRoute != "login" && currentRoute != "booking") {
                        BottomNavigationBar(navController)
                    }
                }
            ) { paddingValues ->

                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    modifier = Modifier.padding(paddingValues)
                ) {

                    // --- 1. LOGIN ---
                    composable("login") {
                        LoginScreen(navController)
                    }

                    // --- 2. HOME ---
                    composable("home") {
                        HomeScreen(navController)
                    }

                    // --- 3. BOOKING ---
                    composable("booking") {
                        BookingScreen(navController)
                    }

                    // --- 4. CHALLENGE ---
                    composable(
                        route = "challenge?userName={userName}&arena={arena}&date={date}&time={time}",
                        arguments = listOf(
                            navArgument("userName") {
                                type = NavType.StringType
                                nullable = true
                                defaultValue = null
                            },
                            navArgument("arena") {
                                type = NavType.StringType
                                nullable = true
                                defaultValue = null
                            },
                            navArgument("date") {
                                type = NavType.StringType
                                nullable = true
                                defaultValue = null
                            },
                            navArgument("time") {
                                type = NavType.StringType
                                nullable = true
                                defaultValue = null
                            }
                        )
                    ) { backStackEntry ->
                        val uName = backStackEntry.arguments?.getString("userName")
                        val arena = backStackEntry.arguments?.getString("arena")
                        val date = backStackEntry.arguments?.getString("date")
                        val time = backStackEntry.arguments?.getString("time")

                        ChallengeScreen(
                            navController = navController,
                            userName = uName,
                            arena = arena,
                            date = date,
                            time = time
                        )
                    }

                    // --- 5. CHALLENGE LIST ---
                    composable("challengeList") {
                        ChallengeListScreen(navController)
                    }

                    // --- 6. CHAT ---
                    composable("chat/{challengeId}") { backStack ->
                        val id = backStack.arguments?.getString("challengeId") ?: ""
                        ChallengeChatScreen(navController, id)
                    }

                    // --- 7. SCORE WALL ---
                    composable("score") {
                        ScoreWallScreen(navController)
                    }

                    // --- 8. PROFILE ---
                    composable("profile") {
                        ProfileScreen(navController)
                    }

                    // --- 9. LEADERBOARD ---
                    composable("leaderboard") {
                        LeaderboardScreen(navController)
                    }

                    composable("notifications") {
                        NotificationsScreen(navController)
                    }

                    composable("ask_ai") {
                        AskAIScreen()
                    }
                }
            }
        }
    }
}