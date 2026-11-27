package com.android.chatapp.features.navbar.profile.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.chatapp.core.designsystem.RetroCard
import com.android.chatapp.core.designsystem.RetroEmptyState
import com.android.chatapp.core.designsystem.RetroSectionHeader
import com.android.chatapp.core.designsystem.RetroScreen
import com.android.chatapp.core.designsystem.RetroStat
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.shared.components.AppButton
import com.android.chatapp.features.navbar.profile.presentation.components.StoryBox
import com.android.chatapp.features.navbar.profile.presentation.components.UserProfileDetails
import com.android.chatapp.features.navbar.profile.presentation.components.UserPastStories

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
) {
    val gridState = rememberLazyGridState()

    RetroScreen(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            RetroSectionHeader(title = "Profile")
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))

            RetroCard(
                modifier = Modifier.fillMaxWidth().padding(horizontal = RetroTheme.spacing.lg),
                header = "Player Profile",
            ) {
                UserProfileDetails(
                    userProfileImageUrl = "",
                    userName = "Sourashis Das",
                    userEmail = "sourashis@example.com",
                    userPhone = "+1 234 567 890",
                    memberSince = "Jan 2020",
                    bio = "Retro chat pioneer. Building legendary conversations one message at a time.",
                )
                Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RetroStat(value = "42", label = "Messages")
                    RetroStat(value = "12", label = "Friends")
                    RetroStat(value = "7", label = "Streak")
                }
                Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    AppButton(
                        modifier = Modifier.width(220.dp),
                        buttonName = "Edit Profile",
                        onButtonClick = {},
                        outlined = true,
                    )
                }
                Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
            }

            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))

            RetroSectionHeader(
                title = "Past Stories",
                action = { /* see all */ },
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                state = gridState,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = RetroTheme.spacing.lg, vertical = RetroTheme.spacing.sm),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(RetroTheme.spacing.sm),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(RetroTheme.spacing.sm),
            ) {
                items(8) { _ ->
                    StoryBox(
                        modifier = Modifier,
                        imageUrl = "",
                        storyDate = "Jan 1, 2023",
                    )
                }
            }

            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))

            RetroEmptyState(
                title = "No stories yet",
                message = "Capture your first adventure.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = RetroTheme.spacing.lg)
                    .height(140.dp),
            )
        }
    }
}
