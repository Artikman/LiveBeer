package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White
import com.android.compose.livebeer.ui.theme.Yellow

@Composable
fun YellowButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    text: String,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (enabled) Yellow else LightGray,
            disabledContainerColor = LightGray
        ),
        shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.buttonHeight)
    ) {
        Text(
            text,
            style = Typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = if (enabled) DarkText else GrayText,
        )
    }
}

@Composable
fun YellowButtonWithLoading(
    onClick: () -> Unit,
    enabled: Boolean,
    isLoading: Boolean,
    text: String,
    modifier: Modifier = Modifier
) {
    val isButtonEnabled = enabled && !isLoading
    val baseColors = ButtonDefaults.buttonColors()

    val buttonColors = baseColors.copy(
        containerColor = when {
            !enabled || isLoading -> LightGray
            else -> Yellow
        },
        disabledContainerColor = LightGray
    )

    val contentColor = when {
        !enabled || isLoading -> GrayText
        else -> DarkText
    }

    Button(
        onClick = onClick,
        enabled = isButtonEnabled,
        colors = buttonColors,
        shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.buttonHeight)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = DarkText,
                modifier = Modifier.size(Dimens.iconSizeSmall),
                strokeWidth = Dimens.strokeWidth
            )
        } else {
            Text(text, color = contentColor, style = Typography.bodyMedium)
        }
    }
}

@Composable
fun OutlinedWhiteButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = White),
        shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
        border = BorderStroke(Dimens.divider, LightGray),
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.buttonSmallHeight)
    ) {
        Text(
            text,
            style = Typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = DarkText,
        )
    }
}