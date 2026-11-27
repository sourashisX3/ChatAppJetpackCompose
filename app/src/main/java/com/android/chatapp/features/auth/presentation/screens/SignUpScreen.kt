package com.android.chatapp.features.auth.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.android.chatapp.core.config.navigation.Screen
import com.android.chatapp.core.designsystem.RetroBadge
import com.android.chatapp.core.designsystem.RetroButton
import com.android.chatapp.core.designsystem.RetroButtonVariant
import com.android.chatapp.core.designsystem.RetroSectionHeader
import com.android.chatapp.core.designsystem.RetroText
import com.android.chatapp.core.designsystem.RetroTextField
import com.android.chatapp.core.designsystem.RetroTheme
import com.android.chatapp.core.shared.components.BackButton
import com.android.chatapp.R

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    var type by remember { mutableStateOf("EMAIL") }
    var displayName by remember { mutableStateOf("") }
    var identifier by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var step by remember { mutableStateOf<AuthStep>(AuthStep.Request) }

    val iconRes = if (type == "EMAIL") R.drawable.email_ic else R.drawable.phone_ic

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(RetroTheme.spacing.lg),
    ) {
        BackButton(
            modifier = Modifier.padding(bottom = RetroTheme.spacing.xs),
            onClick = { navController.navigate(Screen.SignIn.route) },
        )
        RetroSectionHeader(title = when (step) {
            AuthStep.Request -> "Create Account"
            AuthStep.Verify -> "Verify Code"
        })
        Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
        RetroText(
            text = when (step) {
                AuthStep.Request -> "Pick a name and join the squad."
                AuthStep.Verify -> "Enter the code sent to $identifier."
            },
            style = RetroTheme.typography.body,
            color = RetroTheme.colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.md))

        if (step == AuthStep.Request) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
            ) {
                RetroButton(
                    text = "EMAIL",
                    onClick = { type = "EMAIL" },
                    variant = if (type == "EMAIL") RetroButtonVariant.Primary else RetroButtonVariant.Outline,
                    modifier = Modifier.weight(1f),
                )
                RetroButton(
                    text = "PHONE",
                    onClick = { type = "PHONE" },
                    variant = if (type == "PHONE") RetroButtonVariant.Primary else RetroButtonVariant.Outline,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
            RetroTextField(
                value = displayName,
                onValueChange = { displayName = it },
                placeholder = "Display name",
                leadingIcon = androidx.compose.ui.res.painterResource(R.drawable.profile_ic),
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
            RetroTextField(
                value = identifier,
                onValueChange = { identifier = it },
                placeholder = if (type == "EMAIL") "Enter your email" else "Enter your phone number",
                leadingIcon = androidx.compose.ui.res.painterResource(iconRes),
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
            RetroButton(
                text = "Send OTP",
                onClick = { step = AuthStep.Verify },
                modifier = Modifier.fillMaxWidth(),
            )
        } else {
            RetroTextField(
                value = code,
                onValueChange = { code = it },
                placeholder = "••••••",
                leadingIcon = androidx.compose.ui.res.painterResource(R.drawable.tick_ic),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.md))
            RetroButton(
                text = "Verify & Continue",
                onClick = { navController.navigate(Screen.Home.route) },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
            RetroButton(
                text = "Resend code",
                variant = RetroButtonVariant.Outline,
                onClick = { step = AuthStep.Request },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xl))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
        ) {
            RetroText(
                text = "Already have an account? ",
                style = RetroTheme.typography.caption,
                color = RetroTheme.colors.textSecondary,
            )
            RetroButton(
                text = "Sign in",
                variant = RetroButtonVariant.Outline,
                onClick = { navController.navigate(Screen.SignIn.route) },
            )
        }
    }
}
