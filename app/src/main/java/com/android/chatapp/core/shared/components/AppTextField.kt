package com.android.chatapp.core.shared.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroTextField
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun AppTextField(
    modifier: Modifier = Modifier,
    value: String,
    label: String? = null,
    leadingIcon: Painter? = null,
    onValueChange: (String) -> Unit,
    contentDescription: String? = null,
    trailingIcon: Painter? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    placeholderText: String? = null,
    supportingText: String? = null,
    singleLine: Boolean = true,
    maxLines: Int = 5,
    isError: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    shape: Shape = RoundedCornerShape(6.dp),
    colors: TextFieldColors? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    RetroTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        placeholder = placeholderText,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        onTrailingIconClick = onTrailingIconClick,
        supportingText = supportingText,
        isError = isError,
        enabled = enabled,
        readOnly = readOnly,
        singleLine = singleLine,
        maxLines = maxLines,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        shape = shape as? CornerBasedShape ?: RetroTheme.shapes.input,
        contentDescription = contentDescription,
        interactionSource = interactionSource,
    )
}

@Preview(showSystemUi = true)
@Composable
fun AppTextFieldPreview() {
    RetroTheme {
        AppTextField(
            value = "",
            label = "Email",
            placeholderText = "Enter your email",
            onValueChange = {},
            trailingIcon = painterResource(R.drawable.email_ic),
        )
    }
}
