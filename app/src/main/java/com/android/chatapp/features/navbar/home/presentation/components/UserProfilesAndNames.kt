package com.android.chatapp.features.navbar.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroAvatar
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.retroHardShadow

@Composable
fun UserProfilesAndNames(
    modifier: Modifier = Modifier,
    userName: String,
    isAddStory: Boolean = false,
    onClick: () -> Unit = { },
) {
    Column(
        modifier = modifier
            .height(96.dp)
            .width(92.dp)
            .clickable(onClick = onClick),
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RetroTheme.shapes.avatar)
                .background(RetroTheme.colors.surfaceVariant)
                .border(RetroTheme.borders.default, RetroTheme.colors.outline, RetroTheme.shapes.avatar)
                .retroHardShadow(2.dp, 2.dp, RetroTheme.colors.outline, RetroTheme.shapes.avatar),
        ) {
            RetroAvatar(
                imageUrl = "",
                size = 60.dp,
                presence = null,
                shape = RetroTheme.shapes.avatar,
            )
        }
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
        RetroText(
            text = userName,
            style = RetroTheme.typography.caption,
            color = RetroTheme.colors.textPrimary,
            maxLines = 1,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfilesAndNamesPreview() {
    RetroTheme {
        UserProfilesAndNames(userName = "Nova")
    }
}
