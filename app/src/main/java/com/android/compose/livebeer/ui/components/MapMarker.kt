package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White

@Composable
fun YellowMarkers() {
    val positions = listOf(
        100.dp to 200.dp,
        250.dp to 150.dp,
        300.dp to 400.dp,
        150.dp to 500.dp
    )
    positions.forEach { (x, y) ->
        Image(
            painter = painterResource(id = R.drawable.marker_yellow),
            contentDescription = null,
            modifier = Modifier
                .offset(x = x, y = y)
                .size(Dimens.markerSize)
        )
    }
}

@Composable
fun BlackMarkerWithTooltip(
    markerSize: Dp,
    screenWidth: Dp,
    screenHeight: Dp
) {
    val centerX = (screenWidth - markerSize) / 2
    val centerY = (screenHeight - markerSize) / 2

    Image(
        painter = painterResource(id = R.drawable.marker_black),
        contentDescription = null,
        modifier = Modifier
            .offset(x = centerX, y = centerY)
            .size(markerSize)
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .offset(x = centerX - 45.dp, y = centerY - 70.dp)
    ) {
        Card(
            shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
            colors = CardDefaults.cardColors(containerColor = White),
            modifier = Modifier.border(
                Dimens.divider,
                DarkText,
                RoundedCornerShape(Dimens.cornerRadiusSmall)
            )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(Dimens.paddingMedium)
            ) {
                Text(
                    text = "ул. Армейская 12",
                    style = Typography.label,
                    color = DarkText
                )
                Spacer(Modifier.height(Dimens.paddingExtraSmall))
                Text(
                    text = "+7 111 111 11 11",
                    style = Typography.label,
                    color = Blue
                )
            }
        }
        Box(
            modifier = Modifier
                .size(Dimens.paddingMedium, Dimens.paddingMedium)
                .drawBehind {
                    val path = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(size.width / 2, size.height)
                        lineTo(size.width, 0f)
                        close()
                    }
                    drawPath(path, color = DarkText, style = Fill)
                }
        )
    }
}