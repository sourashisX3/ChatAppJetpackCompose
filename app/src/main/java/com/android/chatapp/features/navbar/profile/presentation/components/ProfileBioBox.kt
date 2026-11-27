package com.android.chatapp.features.navbar.profile.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.retroHardShadow

@Composable
fun ProfileBioBox(
    modifier: Modifier = Modifier,
    text: String,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .retroHardShadow(2.dp, 2.dp, RetroTheme.colors.outline, RetroTheme.shapes.card)
            .clip(RetroTheme.shapes.card)
            .background(RetroTheme.colors.surfaceVariant)
            .border(RetroTheme.borders.default, RetroTheme.colors.outlineStrong, RetroTheme.shapes.card)
            .padding(RetroTheme.spacing.lg),
    ) {
        RetroText(
            text = text,
            style = RetroTheme.typography.body,
            color = RetroTheme.colors.textPrimary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
        )
    }
}
