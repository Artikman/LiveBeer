package com.android.compose.livebeer.ui.screens.registration

import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import com.android.compose.livebeer.ui.components.AppTopBar
import com.android.compose.livebeer.ui.components.YellowButtonWithLoading
import com.android.compose.livebeer.ui.theme.Blue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.RedError
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.utils.PhoneNumberTransformation
import com.android.compose.livebeer.viewmodel.UserViewModel
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(navController: NavController, userViewModel: UserViewModel) {
    var phoneInput by remember { mutableStateOf(TextFieldValue("")) }
    var nameInput by remember { mutableStateOf("") }
    var birthDateText by remember { mutableStateOf("") }
    var agreed by remember { mutableStateOf(false) }
    var isError by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    var nameError by remember { mutableStateOf<String?>(null) }
    var ageError by remember { mutableStateOf<String?>(null) }

    val datePickerState = rememberDatePickerState()
    var showDatePicker by remember { mutableStateOf(false) }

    val phoneDigits = phoneInput.text.filter { it.isDigit() }
    val isPhoneComplete = phoneDigits.length == 10

    val isNameValid = nameInput.length in 1..25
    LaunchedEffect(nameInput) {
        nameError = if (nameInput.length > 25) "Имя не должно превышать 25 символов" else null
    }

    val isBirthValid = run {
        if (birthDateText.isBlank()) return@run false
        val parts = birthDateText.split(".")
        if (parts.size != 3) return@run false
        try {
            val day = parts[0].toInt()
            val month = parts[1].toInt()
            val year = parts[2].toInt()
            val birthDate = Calendar.getInstance().apply { set(year, month - 1, day) }
            val today = Calendar.getInstance()
            val age = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR)
            val hasHadBirthday =
                today.get(Calendar.DAY_OF_YEAR) >= birthDate.get(Calendar.DAY_OF_YEAR)
            val actualAge = if (hasHadBirthday) age else age - 1
            actualAge >= 18
        } catch (_: Exception) {
            false
        }
    }
    LaunchedEffect(birthDateText) {
        ageError =
            if (birthDateText.isNotBlank() && !isBirthValid) "Вам должно быть не менее 18 лет" else null
    }

    val isFormValid = isPhoneComplete && isNameValid && isBirthValid && agreed
    val testPhone = "1111111111"

    LaunchedEffect(isLoading) {
        if (isLoading) {
            delay(2000)
            isLoading = false
            if (phoneDigits == testPhone) {
                userViewModel.tempPhoneNumber = phoneDigits
                userViewModel.userName = nameInput
                userViewModel.birthDate = birthDateText
                userViewModel.isAgreed = agreed
                navController.navigate("activation") {
                    popUpTo("registration") { inclusive = true }
                }
            } else {
                isError = true
            }
        }
    }
    LaunchedEffect(phoneInput.text) { isError = false }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val selectedDate = datePickerState.selectedDateMillis
                    if (selectedDate != null) {
                        val date = Date(selectedDate)
                        val format = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                        birthDateText = format.format(date)
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Отмена") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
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
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(Modifier.height(Dimens.buttonHeight))
                Text(
                    text = "Регистрация аккаунта",
                    style = Typography.h1,
                    color = DarkText
                )
                Text(
                    text = "Заполните поля данных ниже",
                    style = Typography.bodySmall,
                    color = GrayText,
                    modifier = Modifier.padding(top = Dimens.paddingMedium)
                )
                Spacer(Modifier.height(Dimens.paddingXLarge))

                Text(
                    text = "Номер телефона",
                    style = Typography.label,
                    color = GrayText,
                    modifier = Modifier.padding(bottom = Dimens.paddingExtraSmall)
                )
                OutlinedTextField(
                    value = phoneInput,
                    onValueChange = {
                        val digits = it.text.filter { ch -> ch.isDigit() }.take(10)
                        phoneInput = it.copy(text = digits, selection = TextRange(digits.length))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = Typography.bodyLarge.copy(
                        color = if (isError) RedError else DarkText
                    ),
                    leadingIcon = {
                        Text(
                            text = "+7",
                            style = Typography.bodyLarge.copy(
                                color = if (isError) RedError else GrayText
                            ),
                            modifier = Modifier.padding(start = Dimens.paddingMedium)
                        )
                    },
                    shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LightGray,
                        unfocusedBorderColor = LightGray,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        cursorColor = DarkText
                    ),
                    visualTransformation = PhoneNumberTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = isError,
                    singleLine = true
                )
                if (isError) {
                    Text(
                        text = "Ошибка в номере",
                        color = RedError,
                        style = Typography.tiny,
                        modifier = Modifier.padding(top = Dimens.paddingExtraSmall)
                    )
                }
                Spacer(Modifier.height(Dimens.paddingLarge))

                Text(
                    text = "Ваше имя",
                    style = Typography.label,
                    color = GrayText,
                    modifier = Modifier.padding(bottom = Dimens.paddingExtraSmall)
                )
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = Typography.bodyLarge.copy(color = DarkText),
                    placeholder = { Text("Введите имя", color = GrayText) },
                    shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LightGray,
                        unfocusedBorderColor = LightGray,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        cursorColor = DarkText
                    ),
                    singleLine = true,
                    isError = nameError != null
                )
                if (nameError != null) {
                    Text(
                        text = nameError!!,
                        color = RedError,
                        style = Typography.tiny,
                        modifier = Modifier.padding(top = Dimens.paddingExtraSmall)
                    )
                }
                Spacer(Modifier.height(Dimens.paddingLarge))

                Text(
                    text = "Дата рождения",
                    style = Typography.label,
                    color = GrayText,
                    modifier = Modifier.padding(bottom = Dimens.paddingExtraSmall)
                )
                OutlinedTextField(
                    value = birthDateText,
                    onValueChange = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true },
                    textStyle = Typography.bodyLarge.copy(color = DarkText),
                    placeholder = { Text("ДД.ММ.ГГ", color = GrayText) },
                    shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LightGray,
                        unfocusedBorderColor = LightGray,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        cursorColor = DarkText
                    ),
                    enabled = false,
                    readOnly = true,
                    isError = ageError != null
                )
                if (ageError != null) {
                    Text(
                        text = ageError!!,
                        color = RedError,
                        style = Typography.tiny,
                        modifier = Modifier.padding(top = Dimens.paddingExtraSmall)
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Checkbox(checked = agreed, onCheckedChange = { agreed = it })
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = DarkText)) {
                                append("Я согласен ")
                            }
                            withStyle(SpanStyle(color = Blue)) {
                                append("с условиями обработки персональных данных.")
                            }
                        },
                        style = Typography.label,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(Dimens.paddingXLarge))
                YellowButtonWithLoading(
                    onClick = { isLoading = true },
                    enabled = isFormValid,
                    isLoading = isLoading,
                    text = "Зарегистрироваться"
                )
                Spacer(Modifier.height(Dimens.paddingLarge))
            }
        }
    }
}