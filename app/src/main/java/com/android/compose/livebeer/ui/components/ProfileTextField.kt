package com.android.compose.livebeer.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.android.compose.livebeer.ui.theme.DarkText
import com.android.compose.livebeer.ui.theme.Dimens
import com.android.compose.livebeer.ui.theme.GrayText
import com.android.compose.livebeer.ui.theme.LightGray
import com.android.compose.livebeer.ui.theme.Typography

@Composable
fun ProfileOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Text(
        text = label,
        style = Typography.label,
        color = GrayText,
        modifier = Modifier.padding(bottom = Dimens.paddingExtraSmall)
    )
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        modifier = modifier.fillMaxWidth(),
        textStyle = Typography.bodyLarge.copy(color = DarkText),
        placeholder = { Text(placeholder, color = GrayText) },
        shape = RoundedCornerShape(Dimens.cornerRadiusSmall),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = LightGray,
            unfocusedBorderColor = LightGray,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            cursorColor = DarkText
        ),
        singleLine = true
    )
}