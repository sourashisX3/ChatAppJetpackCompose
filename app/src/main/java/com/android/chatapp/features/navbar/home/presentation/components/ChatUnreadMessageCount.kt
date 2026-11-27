package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.retroHardShadow

@Composable
fun ChatUnreadMessageCount(
    modifier: Modifier = Modifier,
    unreadMessageCount: String,
) {
    val count = if (unreadMessageCount.length > 2) "99+" else unreadMessageCount
    Box(
        modifier = modifier
            .size(30.dp)
            .retroHardShadow(1.dp, 2.dp, RetroTheme.colors.outline, CircleShape)
            .clip(CircleShape)
            .background(RetroTheme.colors.primary)
            .border(2.dp, RetroTheme.colors.outline, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        RetroText(
            text = count,
            style = RetroTheme.typography.caption,
            color = RetroTheme.colors.onPrimary,
            maxLines = 1,
        )
    }
}
