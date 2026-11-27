package com.android.chatapp.core.shared.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.android.chatapp.core.constants.StringConstants
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.RetroTopBar

@Composable
fun AppTopBar(
    modifier: Modifier = Modifier,
    title: String = StringConstants.APP_NAME,
    subtitle: String? = null,
    onNotificationClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onMoreOptionsClick: () -> Unit = {},
    isNotificationIconVisible: Boolean = true,
    isSearchIconVisible: Boolean = false,
    isMoreIconVisible: Boolean = false,
    isNewNotification: Boolean = false,
) {
    val actions: @Composable RowScope.() -> Unit = {
        if (isSearchIconVisible) {
            SearchIcon(onClick = onSearchClick)
        }
        if (isMoreIconVisible) {
            ThreeDotIcon(onClick = onMoreOptionsClick)
        }
        if (isNotificationIconVisible) {
            NotificationIcon(onClick = onNotificationClick, isNewNotification = isNewNotification)
        }
    }

    RetroTopBar(
        modifier = modifier,
        title = title,
        subtitle = subtitle,
        actions = actions,
    )
}

@Preview(showBackground = true)
@Composable
fun AppTopBarPreview() {
    RetroTheme {
        AppTopBar(
            title = "EVO",
            subtitle = "Welcome back, Sourashis",
            isSearchIconVisible = true,
            isNotificationIconVisible = true,
            isNewNotification = true,
        )
    }
}
