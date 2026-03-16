package com.android.compose.livebeer.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.OutlinedWhiteButton
import com.android.compose.livebeer.ui.components.YellowButton
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography

@Composable
fun SplashScreen(navController: NavController) {
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 250.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.foreground),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
                .padding(bottom = 150.dp)
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = Dimens.paddingXXLarge)
                .padding(bottom = Dimens.paddingLarge)
        ) {
            Text(
                text = "Программа лояльности для клиентов LiveBeer",
                style = Typography.h2,
                textAlign = TextAlign.Center,
                color = DarkText,
            )
            Spacer(Modifier.height(Dimens.paddingLarge))
            Row(
                horizontalArrangement = Arrangement.spacedBy(Dimens.buttonSpacing),
                modifier = Modifier.fillMaxWidth()
            ) {
                YellowButton(
                    onClick = { navController.navigate("login") },
                    text = "Вход",
                    modifier = Modifier.weight(1f)
                )
                YellowButton(
                    onClick = { navController.navigate("registration") },
                    text = "Регистрация",
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(Dimens.bottomButtonSpacing))
            OutlinedWhiteButton(
                onClick = { navController.navigate("home") },
                text = "Войти без регистрации"
            )
        }
    }
}