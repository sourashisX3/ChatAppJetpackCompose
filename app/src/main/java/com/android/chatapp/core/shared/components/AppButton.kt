package com.android.chatapp.core.shared.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroButtonContent
import com.android.chatapp.core.designsystem.RetroButtonVariant
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun AppButton(
    modifier: Modifier = Modifier,
    buttonName: String,
    buttonTextStyle: TextStyle? = null,
    onButtonClick: () -> Unit,
    buttonColor: Color? = null,
    buttonHeight: Dp? = 52.dp,
    buttonWidth: Dp? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    outlined: Boolean = false,
    borderStroke: BorderStroke? = null,
    cornerRadius: Dp? = 6.dp,
) {
    val colors = RetroTheme.colors
    val contentColor = if (outlined) {
        buttonColor ?: colors.textPrimary
    } else {
        buttonColor ?: colors.onPrimary
    }
    val sizeModifier = if (buttonWidth != null) {
        modifier.width(buttonWidth)
    } else {
        modifier.fillMaxWidth()
    }

    RetroButtonContent(
        onClick = onButtonClick,
        modifier = sizeModifier,
        variant = if (outlined) RetroButtonVariant.Outline else RetroButtonVariant.Primary,
        fillColor = buttonColor,
        contentColor = contentColor,
        shape = RoundedCornerShape(cornerRadius ?: 6.dp),
        height = buttonHeight ?: RetroTheme.dimensions.buttonHeight,
        contentPadding = PaddingValues(
            horizontal = RetroTheme.spacing.lg,
            vertical = RetroTheme.spacing.xs,
        ),
    ) {
        if (leadingIcon != null) {
            leadingIcon()
            Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
        }
        Text(
            text = buttonName,
            style = (buttonTextStyle ?: RetroTheme.typography.button).copy(color = contentColor),
        )
        if (trailingIcon != null) {
            Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
            trailingIcon()
        }
    }
}
