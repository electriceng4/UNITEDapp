package com.example.magaassistant.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.magaassistant.feature.calendar.CalendarRoute
import com.example.magaassistant.feature.chat.ChatRoute
import com.example.magaassistant.feature.components.MagaBottomBar
import com.example.magaassistant.feature.dashboard.DashboardRoute
import com.example.magaassistant.feature.inbox.InboxRoute

@Composable
fun MagaApp(
    navController: NavHostController = rememberNavController()
) {
    Scaffold(
        bottomBar = { MagaBottomBar(navController = navController) }
    ) { padding ->
        MagaNavHost(navController = navController, modifier = Modifier.padding(padding))
    }
}

@Composable
private fun MagaNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = MagaDestination.Dashboard.route,
        modifier = modifier
    ) {
        composable(MagaDestination.Dashboard.route) {
            DashboardRoute()
        }
        composable(MagaDestination.Chat.route) {
            ChatRoute()
        }
        composable(MagaDestination.Calendar.route) {
            CalendarRoute()
        }
        composable(MagaDestination.Inbox.route) {
            InboxRoute()
        }
    }
}

enum class MagaDestination(val route: String) {
    Dashboard("dashboard"),
    Chat("chat"),
    Calendar("calendar"),
    Inbox("inbox")
}
