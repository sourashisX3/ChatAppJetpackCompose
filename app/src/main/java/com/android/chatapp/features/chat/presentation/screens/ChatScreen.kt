package com.android.chatapp.features.chat.presentation.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.android.chatapp.core.designsystem.RetroChatBubble
import com.android.chatapp.core.designsystem.RetroDateChip
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.features.chat.presentation.components.SendMessageBox

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    Scaffold(
        modifier = modifier,
        containerColor = RetroTheme.colors.background,
        bottomBar = { SendMessageBox() },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = RetroTheme.spacing.lg),
        ) {
            item {
                Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
                RetroDateChip(date = "TODAY")
                Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
                RetroChatBubble(
                    message = "Yo! Welcome to EVO. Ready for a new quest?",
                    isOwn = false,
                    timestamp = "09:41",
                )
                RetroChatBubble(
                    message = "Always. Let's build something legendary.",
                    isOwn = true,
                    timestamp = "09:42",
                )
                RetroChatBubble(
                    message = "Send me the blueprint and I'll rally the squad.",
                    isOwn = false,
                    timestamp = "09:43",
                )
                RetroChatBubble(
                    message = "On it. First stop: the retro chat room.",
                    isOwn = true,
                    timestamp = "09:44",
                )
                Spacer(modifier = Modifier.height(RetroTheme.spacing.lg))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    RetroTheme {
        ChatScreen(navController = rememberNavController())
    }
}
