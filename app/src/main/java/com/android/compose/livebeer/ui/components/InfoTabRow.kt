package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.android.compose.livebeer.ui.theme.CardGray
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White

@Composable
fun InfoTabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.paddingLarge)
            .background(CardGray, RoundedCornerShape(Dimens.cornerRadiusSmall))
            .padding(Dimens.strokeWidth)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens.divider)
        ) {
            tabs.forEachIndexed { index, title ->
                val interactionSource = remember { MutableInteractionSource() }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            color = if (selectedIndex == index) White else Color.Transparent,
                            shape = RoundedCornerShape(Dimens.cornerRadiusSmall)
                        )
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = { onTabSelected(index) }
                        )
                        .padding(vertical = Dimens.paddingMedium)
                ) {
                    Text(
                        text = title,
                        color = DarkText,
                        style = Typography.label,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}