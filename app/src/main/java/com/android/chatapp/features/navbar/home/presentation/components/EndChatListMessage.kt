package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.chatapp.core.designsystem.RetroDivider

@Composable
fun EndChatListMessage(modifier: Modifier = Modifier) {
    RetroDivider(
        modifier = modifier,
        label = "You're all caught up",
    )
}
