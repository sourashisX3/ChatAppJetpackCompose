package com.android.chatapp.features.navbar.home.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.android.chatapp.core.config.navigation.Screen
import com.android.chatapp.core.designsystem.RetroEmptyState
import com.android.chatapp.core.designsystem.RetroSectionHeader
import com.android.chatapp.core.designsystem.RetroScreen
import com.android.chatapp.core.designsystem.RetroTabs
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.features.navbar.home.presentation.components.ChatListTile
import com.android.chatapp.features.navbar.home.presentation.components.UserProfilesAndNames
import com.android.chatapp.core.shared.miscellaneous.NoDataFoundScreen

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    val tabs = listOf("CHATS", "CALLS", "GROUPS")
    var selectedTab by remember { mutableIntStateOf(0) }

    val userProfiles = listOf(
        "Nova", "Rex", "Zeus", "Luna", "Atlas", "Iris", "Juno", "Orion", "Selene", "Draco",
    )

    RetroScreen(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            RetroTabs(
                tabs = tabs,
                selectedIndex = selectedTab,
                onSelected = { selectedTab = it },
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    horizontal = RetroTheme.spacing.lg,
                    vertical = RetroTheme.spacing.sm,
                ),
            ) {
                item {
                    RetroSectionHeader(title = tabs[selectedTab])
                    Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
                }

                items(userProfiles) { name ->
                    ChatListTile(
                        imageUrl = "",
                        userName = name,
                        lastMessage = "Ready for a new quest?",
                        timestamp = "12:00 PM",
                        unreadMessageCount = 0,
                        isMessageRead = true,
                        isMessageReadByRecipient = true,
                        onClick = { navController.navigate(Screen.Chat.route) },
                    )
                    Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
                }

                if (userProfiles.isEmpty()) {
                    item {
                        NoDataFoundScreen()
                    }
                } else {
                    item {
                        Spacer(modifier = Modifier.height(RetroTheme.spacing.lg))
                    }
                    item {
                        RetroEmptyState(
                            title = "All caught up",
                            message = "No more messages to show right now.",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                        )
                    }
                }
            }
        }
    }
}
