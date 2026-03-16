package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = { Text("") },
        navigationIcon = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable { onBackClick() }
                    .padding(start = Dimens.paddingLarge)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Назад",
                    tint = Blue
                )
                Text(
                    text = "Назад",
                    color = Blue,
                    style = Typography.bodyLarge,
                    modifier = Modifier.padding(start = Dimens.paddingMedium)
                )
            }
        }
    )
}