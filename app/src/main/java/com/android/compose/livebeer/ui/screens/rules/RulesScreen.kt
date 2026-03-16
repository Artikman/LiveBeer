package com.android.compose.livebeer.ui.screens.rules

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.YellowButton
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White

@Composable
fun RulesScreen(navController: NavController) {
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
                .padding(horizontal = Dimens.paddingXLarge)
        ) {
            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Card(
                    shape = RoundedCornerShape(Dimens.cornerRadiusLarge),
                    colors = CardDefaults.cardColors(containerColor = White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(Dimens.paddingXLarge)
                    ) {
                        Text(
                            text = "Правила накопления баллов и литров",
                            style = Typography.bodyXXLarge,
                            color = DarkText
                        )
                        Spacer(modifier = Modifier.height(Dimens.paddingLarge))
                        Text(
                            text = "1 балл = 1 рубль",
                            style = Typography.bodyMedium,
                            color = DarkText
                        )
                        Spacer(modifier = Modifier.height(Dimens.paddingLarge))
                        Text(
                            text = "Посещайте магазины сети LiveBeer и получайте процент накоплений от суммы покупки. Обязательно предъявите карту, до начала оплаты.",
                            style = Typography.bodyMedium,
                            color = GrayText
                        )
                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.circle),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = Dimens.paddingMedium, y = -Dimens.paddingMedium)
                        .size(Dimens.iconSizeLarge)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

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