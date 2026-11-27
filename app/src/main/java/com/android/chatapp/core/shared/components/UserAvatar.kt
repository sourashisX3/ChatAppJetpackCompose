package com.android.chatapp.core.shared.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroAvatar
import com.android.chatapp.core.designsystem.RetroPresence
import com.android.chatapp.core.designsystem.RetroTheme

enum class UserAvatarStats {
    NONE,
    EDITABLE,
    ONLINE,
    OFFLINE,
    AWAY,
    BUSY,
}

@Composable
fun UserAvatar(
    modifier: Modifier = Modifier,
    imageUrl: String,
    mode: UserAvatarStats = UserAvatarStats.NONE,
    size: Dp = 64.dp,
) {
    val presence = when (mode) {
        UserAvatarStats.ONLINE -> RetroPresence.Online
        UserAvatarStats.OFFLINE -> RetroPresence.Offline
        UserAvatarStats.AWAY -> RetroPresence.Away
        UserAvatarStats.BUSY -> RetroPresence.Busy
        UserAvatarStats.NONE, UserAvatarStats.EDITABLE -> null
    }
    RetroAvatar(
        imageUrl = imageUrl,
        modifier = modifier,
        size = size,
        presence = presence,
    )
}

@Preview(showBackground = true)
@Composable
fun UserAvatarPreview() {
    RetroTheme {
        UserAvatar(imageUrl = "")
    }
}
