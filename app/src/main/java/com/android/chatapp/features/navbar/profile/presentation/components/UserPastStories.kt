package com.android.chatapp.features.navbar.profile.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun UserPastStories(
    itemsCnt: Int,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = RetroTheme.spacing.sm),
        horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
        verticalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
    ) {
        items(itemsCnt) { _ ->
            StoryBox(
                modifier = Modifier,
                imageUrl = "",
                storyDate = "Jan 1, 2023",
            )
        }
    }
}
