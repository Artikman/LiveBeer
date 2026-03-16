package com.android.compose.livebeer.ui.screens.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.AppTopBar
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.Yellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsDetailScreen(navController: NavController, title: String, date: String, imageRes: Int) {
    Scaffold(
        topBar = { AppTopBar(onBackClick = { navController.popBackStack() }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.paddingXLarge)
        ) {
            Spacer(modifier = Modifier.height(Dimens.paddingLarge))
            Text(
                text = title,
                style = Typography.h2,
                color = DarkText
            )
            Spacer(modifier = Modifier.height(Dimens.paddingMedium))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .background(Yellow, RoundedCornerShape(Dimens.paddingExtraSmall))
                        .padding(
                            horizontal = Dimens.paddingMedium,
                            vertical = Dimens.paddingExtraSmall
                        )
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.mic),
                            contentDescription = null,
                            modifier = Modifier.size(Dimens.iconSizeExtraSmall),
                            tint = DarkText
                        )
                        Spacer(modifier = Modifier.width(Dimens.paddingExtraSmall))
                        Text(
                            "Новость", color = DarkText, style = Typography.tiny,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(Dimens.paddingMedium))
                Box(
                    modifier = Modifier
                        .background(Yellow, RoundedCornerShape(Dimens.paddingExtraSmall))
                        .padding(horizontal = Dimens.paddingMedium, vertical = Dimens.paddingSmall)
                ) {
                    Text(
                        text = date,
                        color = DarkText,
                        style = Typography.tiny,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(Dimens.cornerRadiusMedium)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))

            Text(
                text = "Пролистайте каталог ProStore, который действителен от 5.4.2022 до 18.4.2022, чтобы ознакомиться с самыми актуальными предложениями. На 16 страницах текущего каталога, Вы найдёте лучшие товары из категории Супермаркеты и гипермаркеты. Каталог сети магазинов ProStore предлагает скидки на более, чем 155 продуктов, поэтому Вы можете быть уверены в том, что Вы совершаете покупку, используя лучшее предложение! Если Вы хотите сэкономить при своём следующем походе в магазин ProStore, не забудьте просмотреть весь каталог от первой до последней 16 страницы. На этой странице Вы найдёте акции на хлеб, лещ, пирожное, детская смесь, торт, Oreo, багет; однако, этого каталог магазина ProStore предлагает множество других скидок на такие, например, товары, как сыр, майонез, плавленый сыр, твердый сыр, чеснок, карп, шашлык, салат, фарш, овощной салат. Если Вы хотите совершать покупки с умом и сэкономить на своём следующем походе в магазин ProStore, не пропустите самый последний каталог, полный удивительных акций и замечательных скидок. Приходите на сайт Моя Акция каждый день, чтобы не пропустить отличные каталоги, предлагаемые Вашими любимыми розничными сетями.",
                color = DarkText,
                style = Typography.bodySmall
            )

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))
        }
    }
}