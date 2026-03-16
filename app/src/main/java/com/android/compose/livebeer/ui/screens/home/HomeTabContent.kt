package com.android.compose.livebeer.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.BeerBallsCard
import com.android.compose.livebeer.ui.components.BeerLitersCard
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White
import com.android.compose.livebeer.ui.theme.Yellow
import com.android.compose.livebeer.viewmodel.UserViewModel

@Composable
fun HomeTabContent(navController: NavController, userViewModel: UserViewModel) {
    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.paddingLarge)
                    .padding(top = Dimens.paddingXXLarge),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(Dimens.iconSizeLarge)
                        .background(Yellow, RoundedCornerShape(Dimens.cornerRadiusMedium)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.user),
                        contentDescription = null,
                        modifier = Modifier.size(Dimens.iconSizeSmall),
                        tint = DarkText
                    )
                }
                Spacer(Modifier.width(Dimens.paddingLarge))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = GrayText, fontWeight = FontWeight.Normal)) {
                            append("Привет,")
                        }
                        withStyle(SpanStyle(color = DarkText, fontWeight = FontWeight.Bold)) {
                            append(" ${userViewModel.userName}!")
                        }
                    },
                    style = Typography.bodyXLarge,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
            }

            Spacer(Modifier.height(Dimens.paddingXLarge))

            Button(
                onClick = { navController.navigate("qr_code") },
                colors = ButtonDefaults.buttonColors(containerColor = Yellow),
                shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimens.buttonHeight)
                    .padding(horizontal = Dimens.paddingLarge)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.qr_code_scanner),
                    contentDescription = null,
                    modifier = Modifier.size(Dimens.iconSizeSmall),
                    tint = DarkText
                )
                Spacer(Modifier.width(Dimens.paddingMedium))
                Text("Показать мой код", color = DarkText, style = Typography.bodyMedium)
            }

            Spacer(Modifier.height(Dimens.paddingLarge))

            Card(
                shape = RoundedCornerShape(
                    topStart = Dimens.cornerRadiusLarge,
                    topEnd = Dimens.cornerRadiusLarge
                ),
                colors = CardDefaults.cardColors(containerColor = White),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = Dimens.paddingLarge)
                        .padding(vertical = Dimens.paddingLarge)
                ) {
                    BeerLitersCard()

                    Spacer(Modifier.height(Dimens.paddingMedium))

                    BeerBallsCard(onClick = { navController.navigate("rules") })

                    Spacer(Modifier.height(Dimens.paddingXXLarge))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Будь в курсе",
                            style = Typography.bodyXXLarge
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
                    }

                    Spacer(Modifier.height(Dimens.paddingLarge))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(Dimens.paddingMedium)
                    ) {
                        items(5) { index ->
                            Card(
                                shape = RoundedCornerShape(Dimens.cornerRadiusMedium),
                                colors = CardDefaults.cardColors(containerColor = Yellow),
                                modifier = Modifier.size(Dimens.smallCardSize)
                            ) {
                                Column(
                                    modifier = Modifier.padding(Dimens.paddingLarge),
                                ) {
                                    Text(
                                        text = "Новые сорта крафта уже в наличии в магазинах",
                                        style = Typography.label,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(Modifier.height(Dimens.paddingMedium))
                                    Text(
                                        text = "20.01.2022",
                                        style = Typography.tiny
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}