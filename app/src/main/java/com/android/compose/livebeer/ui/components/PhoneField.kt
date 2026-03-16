package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.Normal
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.RedError
import com.android.compose.livebeer.ui.theme.Typography
import com.android.compose.livebeer.utils.PhoneNumberTransformation

@Composable
fun PhoneField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    isError: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = "+7",
            style = Typography.h2,
            color = if (isError) RedError else GrayText,
        )
        TextField(
            value = value,
            onValueChange = {
                val digits = it.text.filter { ch -> ch.isDigit() }.take(10)
                onValueChange(it.copy(text = digits, selection = TextRange(digits.length)))
            },
            modifier = Modifier
                .weight(1f)
                .background(Color.Transparent),
            textStyle = TextStyle(
                fontSize = Dimens.textLarge,
                fontWeight = Normal,
                lineHeight = Dimens.textLarge * 1.2f,
                color = if (isError) RedError else DarkText
            ),
            visualTransformation = PhoneNumberTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = DarkText
            ),
            singleLine = true
        )
    }
}