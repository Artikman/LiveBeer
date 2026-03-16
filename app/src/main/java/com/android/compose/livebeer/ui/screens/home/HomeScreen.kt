package com.android.compose.livebeer.ui.screens.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.screens.info.InfoTabContent
import com.android.compose.livebeer.ui.screens.profile.ProfileTabContent
import com.android.compose.livebeer.ui.screens.shops.ShopsTabContent
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White
import com.android.compose.livebeer.ui.theme.Yellow
import com.android.compose.livebeer.viewmodel.UserViewModel

data class BottomNavItem(val title: String, val route: String, val iconRes: Int)

@Composable
fun HomeScreen(navController: NavController, userViewModel: UserViewModel) {
    val items = listOf(
        BottomNavItem("Главная", "home_tab", R.drawable.home),
        BottomNavItem("Информация", "info_tab", R.drawable.info),
        BottomNavItem("Магазины", "shops_tab", R.drawable.shopping_cart),
        BottomNavItem("Профиль", "profile_tab", R.drawable.user)
    )
    val innerNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = DarkText,
                tonalElevation = Dimens.zero
            ) {
                val navBackStackEntry by innerNavController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                items.forEach { item ->
                    val selected = currentRoute == item.route
                    NavigationBarItem(
                        icon = {
                            Icon(
                                painter = painterResource(id = item.iconRes),
                                contentDescription = item.title,
                                tint = if (selected) Yellow else GrayText
                            )
                        },
                        label = { Text(item.title, style = Typography.tiny) },
                        selected = selected,
                        onClick = {
                            innerNavController.navigate(item.route) {
                                popUpTo(innerNavController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Yellow,
                            selectedTextColor = Yellow,
                            unselectedIconColor = White,
                            unselectedTextColor = White,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = innerNavController,
            startDestination = "home_tab",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home_tab") { HomeTabContent(navController, userViewModel) }
            composable("info_tab") { InfoTabContent(navController) }
            composable("shops_tab") { ShopsTabContent() }
            composable("profile_tab") { ProfileTabContent(userViewModel) }
        }
    }
}