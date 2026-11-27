package com.android.chatapp.features.chat.presentation.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel

import com.android.chatapp.core.designsystem.RetroChatBubble
import com.android.chatapp.core.designsystem.RetroDateChip
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.features.chat.presentation.components.SendMessageBox
import com.android.chatapp.features.chat.presentation.viewmodel.ChatViewModel
import com.android.chatapp.features.chat.presentation.viewmodel.MessageUi

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: ChatViewModel = hiltViewModel()
) {
    val messages: List<MessageUi> by viewModel.messages.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadMessages()
    }

    Scaffold(
        modifier = modifier,
        containerColor = RetroTheme.colors.background,
        bottomBar = {
            SendMessageBox(onSend = { text ->
                viewModel.sendMessage(text)
            })
        },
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
            }

            items(count = messages.size) { index ->
                val message = messages[index]
                RetroChatBubble(
                    message = message.text,
                    isOwn = message.isOwn,
                    timestamp = message.timestamp
                )
            }

            item {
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
