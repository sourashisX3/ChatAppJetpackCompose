package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun ChatUnreadMessages(
    modifier: Modifier = Modifier,
    isMessageRead: Boolean,
    lastMessage: String,
    isMessageReadByRecipient: Boolean,
) {
    val iconTint =
        if (isMessageReadByRecipient) RetroTheme.colors.success else RetroTheme.colors.textMuted
    val textStyle =
        if (isMessageRead) RetroTheme.typography.body
        else RetroTheme.typography.body.copy(
            fontSize = 14.sp,
            color = RetroTheme.colors.textPrimary,
        )

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.tick_ic),
            contentDescription = "Read Icon",
            modifier = Modifier
                .size(14.dp)
                .padding(end = RetroTheme.spacing.xxs),
            colorFilter = ColorFilter.tint(iconTint),
        )
        RetroText(
            text = lastMessage,
            style = textStyle,
            color = if (isMessageReadByRecipient) RetroTheme.colors.textSecondary else RetroTheme.colors.textPrimary,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        )
    }
}
