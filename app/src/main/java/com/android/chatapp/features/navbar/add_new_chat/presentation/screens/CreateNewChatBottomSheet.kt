package com.android.chatapp.features.navbar.add_new_chat.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.chatapp.core.designsystem.RetroBadge
import com.android.chatapp.core.designsystem.RetroTextField
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.designsystem.retroHardShadow
import com.android.chatapp.core.shared.components.AppIconButton
import com.android.chatapp.core.shared.components.BackButton
import com.android.chatapp.R

@Composable
fun CreateNewChatBottomSheet(modifier: Modifier = Modifier) {
    var searchText by remember { mutableStateOf("") }

    val contacts = listOf(
        "Nova", "Rex", "Zeus", "Luna", "Atlas", "Iris", "Juno", "Orion",
        "Selene", "Draco", "Freya", "Odin", "Loki", "Athena", "Hera",
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(RetroTheme.colors.background)
            .padding(RetroTheme.spacing.lg),
    ) {
        BackButton(onClick = {}, modifier = Modifier.padding(bottom = RetroTheme.spacing.sm))
        RetroTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = "Search contacts...",
            leadingIcon = androidx.compose.ui.res.painterResource(R.drawable.search_ic),
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
        Text(text = "Contacts", style = androidx.compose.material3.MaterialTheme.typography.labelLarge.copy(
            color = RetroTheme.colors.textPrimary,
            fontSize = 16.sp,
        ))
        Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
        ) {
            items(contacts) { name ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .retroHardShadow(2.dp, 2.dp, RetroTheme.colors.outline, RetroTheme.shapes.card)
                        .clip(RetroTheme.shapes.card)
                        .background(RetroTheme.colors.surface)
                        .border(RetroTheme.borders.default, RetroTheme.colors.outlineStrong, RetroTheme.shapes.card)
                        .padding(RetroTheme.spacing.sm)
                        .clickable { },
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(RetroTheme.spacing.sm),
                    ) {
                        androidx.compose.material3.Icon(
                            painter = androidx.compose.ui.res.painterResource(R.drawable.profile_ic),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = RetroTheme.colors.textMuted,
                        )
                        Text(
                            text = name,
                            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                            color = RetroTheme.colors.textPrimary,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(RetroTheme.spacing.xs))
            }
        }
    }
}
