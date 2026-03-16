package com.android.compose.livebeer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.screens.activation.ActivationScreen
import com.android.compose.livebeer.ui.screens.home.HomeScreen
import com.android.compose.livebeer.ui.screens.login.LoginScreen
import com.android.compose.livebeer.ui.screens.details.NewsDetailScreen
import com.android.compose.livebeer.ui.screens.qr_code.QrCodeScreen
import com.android.compose.livebeer.ui.screens.registration.RegistrationScreen
import com.android.compose.livebeer.ui.screens.rules.RulesScreen
import com.android.compose.livebeer.ui.screens.splash.SplashScreen
import com.android.compose.livebeer.viewmodel.UserViewModel

object ScreenRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val ACTIVATION = "activation"
    const val REGISTRATION = "registration"
    const val HOME = "home"
    const val QR_CODE = "qr_code"
    const val RULES = "rules"
    const val NEW_DETAILS = "news_detail"
}

@Composable
fun NavGraph(userViewModel: UserViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ScreenRoutes.SPLASH) {
        composable(ScreenRoutes.SPLASH) { SplashScreen(navController) }
        composable(ScreenRoutes.LOGIN) { LoginScreen(navController, userViewModel) }
        composable(ScreenRoutes.ACTIVATION) { ActivationScreen(navController, userViewModel) }
        composable(ScreenRoutes.REGISTRATION) { RegistrationScreen(navController, userViewModel) }
        composable(ScreenRoutes.HOME) { HomeScreen(navController, userViewModel) }
        composable(ScreenRoutes.QR_CODE) { QrCodeScreen(navController) }
        composable(ScreenRoutes.RULES) { RulesScreen(navController) }
        composable(ScreenRoutes.NEW_DETAILS) { backStackEntry ->
            NewsDetailScreen(
                navController,
                title = "Новые сорта крафта уже в наличии в магазинах",
                date = "20.01.2022",
                imageRes = R.drawable.details_beer
            )
        }
    }
}