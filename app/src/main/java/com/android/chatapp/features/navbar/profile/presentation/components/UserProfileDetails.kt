package com.android.chatapp.features.navbar.profile.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroAvatar
import com.android.chatapp.core.designsystem.RetroBadge
import com.android.chatapp.core.designsystem.RetroPresence
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun UserProfileDetails(
    userProfileImageUrl: String,
    userName: String,
    userEmail: String,
    userPhone: String,
    memberSince: String,
    bio: String,
) {
    val colors = RetroTheme.colors
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        RetroAvatar(
            imageUrl = userProfileImageUrl,
            size = RetroTheme.dimensions.avatarLg,
            presence = RetroPresence.Online,
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.lg))
        RetroText(
            text = userName,
            style = RetroTheme.typography.headline,
            color = colors.textPrimary,
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RetroBadge(
                text = "ONLINE",
                color = colors.success,
                contentColor = colors.onSuccess,
            )
        }
        Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
        UserInfoRow(icon = R.drawable.email_ic, label = userEmail)
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
        UserInfoRow(icon = R.drawable.phone_ic, label = userPhone)
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
        RetroText(
            text = "Member since $memberSince",
            style = RetroTheme.typography.caption,
            color = colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.lg))
        ProfileBioBox(text = bio)
    }
}

@Composable
private fun UserInfoRow(icon: Int, label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = RetroTheme.spacing.lg),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.Icon(
            painter = androidx.compose.ui.res.painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = RetroTheme.colors.textMuted,
        )
        Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
        RetroText(
            text = label,
            style = RetroTheme.typography.body,
            color = RetroTheme.colors.textPrimary,
            maxLines = 2,
        )
    }
}
