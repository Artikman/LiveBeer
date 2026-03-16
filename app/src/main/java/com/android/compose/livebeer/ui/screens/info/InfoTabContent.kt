package com.android.compose.livebeer.ui.screens.info

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.InfoTabRow
import com.android.compose.livebeer.ui.components.PromotionCard
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.Typography

@Composable
fun InfoTabContent(navController: NavController) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Акции", "Новости")

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Spacer(Modifier.height(Dimens.paddingXXLarge))
            Text(
                text = "Информация",
                style = Typography.h1,
                color = DarkText,
                modifier = Modifier.padding(horizontal = Dimens.paddingXLarge)
            )
            Spacer(Modifier.height(Dimens.paddingLarge))

            InfoTabRow(
                tabs = tabs,
                selectedIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )

            Spacer(Modifier.height(Dimens.paddingLarge))

            when (selectedTabIndex) {
                0 -> PromotionsTab(navController)
                1 -> NewsTab()
            }
        }
    }
}

@Composable
fun PromotionsTab(navController: NavController) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(Dimens.bottomButtonSpacing),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.paddingLarge)
    ) {
        items(6) {
            PromotionCard(
                title = "Новые сорта крафта уже в наличии в магазинах",
                date = "20.01.2025",
                imageRes = R.drawable.beer,
                onClick = { navController.navigate("news_detail") }
            )
        }
    }
}

@Composable
fun NewsTab() {
    Box(
        Modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.paddingLarge),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "нет новостей",
            color = GrayText,
            style = Typography.bodyLarge
        )
    }
}