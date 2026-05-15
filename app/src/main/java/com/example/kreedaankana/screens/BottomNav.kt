package com.example.kreedaankana.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color

//////////////////////////////////////////////////////
// DATA CLASS
//////////////////////////////////////////////////////
data class BottomItem(
    val route: String,
    val label: String,
    val icon: @Composable () -> Unit
)

//////////////////////////////////////////////////////
// BOTTOM NAVIGATION
//////////////////////////////////////////////////////
@Composable
fun BottomNavigationBar(navController: NavController) {

    //////////////////////////////////////////
    // ✅ ONLY 5 ITEMS (CLEAN UX)
    //////////////////////////////////////////
    val items = listOf(

        BottomItem("home", "Home") {
            Icon(Icons.Default.Home, contentDescription = null)
        },

        BottomItem("booking", "Booking") {
            Icon(Icons.Default.DateRange, contentDescription = null)
        },

        BottomItem("challengeList", "Challenge") {
            Icon(Icons.Default.Sports, contentDescription = null)
        },

        BottomItem("score", "Score") {
            Icon(Icons.Default.EmojiEvents, contentDescription = null)
        },

        BottomItem("profile", "Profile") {
            Icon(Icons.Default.Person, contentDescription = null)
        }
    )

    //////////////////////////////////////////
    // CURRENT ROUTE
    //////////////////////////////////////////
    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route

    //////////////////////////////////////////
    // NAV BAR UI
    //////////////////////////////////////////
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {

        items.forEach { item ->

            NavigationBarItem(
                selected = currentRoute == item.route,

                onClick = {
                    navController.navigate(item.route) {
                        popUpTo("home")
                        launchSingleTop = true
                    }
                },

                icon = { item.icon() },

                label = { Text(item.label) },

                //////////////////////////////////////////
                // 🎨 SELECTED COLOR
                //////////////////////////////////////////
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFFFF7A00),
                    selectedTextColor = Color(0xFFFF7A00)
                )
            )
        }
    }
}