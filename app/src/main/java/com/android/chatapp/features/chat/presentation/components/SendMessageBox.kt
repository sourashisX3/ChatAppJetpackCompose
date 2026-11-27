package com.android.chatapp.features.chat.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroTextField
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.shared.components.SendMessageButton

@Composable
fun SendMessageBox(onSend: (String) -> Unit = {}) {
    var message by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(RetroTheme.colors.background)
            .padding(horizontal = RetroTheme.spacing.lg, vertical = RetroTheme.spacing.sm),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
    ) {
        RetroTextField(
            value = message,
            onValueChange = { message = it },
            modifier = Modifier.weight(1f),
            placeholder = "Type a message...",
            leadingIcon = painterResource(R.drawable.comment_ic),
            singleLine = false,
            maxLines = 5,
        )
        SendMessageButton(
            modifier = Modifier.padding(bottom = 4.dp),
            onClick = {
                if (message.isNotBlank()) {
                    onSend(message.trim())
                    message = ""
                }
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SendMessageBoxPreview() {
    RetroTheme {
        SendMessageBox()
    }
}
