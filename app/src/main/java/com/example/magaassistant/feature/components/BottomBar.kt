package com.example.magaassistant.feature.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.magaassistant.R
import com.example.magaassistant.navigation.MagaDestination

@Composable
fun MagaBottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val items = rememberNavItems()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            val selected = currentRoute == item.destination.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(item.destination.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(imageVector = item.icon, contentDescription = null) },
                label = { Text(text = stringResource(id = item.labelRes)) }
            )
        }
    }
}

private data class NavigationItem(
    val destination: MagaDestination,
    val icon: ImageVector,
    val labelRes: Int
)

@Composable
private fun rememberNavItems(): List<NavigationItem> = listOf(
    NavigationItem(
        destination = MagaDestination.Dashboard,
        icon = Icons.Filled.Dashboard,
        labelRes = R.string.dashboard_title
    ),
    NavigationItem(
        destination = MagaDestination.Chat,
        icon = Icons.Filled.Chat,
        labelRes = R.string.chat_title
    ),
    NavigationItem(
        destination = MagaDestination.Calendar,
        icon = Icons.Filled.CalendarMonth,
        labelRes = R.string.calendar_title
    ),
    NavigationItem(
        destination = MagaDestination.Inbox,
        icon = Icons.Filled.Inbox,
        labelRes = R.string.inbox_title
    )
)
