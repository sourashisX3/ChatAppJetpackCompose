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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroBadge
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.retroHardShadow

@Composable
fun StoryBox(
    modifier: Modifier = Modifier,
    imageUrl: String,
    storyDate: String,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.75f)
            .retroHardShadow(3.dp, 4.dp, RetroTheme.colors.outline, RetroTheme.shapes.card)
            .clip(RetroTheme.shapes.card)
            .background(RetroTheme.colors.surfaceVariant)
            .border(RetroTheme.borders.default, RetroTheme.colors.outlineStrong, RetroTheme.shapes.card),
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "User Story",
            modifier = Modifier
                .fillMaxSize()
                .clip(RetroTheme.shapes.card),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(R.drawable.picture_ic),
            error = painterResource(R.drawable.picture_ic),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(RetroTheme.spacing.sm),
        ) {
            RetroBadge(
                text = storyDate,
                color = RetroTheme.colors.surfaceVariant,
                contentColor = RetroTheme.colors.textPrimary,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StoryBoxPreview() {
    RetroTheme {
        StoryBox(
            imageUrl = "",
            storyDate = "Jan 1, 2023",
        )
    }
}
