package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White

@Composable
fun BeerLitersCard() {
    Card(
        shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
        colors = CardDefaults.cardColors(containerColor = DarkText),
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        Column(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .padding(Dimens.paddingLarge)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.row_beers),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(start = Dimens.paddingXLarge)
                ) {
                    Text(
                        text = "5 / 10",
                        color = White,
                        style = Typography.h2
                    )
                    Spacer(Modifier.height(Dimens.paddingExtraSmall))
                    Text(
                        text = "Накоплено литров",
                        color = White,
                        style = Typography.bodyMedium
                    )
                }

                Box(
                    Modifier
                        .width(0.2.dp)
                        .height(70.dp)
                        .align(Alignment.CenterVertically)
                        .background(LightGray)
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(horizontal = Dimens.paddingLarge),
                ) {
                    Text(
                        text = "Копите литры и получайте пиво бесплатно",
                        color = GrayText,
                        style = Typography.label
                    )
                }
            }
        }
    }
}

@Composable
fun BeerBallsCard(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable { onClick() }
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val width = size.width
            val cornerRadius = Dimens.cornerRadiusSmall.toPx()
            val holeRadius = Dimens.paddingXLarge.toPx()
            val holeCenterX = width - Dimens.paddingMedium.toPx() - holeRadius
            val holeCenterY = Dimens.paddingMedium.toPx() + holeRadius

            drawRoundRect(
                color = Color.Black,
                size = size,
                cornerRadius = CornerRadius(cornerRadius)
            )
            drawCircle(
                color = Color.Black,
                radius = holeRadius,
                center = Offset(holeCenterX, holeCenterY),
                blendMode = BlendMode.Clear
            )
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = Dimens.paddingXLarge)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(start = Dimens.paddingLarge)
            ) {
                Text(
                    text = "3017",
                    color = Color.White,
                    style = Typography.h2
                )
                Spacer(Modifier.height(Dimens.paddingExtraSmall))
                Text(
                    text = "накоплено баллов",
                    color = Color.White,
                    style = Typography.bodyMedium
                )
                Spacer(Modifier.height(Dimens.paddingMedium))
                Text(
                    text = "Собирайте баллы и получайте бонусы",
                    color = GrayText,
                    style = Typography.label
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.TopCenter
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bottles_beer),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = Dimens.paddingMedium, y = (-Dimens.paddingMedium))
                .size(Dimens.iconSizeLarge)
        )
    }
}