package com.android.compose.livebeer.ui.screens.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.navigation.NavController
import com.android.compose.livebeer.ui.components.AppTopBar
import com.android.compose.livebeer.ui.components.PhoneField
import com.android.compose.livebeer.ui.components.YellowButtonWithLoading
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.RedError
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.viewmodel.UserViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController, userViewModel: UserViewModel) {
    var phoneInput by remember { mutableStateOf(TextFieldValue("")) }
    var isLoading by remember { mutableStateOf(false) }
    var isError by remember { mutableStateOf(false) }
    val isPhoneComplete = phoneInput.text.filter { it.isDigit() }.length == 10
    val testPhone = "1111111111"

    LaunchedEffect(isLoading) {
        if (isLoading) {
            delay(2000)
            isLoading = false
            val digits = phoneInput.text.filter { it.isDigit() }.take(10)
            if (digits == testPhone) {
                userViewModel.tempPhoneNumber = digits
                navController.navigate("activation") {
                    popUpTo("login") { inclusive = true }
                }
            } else {
                isError = true
            }
        }
    }

    LaunchedEffect(phoneInput.text) { if (isError) isError = false }

    Scaffold(
        topBar = { AppTopBar(onBackClick = { navController.popBackStack() }) }
    ) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = Dimens.paddingXLarge)
                .imePadding()
        ) {
            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(Modifier.height(Dimens.buttonHeight))
                Text(
                    text = "Введите ваш номер телефона",
                    style = Typography.h1,
                    color = DarkText
                )
                Text(
                    text = "Мы вышлем проверочный код",
                    style = Typography.bodySmall,
                    color = GrayText,
                    modifier = Modifier.padding(top = Dimens.paddingMedium)
                )
                Spacer(Modifier.height(Dimens.paddingXLarge))

                PhoneField(
                    value = phoneInput,
                    onValueChange = { phoneInput = it },
                    isError = isError,
                    modifier = Modifier.fillMaxWidth()
                )
                if (isError) {
                    Text(
                        text = "Указанный вами номер не найден",
                        color = RedError,
                        style = Typography.label,
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                YellowButtonWithLoading(
                    onClick = { isLoading = true },
                    enabled = isPhoneComplete && !isError,
                    isLoading = isLoading,
                    text = "Далее"
                )
                Spacer(Modifier.height(Dimens.paddingLarge))
                TextButton(onClick = {
                    navController.navigate("registration") {
                        popUpTo("login") { inclusive = true }
                    }
                }) {
                    Text(
                        text = "У вас нет аккаунта? ",
                        color = DarkText,
                        style = Typography.tiny
                    )
                    Text(
                        text = "Регистрация",
                        color = Blue,
                        style = Typography.label
                    )
                }
                Spacer(Modifier.height(Dimens.paddingLarge))
            }
        }
    }
}