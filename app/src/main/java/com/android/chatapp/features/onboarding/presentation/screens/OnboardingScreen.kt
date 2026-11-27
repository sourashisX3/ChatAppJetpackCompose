package com.android.chatapp.features.onboarding.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.android.chatapp.core.config.navigation.Screen
import com.android.chatapp.core.designsystem.RetroBadge
import com.android.chatapp.core.designsystem.RetroButton
import com.android.chatapp.core.designsystem.RetroButtonVariant
import com.android.chatapp.core.designsystem.RetroCard
import com.android.chatapp.core.designsystem.RetroLogo
import com.android.chatapp.core.designsystem.RetroScreen
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    RetroScreen(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(RetroTheme.spacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            RetroLogo()
            Spacer(modifier = Modifier.height(RetroTheme.spacing.xxl))
            RetroText(
                text = "Welcome to EVO",
                style = RetroTheme.typography.headline,
                color = RetroTheme.colors.textPrimary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
            RetroText(
                text = "Retro chat for modern legends.",
                style = RetroTheme.typography.bodySmall,
                color = RetroTheme.colors.textSecondary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.xxl))
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
            ) {
                items(listOf(
                    Pair("Fast", "Lightweight and snappy."),
                    Pair("Pixel", "Arcade-inspired UI."),
                    Pair("Private", "OTP-based sign in."),
                )) { feature ->
                    RetroCard(
                        modifier = Modifier.width(150.dp),
                        header = null,
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(RetroTheme.spacing.md),
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            RetroBadge(
                                text = feature.first,
                                color = RetroTheme.colors.primaryContainer,
                                contentColor = RetroTheme.colors.onPrimaryContainer,
                            )
                            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
                            RetroText(
                                text = feature.second,
                                style = RetroTheme.typography.caption,
                                color = RetroTheme.colors.textMuted,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                maxLines = 3,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
                }
            }
            Spacer(modifier = Modifier.height(RetroTheme.spacing.xxl))
            RetroButton(
                text = "Get Started",
                onClick = { navController.navigate(Screen.SignIn.route) },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
            RetroButton(
                text = "I already have an account",
                variant = RetroButtonVariant.Outline,
                onClick = { navController.navigate(Screen.SignIn.route) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
