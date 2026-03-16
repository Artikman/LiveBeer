package com.android.compose.livebeer.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.android.compose.livebeer.R
import com.android.compose.livebeer.ui.components.ProfileOutlinedTextField
import com.android.compose.livebeer.ui.components.YellowButton
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.PhoneDisabledBackground
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.ui.theme.White
import com.android.compose.livebeer.utils.formatDisplayPhone
import com.android.compose.livebeer.viewmodel.UserViewModel

@Composable
fun ProfileTabContent(userViewModel: UserViewModel) {
    var name by remember { mutableStateOf(userViewModel.userName.ifEmpty { "Артём" }) }
    var birth by remember { mutableStateOf(userViewModel.birthDate.ifEmpty { "19.09.1998" }) }
    var smsEnabled by remember { mutableStateOf(userViewModel.smsNotifications) }
    val displayPhone = formatDisplayPhone(userViewModel.phoneNumber)

    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            Modifier
                .fillMaxSize()
                .background(White.copy(alpha = 0.7f))
        )

        Column(
            Modifier
                .fillMaxSize()
                .imePadding()
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = Dimens.paddingLarge)
            ) {
                Spacer(Modifier.height(Dimens.paddingXXLarge))
                Text(
                    text = "Профиль",
                    style = Typography.h1,
                    color = DarkText
                )
                Spacer(Modifier.height(Dimens.paddingXXLarge))

                ProfileOutlinedTextField(
                    value = name,
                    onValueChange = { if (it.length <= 25) name = it },
                    label = "Ваше имя",
                    placeholder = "Введите имя"
                )
                Spacer(Modifier.height(Dimens.paddingLarge))

                ProfileOutlinedTextField(
                    value = birth,
                    onValueChange = { birth = it },
                    label = "Дата рождения",
                    placeholder = "ДД.ММ.ГГ"
                )
                Spacer(Modifier.height(Dimens.paddingLarge))

                Text(
                    text = "Номер телефона",
                    style = Typography.label,
                    color = GrayText,
                    modifier = Modifier.padding(bottom = Dimens.paddingExtraSmall)
                )
                TextField(
                    value = displayPhone,
                    onValueChange = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = Typography.bodyLarge.copy(
                        color = DarkText
                    ),
                    shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
                    colors = TextFieldDefaults.colors(
                        disabledContainerColor = PhoneDisabledBackground,
                        disabledTextColor = DarkText,
                        disabledIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                Text(
                    text = buildAnnotatedString {
                        append("Если вы хотите изменить номер телефона, то обратитесь в нашу ")
                        withStyle(style = SpanStyle(color = Blue)) {
                            append("тех.поддержку")
                        }
                    },
                    style = Typography.tiny,
                    color = GrayText,
                    modifier = Modifier.padding(top = Dimens.paddingExtraSmall)
                )
                Spacer(Modifier.height(Dimens.paddingXLarge))

                HorizontalDivider(thickness = Dimens.paddingMedium, color = LightGray)
                Spacer(Modifier.height(Dimens.paddingLarge))

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Смс-уведомления", style = Typography.bodyLarge)
                    Switch(
                        checked = smsEnabled,
                        onCheckedChange = { smsEnabled = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = White,
                            checkedTrackColor = Blue,
                            uncheckedThumbColor = White,
                            uncheckedTrackColor = LightGray
                        )
                    )
                }
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = Dimens.paddingMedium),
                    thickness = Dimens.divider,
                    color = LightGray
                )
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { }
                        .padding(vertical = Dimens.paddingLarge),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Выйти из аккаунта", style = Typography.bodyLarge)
                    Icon(
                        painter = painterResource(id = R.drawable.logout),
                        contentDescription = null
                    )
                }
                HorizontalDivider(thickness = Dimens.divider, color = LightGray)
                Spacer(Modifier.height(Dimens.paddingLarge))
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.paddingLarge)
            ) {
                YellowButton(
                    onClick = {
                        userViewModel.userName = name
                        userViewModel.birthDate = birth
                        userViewModel.smsNotifications = smsEnabled
                    },
                    text = "Сохранить"
                )
                Spacer(Modifier.height(Dimens.paddingLarge))
                Text(
                    text = "Версия приложения 1.0.7",
                    style = Typography.tiny,
                    color = GrayText,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(Modifier.height(Dimens.paddingXXLarge))
            }
        }
    }
}