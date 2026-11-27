package com.android.chatapp.features.chat.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroAvatar
import com.android.chatapp.core.designsystem.RetroPresence
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.RetroTopBar
import com.android.chatapp.core.shared.components.BackButton
import com.android.chatapp.core.shared.components.CallIcon
import com.android.chatapp.core.shared.components.VideoCallIcon

@Composable
fun ChatScreenTopBar(
    userName: String,
    userStatus: String,
    onBackClick: () -> Unit,
    onCallClick: () -> Unit,
    onVideoCallClick: () -> Unit,
) {
    RetroTopBar(
        title = userName,
        navigationIcon = {
            BackButton(modifier = Modifier.padding(end = 4.dp), onClick = onBackClick)
        },
        titleContent = {
            ChatScreenTitleContent(
                userName = userName,
                userStatus = userStatus,
                imageUrl = "",
            )
        },
        actions = {
            CallIcon(onClick = onCallClick)
            Spacer(modifier = Modifier.width(4.dp))
            VideoCallIcon(onClick = onVideoCallClick)
        },
    )
}

@Composable
fun ChatScreenTitleContent(
    userName: String,
    userStatus: String,
    imageUrl: String,
) {
    Row(
        modifier = Modifier.padding(start = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RetroAvatar(
            imageUrl = imageUrl,
            size = 42.dp,
            presence = RetroPresence.Online,
        )
        Column(modifier = Modifier.padding(start = RetroTheme.spacing.sm)) {
            RetroText(
                text = userName,
                style = RetroTheme.typography.title,
                color = RetroTheme.colors.textPrimary,
                maxLines = 1,
            )
            RetroText(
                text = userStatus,
                style = RetroTheme.typography.caption,
                color = RetroTheme.colors.success,
                maxLines = 1,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenTopBarPreview() {
    RetroTheme {
        ChatScreenTopBar(
            userName = "Sourashis Das",
            userStatus = "Online",
            onBackClick = {},
            onCallClick = {},
            onVideoCallClick = {},
        )
    }
}
