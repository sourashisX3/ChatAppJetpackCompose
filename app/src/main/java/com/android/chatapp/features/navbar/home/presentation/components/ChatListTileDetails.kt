package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun ChatListTileDetails(
    modifier: Modifier = Modifier,
    userName: String,
    lastMessage: String,
    timestamp: String,
    unreadMessageCount: String,
    isMessageRead: Boolean,
    isMessageReadByRecipient: Boolean,
) {
    val isUnreadMessage = unreadMessageCount != "0"

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RetroText(
                text = userName,
                style = RetroTheme.typography.title,
                color = RetroTheme.colors.textPrimary,
                maxLines = 1,
            )
            RetroText(
                text = timestamp,
                style = RetroTheme.typography.caption,
                color = RetroTheme.colors.textMuted,
                maxLines = 1,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ChatUnreadMessages(
                isMessageRead = isMessageRead,
                lastMessage = lastMessage,
                isMessageReadByRecipient = isMessageReadByRecipient,
            )
            if (isUnreadMessage) {
                ChatUnreadMessageCount(unreadMessageCount = unreadMessageCount)
            }
        }
    }
}
