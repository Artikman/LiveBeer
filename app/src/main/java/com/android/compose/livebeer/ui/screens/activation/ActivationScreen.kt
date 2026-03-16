package com.android.compose.livebeer.ui.screens.activation

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import com.android.compose.livebeer.ui.components.AppTopBar
import com.android.compose.livebeer.ui.components.YellowButton
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.DividerGray
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.RedError
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.utils.formatPhoneHidden
import com.android.compose.livebeer.viewmodel.UserViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivationScreen(navController: NavController, userViewModel: UserViewModel) {
    val digits = remember { mutableStateListOf("", "", "", "") }
    val focusRequesters = List(4) { FocusRequester() }
    var isCodeError by remember { mutableStateOf(false) }
    val isCodeComplete = digits.all { it.isNotEmpty() }
    val phoneNumber = userViewModel.tempPhoneNumber
    val formattedHidden = formatPhoneHidden(phoneNumber)

    var timerSeconds by remember { mutableIntStateOf(59) }
    var timerActive by remember { mutableStateOf(true) }
    LaunchedEffect(timerActive) {
        if (timerActive) {
            while (timerSeconds > 0) {
                delay(1000)
                timerSeconds--
            }
            timerActive = false
        }
    }
    LaunchedEffect(digits[0], digits[1], digits[2], digits[3]) {
        if (isCodeError) isCodeError = false
    }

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
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(Modifier.height(Dimens.buttonHeight))
                Text(
                    text = "Введите номер активации",
                    style = Typography.h1,
                    color = DarkText
                )
                Text(
                    buildAnnotatedString {
                        withStyle(style = androidx.compose.ui.text.SpanStyle(color = GrayText)) {
                            append("Мы выслали его на номер ")
                        }
                        withStyle(style = androidx.compose.ui.text.SpanStyle(color = DarkText)) {
                            append(formattedHidden)
                        }
                    },
                    style = Typography.bodySmall,
                    modifier = Modifier.padding(top = Dimens.paddingMedium)
                )
                Spacer(Modifier.height(Dimens.paddingXXLarge))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(Dimens.paddingLarge),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    for (i in 0..3) {
                        Box(
                            Modifier
                                .weight(1f)
                                .height(Dimens.buttonHeight)
                        ) {
                            BasicTextField(
                                value = digits[i],
                                onValueChange = { newValue ->
                                    if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                                        val wasEmpty = digits[i].isEmpty()
                                        digits[i] = newValue
                                        if (newValue.isNotEmpty() && i < 3) {
                                            focusRequesters[i + 1].requestFocus()
                                        } else if (newValue.isEmpty() && !wasEmpty && i > 0) {
                                            focusRequesters[i - 1].requestFocus()
                                        }
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                textStyle = TextStyle(
                                    fontSize = Dimens.textHuge,
                                    textAlign = TextAlign.Center,
                                    color = if (isCodeError) RedError else DarkText
                                ),
                                decorationBox = { innerTextField ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .weight(1f),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (digits[i].isEmpty()) {
                                                Text(
                                                    text = "●",
                                                    fontSize = Dimens.textMedium,
                                                    color = if (isCodeError) RedError else GrayText
                                                )
                                            } else {
                                                innerTextField()
                                            }
                                        }
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .height(Dimens.divider)
                                                .background(
                                                    when {
                                                        isCodeError -> RedError
                                                        digits[i].isNotEmpty() -> DarkText
                                                        else -> DividerGray
                                                    }
                                                )
                                        )
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxSize()
                                    .focusRequester(focusRequesters[i])
                            )
                        }
                    }
                }

                if (isCodeError) {
                    Text(
                        text = "Неверный код",
                        color = RedError,
                        style = Typography.tiny,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = Dimens.paddingMedium),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.weight(1f))

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    YellowButton(
                        onClick = {
                            if (digits.joinToString("") == "1111") {
                                navController.navigate("home") {
                                    popUpTo("activation") { inclusive = true }
                                }
                            } else {
                                isCodeError = true
                            }
                        },
                        enabled = isCodeComplete && !isCodeError,
                        text = "Войти в систему"
                    )
                    Spacer(Modifier.height(Dimens.paddingLarge))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (timerActive) {
                            val minutes = timerSeconds / 60
                            val seconds = timerSeconds % 60
                            Text(
                                buildAnnotatedString {
                                    withStyle(androidx.compose.ui.text.SpanStyle(color = GrayText)) {
                                        append("Отправить код повторно можно через ")
                                    }
                                    withStyle(androidx.compose.ui.text.SpanStyle(color = DarkText)) {
                                        append("%02d:%02d".format(minutes, seconds))
                                    }
                                },
                                style = Typography.label
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = Blue,
                                modifier = Modifier.size(Dimens.iconSizeExtraSmall)
                            )
                            Spacer(modifier = Modifier.width(Dimens.paddingExtraSmall))
                            Text(
                                text = "Отправить код повторно",
                                color = Blue,
                                style = Typography.label
                            )
                        }
                    }
                    Spacer(Modifier.height(Dimens.paddingLarge))
                }
            }
        }
    }
}