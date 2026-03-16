package com.android.compose.livebeer.ui.screens.qr_code

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.YellowButton
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White

@Composable
fun QrCodeScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkText.copy(alpha = 0.3f))
                .blur(20.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Dimens.paddingLarge)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.qr_code),
                    contentDescription = null,
                    modifier = Modifier.size(350.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(Dimens.paddingLarge))
                Text(
                    text = "Ваш накопительный код",
                    style = Typography.bodySmall,
                    color = LightGray
                )
                Spacer(modifier = Modifier.height(Dimens.paddingMedium))
                Text(
                    text = "Для накопления литров покажите его на кассе",
                    style = Typography.bodyXLarge,
                    color = White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
            YellowButton(
                onClick = { navController.popBackStack() },
                text = "Закрыть",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimens.paddingLarge)
            )
        }
    }
}