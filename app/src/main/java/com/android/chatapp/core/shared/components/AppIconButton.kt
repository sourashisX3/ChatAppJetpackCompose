package com.android.chatapp.core.shared.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.chatapp.R
import com.android.chatapp.core.designsystem.RetroIconButton
import com.android.chatapp.core.designsystem.RetroTheme

@Composable
fun AppIconButton(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    iconPainter: Painter,
    size: Dp = 36.dp,
    iconSize: Dp = 18.dp,
    borderWidth: Dp = 2.dp,
    showBorder: Boolean = true,
    enforceMinTouchTarget: Boolean = true,
    onClick: () -> Unit,
) {
    val finalSize = if (enforceMinTouchTarget && size < 36.dp) 36.dp else size
    RetroIconButton(
        icon = iconPainter,
        contentDescription = contentDescription,
        onClick = onClick,
        modifier = modifier,
        size = finalSize,
        iconSize = iconSize,
        fillColor = RetroTheme.colors.surface,
        contentColor = RetroTheme.colors.textPrimary,
    )
}

@Composable
fun BackButton(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Back",
        iconPainter = painterResource(R.drawable.arrow_back_ic),
        onClick = onClick,
    )
}

@Composable
fun SearchIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Search",
        iconPainter = painterResource(R.drawable.search_ic),
        onClick = onClick,
    )
}

@Composable
fun ThreeDotIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "More Options",
        iconPainter = painterResource(R.drawable.three_dot_ic),
        onClick = onClick,
    )
}

@Composable
fun NotificationIcon(
    modifier: Modifier = Modifier,
    isNewNotification: Boolean = false,
    onClick: () -> Unit,
) {
    Box {
        AppIconButton(
            modifier = modifier,
            contentDescription = "Notifications",
            iconPainter = painterResource(R.drawable.notificaion_bell_ic),
            onClick = onClick,
        )
        if (isNewNotification) {
            RedDotIndicator(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 2.dp, top = 2.dp),
            )
        }
    }
}

@Composable
fun CrossIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Close",
        iconPainter = painterResource(R.drawable.cross_ic),
        onClick = onClick,
    )
}

@Composable
fun CallIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Call",
        iconPainter = painterResource(R.drawable.phone_call_ic),
        onClick = onClick,
    )
}

@Composable
fun VideoCallIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Video Call",
        iconPainter = painterResource(R.drawable.video_call_ic),
        onClick = onClick,
    )
}

@Composable
fun PencilEditIcon(modifier: Modifier = Modifier, onClick: () -> Unit) {
    AppIconButton(
        modifier = modifier,
        contentDescription = "Edit",
        iconPainter = painterResource(R.drawable.pencil_edit_ic),
        onClick = onClick,
    )
}

@Composable
fun SendMessageButton(modifier: Modifier = Modifier, onClick: () -> Unit) {
    RetroIconButton(
        icon = painterResource(R.drawable.paper_plane_ic),
        contentDescription = "Send Message",
        onClick = onClick,
        modifier = modifier,
        size = 52.dp,
        iconSize = 22.dp,
        fillColor = RetroTheme.colors.primary,
        contentColor = RetroTheme.colors.onPrimary,
    )
}

@Composable
fun RedDotIndicator(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(10.dp)
            .clip(CircleShape)
            .background(RetroTheme.colors.error)
            .border(2.dp, RetroTheme.colors.surface, CircleShape),
    )
}

@Preview(showBackground = true)
@Composable
fun AppIconButtonPreview() {
    AppIconButton(
        contentDescription = "Back",
        iconPainter = painterResource(R.drawable.arrow_back_ic),
        onClick = {},
    )
}
