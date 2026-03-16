package com.android.compose.livebeer.ui.screens.shops

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.BlackMarkerWithTooltip
import com.android.compose.livebeer.ui.components.YellowMarkers
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography

@Composable
fun ShopsTabContent() {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.map),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Text(
            text = "Наши магазины",
            style = Typography.h1,
            color = DarkText,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = Dimens.paddingXLarge)
        )
        YellowMarkers()
        BlackMarkerWithTooltip(
            markerSize = Dimens.markerSize,
            screenWidth = maxWidth,
            screenHeight = maxHeight
        )
    }
}