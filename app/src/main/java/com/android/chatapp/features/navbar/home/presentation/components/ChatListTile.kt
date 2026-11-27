package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroAvatar
import com.android.chatapp.core.designsystem.RetroCard
import com.android.chatapp.core.designsystem.RetroPresence
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.shared.components.UserAvatarStats

@Composable
fun ChatListTile(
    modifier: Modifier = Modifier,
    imageUrl: String,
    userName: String,
    lastMessage: String? = null,
    timestamp: String,
    unreadMessageCount: Int = 0,
    isMessageRead: Boolean = false,
    isMessageReadByRecipient: Boolean = false,
    onClick: () -> Unit,
) {
    RetroCard(
        modifier = modifier.fillMaxWidth(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(RetroTheme.spacing.sm),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
        ) {
            RetroAvatar(
                imageUrl = imageUrl,
                size = 52.dp,
                presence = if (isMessageReadByRecipient) RetroPresence.Online else null,
            )
            Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
            Column(modifier = Modifier.weight(1f)) {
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
                Spacer(modifier = Modifier.padding(top = 2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ChatUnreadMessages(
                        modifier = Modifier.weight(1f),
                        isMessageRead = isMessageRead,
                        lastMessage = lastMessage ?: "",
                        isMessageReadByRecipient = isMessageReadByRecipient,
                    )
                    if (unreadMessageCount > 0) {
                        ChatUnreadMessageCount(unreadMessageCount = unreadMessageCount.toString())
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatListTilePreview() {
    RetroTheme {
        ChatListTile(
            imageUrl = "",
            userName = "Nova",
            lastMessage = "Ready for the next quest?",
            timestamp = "2:30 PM",
            unreadMessageCount = 2,
            isMessageRead = true,
            isMessageReadByRecipient = true,
            onClick = {},
        )
    }
}
