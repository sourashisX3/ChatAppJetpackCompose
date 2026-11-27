package com.android.chatapp.core.designsystem

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.android.chatapp.R

enum class RetroButtonVariant { Primary, Secondary, Accent, Danger, Outline, Ghost }

enum class RetroPresence { Online, Offline, Away, Busy }

data class RetroNavItem(
    val route: String,
    val label: String,
    val icon: Painter,
    val selectedIcon: Painter,
    val matchRoutes: List<String> = listOf(route),
)

@Composable
fun RetroScreen(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RetroTheme.colors.background),
        content = content,
    )
}

@Composable
fun RetroText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = RetroTheme.typography.body,
    color: Color = RetroTheme.colors.textPrimary,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    Text(
        text = text,
        modifier = modifier,
        style = style,
        color = color,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
    )
}

@Composable
fun RetroLogo(
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val colors = RetroTheme.colors
    val style = if (compact) RetroTheme.typography.title else RetroTheme.typography.headline
    Box(
        modifier = modifier
            .retroHardShadow(3.dp, 4.dp, colors.outline, RetroTheme.shapes.button)
            .clip(RetroTheme.shapes.button)
            .background(colors.primary)
            .border(RetroTheme.borders.default, colors.outline, RetroTheme.shapes.button)
            .padding(horizontal = RetroTheme.spacing.md, vertical = RetroTheme.spacing.sm),
        contentAlignment = Alignment.Center,
    ) {
        RetroText(text = "EVO", style = style, color = colors.onPrimary)
    }
}

@Composable
private fun RetroButtonSurface(
    onClick: () -> Unit,
    modifier: Modifier,
    fillColor: Color,
    contentColor: Color,
    shape: CornerBasedShape,
    height: Dp,
    enabled: Boolean,
    loading: Boolean,
    contentPadding: PaddingValues,
    content: @Composable RowScope.() -> Unit,
) {
    val colors = RetroTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val shadowX by animateDpAsState(
        targetValue = if (pressed) 0.dp else RetroTheme.dimensions.shadowX,
        label = "retroShadowX",
    )
    val shadowY by animateDpAsState(
        targetValue = if (pressed) 0.dp else RetroTheme.dimensions.shadowY,
        label = "retroShadowY",
    )

    Box(
        modifier = modifier
            .height(height)
            .retroHardShadow(shadowX, shadowY, colors.outline, shape)
            .clip(shape)
            .background(fillColor)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .clickable(
                enabled = enabled && !loading,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .alpha(if (enabled && !loading) 1f else 0.55f)
            .padding(contentPadding),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.offset(y = if (pressed) 1.dp else 0.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            content = content,
        )
    }
}

@Composable
fun RetroButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: RetroButtonVariant = RetroButtonVariant.Primary,
    enabled: Boolean = true,
    loading: Boolean = false,
    leadingIcon: Painter? = null,
    leadingTint: Boolean = true,
    small: Boolean = false,
    fillColor: Color? = null,
    contentColor: Color? = null,
    shape: CornerBasedShape = RetroTheme.shapes.button,
    height: Dp? = null,
) {
    val colors = RetroTheme.colors
    val resolvedFill = fillColor ?: when (variant) {
        RetroButtonVariant.Primary -> colors.primary
        RetroButtonVariant.Secondary -> colors.secondary
        RetroButtonVariant.Accent -> colors.accent
        RetroButtonVariant.Danger -> colors.error
        RetroButtonVariant.Outline -> colors.surface
        RetroButtonVariant.Ghost -> colors.background
    }
    val resolvedContent = contentColor ?: when (variant) {
        RetroButtonVariant.Primary -> colors.onPrimary
        RetroButtonVariant.Secondary -> colors.onSecondary
        RetroButtonVariant.Accent -> colors.onAccent
        RetroButtonVariant.Danger -> colors.onError
        RetroButtonVariant.Outline -> colors.textPrimary
        RetroButtonVariant.Ghost -> colors.textSecondary
    }
    val effectiveFill = if (enabled && !loading) resolvedFill else colors.surfaceMuted
    val effectiveContent = if (enabled && !loading) resolvedContent else colors.textMuted

    RetroButtonSurface(
        onClick = onClick,
        modifier = modifier,
        fillColor = effectiveFill,
        contentColor = effectiveContent,
        shape = shape,
        height = height ?: if (small) RetroTheme.dimensions.buttonHeightSmall else RetroTheme.dimensions.buttonHeight,
        enabled = enabled,
        loading = loading,
        contentPadding = PaddingValues(
            horizontal = if (small) RetroTheme.spacing.md else RetroTheme.spacing.xl,
            vertical = RetroTheme.spacing.xs,
        ),
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(if (small) 14.dp else 16.dp),
                color = effectiveContent,
                strokeWidth = 2.dp,
            )
            Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
        } else if (leadingIcon != null) {
            Icon(
                painter = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(if (small) 14.dp else 18.dp),
                tint = if (leadingTint) effectiveContent else Color.Unspecified,
            )
            Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
        }
        RetroText(
            text = text,
            style = if (small) RetroTheme.typography.caption else RetroTheme.typography.button,
            color = effectiveContent,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun RetroButtonContent(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: RetroButtonVariant = RetroButtonVariant.Primary,
    enabled: Boolean = true,
    fillColor: Color? = null,
    contentColor: Color? = null,
    shape: CornerBasedShape = RetroTheme.shapes.button,
    height: Dp = RetroTheme.dimensions.buttonHeight,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = RetroTheme.spacing.xl,
        vertical = RetroTheme.spacing.xs,
    ),
    content: @Composable RowScope.() -> Unit,
) {
    val colors = RetroTheme.colors
    val resolvedFill = fillColor ?: when (variant) {
        RetroButtonVariant.Primary -> colors.primary
        RetroButtonVariant.Secondary -> colors.secondary
        RetroButtonVariant.Accent -> colors.accent
        RetroButtonVariant.Danger -> colors.error
        RetroButtonVariant.Outline -> colors.surface
        RetroButtonVariant.Ghost -> colors.background
    }
    val resolvedContent = contentColor ?: when (variant) {
        RetroButtonVariant.Primary -> colors.onPrimary
        RetroButtonVariant.Secondary -> colors.onSecondary
        RetroButtonVariant.Accent -> colors.onAccent
        RetroButtonVariant.Danger -> colors.onError
        RetroButtonVariant.Outline -> colors.textPrimary
        RetroButtonVariant.Ghost -> colors.textSecondary
    }
    RetroButtonSurface(
        onClick = onClick,
        modifier = modifier,
        fillColor = if (enabled) resolvedFill else colors.surfaceMuted,
        contentColor = resolvedContent,
        shape = shape,
        height = height,
        enabled = enabled,
        loading = false,
        contentPadding = contentPadding,
        content = content,
    )
}

@Composable
fun RetroIconButton(
    icon: Painter,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 18.dp,
    fillColor: Color = RetroTheme.colors.surface,
    contentColor: Color = RetroTheme.colors.textPrimary,
    enabled: Boolean = true,
    shape: CornerBasedShape = RetroTheme.shapes.button,
) {
    val colors = RetroTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val shadowX by animateDpAsState(
        targetValue = if (pressed) 0.dp else 2.dp,
        label = "iconShadowX",
    )
    val shadowY by animateDpAsState(
        targetValue = if (pressed) 0.dp else 3.dp,
        label = "iconShadowY",
    )
    Box(
        modifier = modifier
            .size(size)
            .retroHardShadow(shadowX, shadowY, colors.outline, shape)
            .clip(shape)
            .background(if (enabled) fillColor else colors.surfaceMuted)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .alpha(if (enabled) 1f else 0.55f),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize),
            tint = if (enabled) contentColor else colors.textMuted,
        )
    }
}

@Composable
fun RetroCard(
    modifier: Modifier = Modifier,
    header: String? = null,
    headerColor: Color = RetroTheme.colors.surfaceVariant,
    contentPadding: PaddingValues = PaddingValues(RetroTheme.spacing.lg),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = RetroTheme.colors
    val shape = RetroTheme.shapes.card
    Column(
        modifier = modifier
            .retroHardShadow(RetroTheme.dimensions.shadowX, RetroTheme.dimensions.shadowY, colors.outline, shape)
            .clip(shape)
            .background(colors.surface)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    ) {
        if (header != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerColor)
                    .padding(horizontal = RetroTheme.spacing.lg, vertical = RetroTheme.spacing.sm),
            ) {
                RetroText(
                    text = header,
                    style = RetroTheme.typography.label,
                    color = colors.textPrimary,
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(RetroTheme.borders.default)
                    .background(colors.outline),
            )
        }
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}

@Composable
fun RetroTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    maxLines: Int = 6,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    shape: CornerBasedShape = RetroTheme.shapes.input,
    contentDescription: String? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    val colors = RetroTheme.colors
    val interaction = interactionSource ?: remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    val borderColor = when {
        isError -> colors.error
        focused -> colors.primary
        else -> colors.outlineStrong
    }

    Column(modifier = modifier) {
        if (label != null) {
            RetroText(
                text = label,
                style = RetroTheme.typography.caption,
                color = if (isError) colors.error else colors.textSecondary,
                modifier = Modifier.padding(start = RetroTheme.spacing.xs, bottom = RetroTheme.spacing.xxs),
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .retroHardShadow(2.dp, 3.dp, colors.outline, shape)
                .clip(shape)
                .background(if (enabled) colors.surface else colors.surfaceMuted)
                .border(
                    BorderStroke(
                        if (focused) RetroTheme.borders.emphasis else RetroTheme.borders.default,
                        borderColor,
                    ),
                    shape,
                )
                .alpha(if (enabled) 1f else 0.6f)
                .padding(horizontal = RetroTheme.spacing.md),
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                enabled = enabled,
                readOnly = readOnly,
                singleLine = singleLine,
                maxLines = if (singleLine) 1 else maxLines,
                visualTransformation = visualTransformation,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                interactionSource = interaction,
                textStyle = RetroTheme.typography.body.copy(
                    color = if (enabled) colors.textPrimary else colors.textMuted,
                ),
                cursorBrush = SolidColor(colors.primary),
                decorationBox = { innerTextField ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = RetroTheme.dimensions.inputHeight)
                            .padding(vertical = if (singleLine) 0.dp else RetroTheme.spacing.sm),
                        verticalAlignment = if (singleLine) Alignment.CenterVertically else Alignment.Top,
                    ) {
                        if (leadingIcon != null) {
                            Icon(
                                painter = leadingIcon,
                                contentDescription = null,
                                modifier = Modifier
                                    .padding(end = RetroTheme.spacing.sm)
                                    .size(18.dp),
                                tint = if (isError) colors.error else colors.textMuted,
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            if (value.isEmpty() && placeholder != null) {
                                RetroText(
                                    text = placeholder,
                                    style = RetroTheme.typography.body,
                                    color = colors.textMuted,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            innerTextField()
                        }
                        if (trailingIcon != null) {
                            Box(
                                modifier = Modifier
                                    .padding(start = RetroTheme.spacing.sm)
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .then(
                                        if (onTrailingIconClick != null) {
                                            Modifier.clickable(onClick = onTrailingIconClick)
                                        } else {
                                            Modifier
                                        },
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    painter = trailingIcon,
                                    contentDescription = contentDescription,
                                    modifier = Modifier.size(18.dp),
                                    tint = if (isError) colors.error else colors.textMuted,
                                )
                            }
                        }
                    }
                },
            )
        }
        if (supportingText != null) {
            RetroText(
                text = supportingText,
                style = RetroTheme.typography.caption,
                color = if (isError) colors.error else colors.textMuted,
                modifier = Modifier.padding(start = RetroTheme.spacing.xs, top = RetroTheme.spacing.xxs),
            )
        }
    }
}

@Composable
fun RetroAvatar(
    imageUrl: String,
    modifier: Modifier = Modifier,
    size: Dp = RetroTheme.dimensions.avatarMd,
    presence: RetroPresence? = null,
    shape: CornerBasedShape = RetroTheme.shapes.avatar,
    backgroundColor: Color = RetroTheme.colors.surfaceVariant,
    borderColor: Color = RetroTheme.colors.outlineStrong,
) {
    val colors = RetroTheme.colors
    val presenceColor = when (presence) {
        RetroPresence.Online -> colors.success
        RetroPresence.Offline -> colors.textMuted
        RetroPresence.Away -> colors.warning
        RetroPresence.Busy -> colors.error
        null -> null
    }
    Box(
        modifier = modifier
            .size(size)
            .retroHardShadow(2.dp, 2.dp, colors.outline, shape)
            .clip(shape)
            .background(backgroundColor)
            .border(BorderStroke(RetroTheme.borders.default, borderColor), shape),
    ) {
        if (imageUrl.isBlank()) {
            Image(
                painter = painterResource(R.drawable.profile_placeholder),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(shape),
            )
        } else {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.profile_placeholder),
                error = painterResource(R.drawable.profile_placeholder),
                fallback = painterResource(R.drawable.profile_placeholder),
                modifier = Modifier
                    .fillMaxSize()
                    .clip(shape),
            )
        }
        if (presenceColor != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(RetroTheme.spacing.xxs)
                    .size(size * 0.28f)
                    .clip(CircleShape)
                    .background(presenceColor)
                    .border(RetroTheme.borders.default, colors.surface, CircleShape),
            )
        }
    }
}

@Composable
fun RetroBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = RetroTheme.colors.secondary,
    contentColor: Color = RetroTheme.colors.onSecondary,
) {
    val colors = RetroTheme.colors
    val shape = RetroTheme.shapes.badge
    Box(
        modifier = modifier
            .retroHardShadow(1.dp, 2.dp, colors.outline, shape)
            .clip(shape)
            .background(color)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .padding(horizontal = RetroTheme.spacing.sm, vertical = RetroTheme.spacing.xxs),
    ) {
        RetroText(
            text = text,
            style = RetroTheme.typography.label,
            color = contentColor,
            maxLines = 1,
        )
    }
}

@Composable
fun RetroDivider(
    modifier: Modifier = Modifier,
    label: String? = null,
    color: Color = RetroTheme.colors.outline,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.sm),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(RetroTheme.borders.default)
                .background(color),
        )
        if (label != null) {
            RetroText(
                text = label,
                style = RetroTheme.typography.caption,
                color = RetroTheme.colors.textMuted,
                maxLines = 1,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(RetroTheme.borders.default)
                    .background(color),
            )
        }
    }
}

@Composable
fun RetroSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RetroText(
            text = title,
            style = RetroTheme.typography.title,
            color = RetroTheme.colors.textPrimary,
            modifier = Modifier.weight(1f),
        )
        action?.invoke()
    }
}

@Composable
fun RetroTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = RetroTheme.colors
    val shape = RetroTheme.shapes.button
    Row(
        modifier = modifier
            .fillMaxWidth()
            .retroHardShadow(2.dp, 3.dp, colors.outline, shape)
            .clip(shape)
            .background(colors.surface)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .padding(RetroTheme.spacing.xs),
        horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.xs),
    ) {
        tabs.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RetroTheme.shapes.chip)
                    .background(if (selected) colors.primary else Color.Transparent)
                    .then(
                        if (selected) {
                            Modifier.border(
                                RetroTheme.borders.default,
                                colors.outlineStrong,
                                RetroTheme.shapes.chip,
                            )
                        } else {
                            Modifier
                        },
                    )
                    .clickable { onSelected(index) }
                    .padding(vertical = RetroTheme.spacing.sm),
                contentAlignment = Alignment.Center,
            ) {
                RetroText(
                    text = label,
                    style = RetroTheme.typography.label,
                    color = if (selected) colors.onPrimary else colors.textSecondary,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
fun RetroStat(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    color: Color = RetroTheme.colors.primary,
    contentColor: Color = RetroTheme.colors.onPrimary,
) {
    val colors = RetroTheme.colors
    val shape = RetroTheme.shapes.badge
    Column(
        modifier = modifier
            .retroHardShadow(2.dp, 2.dp, colors.outline, shape)
            .clip(shape)
            .background(color)
            .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
            .padding(horizontal = RetroTheme.spacing.md, vertical = RetroTheme.spacing.sm),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        RetroText(text = value, style = RetroTheme.typography.title, color = contentColor)
        RetroText(text = label, style = RetroTheme.typography.caption, color = contentColor)
    }
}

@Composable
fun RetroTopBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    navigationIcon: (@Composable () -> Unit)? = null,
    titleContent: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = RetroTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.background)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = RetroTheme.dimensions.topBarHeight)
                .padding(horizontal = RetroTheme.spacing.lg, vertical = RetroTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (navigationIcon != null) {
                navigationIcon()
                Spacer(modifier = Modifier.width(RetroTheme.spacing.sm))
            }
            if (titleContent != null) {
                Box(modifier = Modifier.weight(1f)) {
                    titleContent()
                }
            } else {
                Column(modifier = Modifier.weight(1f)) {
                    RetroText(
                        text = title,
                        style = RetroTheme.typography.title,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (subtitle != null) {
                        RetroText(
                            text = subtitle,
                            style = RetroTheme.typography.caption,
                            color = colors.textMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
                content = actions,
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(RetroTheme.borders.default)
                .background(colors.outline),
        )
    }
}

@Composable
fun RetroBottomBar(
    items: List<RetroNavItem>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = RetroTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface)
            .navigationBarsPadding(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(RetroTheme.borders.default)
                .background(colors.outline),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(RetroTheme.dimensions.bottomBarHeight)
                .padding(horizontal = RetroTheme.spacing.sm, vertical = RetroTheme.spacing.xs),
            horizontalArrangement = Arrangement.spacedBy(RetroTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                val selected = item.matchRoutes.any { match ->
                    currentRoute == match || currentRoute.startsWith(match)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RetroTheme.shapes.button)
                        .background(if (selected) colors.surfaceVariant else Color.Transparent)
                        .then(
                            if (selected) {
                                Modifier
                                    .retroHardShadow(1.dp, 2.dp, colors.outline, RetroTheme.shapes.button)
                                    .border(
                                        RetroTheme.borders.default,
                                        colors.outlineStrong,
                                        RetroTheme.shapes.button,
                                    )
                            } else {
                                Modifier
                            },
                        )
                        .clickable { if (!selected) onNavigate(item.route) },
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = if (selected) item.selectedIcon else item.icon,
                            contentDescription = item.label,
                            modifier = Modifier.size(20.dp),
                            tint = if (selected) colors.textPrimary else colors.textMuted,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        RetroText(
                            text = item.label,
                            style = RetroTheme.typography.caption,
                            color = if (selected) colors.textPrimary else colors.textMuted,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RetroChatBubble(
    message: String,
    isOwn: Boolean,
    modifier: Modifier = Modifier,
    timestamp: String? = null,
) {
    val colors = RetroTheme.colors
    val shape = RoundedCornerShape(
        topStart = 8.dp,
        topEnd = 8.dp,
        bottomStart = if (isOwn) 8.dp else 2.dp,
        bottomEnd = if (isOwn) 2.dp else 8.dp,
    )
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = RetroTheme.spacing.xxs),
        horizontalArrangement = if (isOwn) Arrangement.End else Arrangement.Start,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .retroHardShadow(2.dp, 3.dp, colors.outline, shape)
                .clip(shape)
                .background(if (isOwn) colors.primaryContainer else colors.surface)
                .border(BorderStroke(RetroTheme.borders.default, colors.outlineStrong), shape)
                .padding(horizontal = RetroTheme.spacing.md, vertical = RetroTheme.spacing.sm),
        ) {
            RetroText(
                text = message,
                style = RetroTheme.typography.body,
                color = colors.textPrimary,
            )
            if (timestamp != null) {
                RetroText(
                    text = timestamp,
                    style = RetroTheme.typography.caption,
                    color = colors.textMuted,
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(top = RetroTheme.spacing.xxs),
                )
            }
        }
    }
}

@Composable
fun RetroDateChip(
    date: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        RetroBadge(
            text = date,
            color = RetroTheme.colors.surfaceVariant,
            contentColor = RetroTheme.colors.textSecondary,
        )
    }
}

@Composable
fun RetroEmptyState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
) {
    val colors = RetroTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(RetroTheme.spacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .size(104.dp)
                .retroHardShadow(3.dp, 4.dp, colors.outline, RetroTheme.shapes.card)
                .clip(RetroTheme.shapes.card)
                .background(colors.secondary)
                .border(BorderStroke(RetroTheme.borders.emphasis, colors.outlineStrong), RetroTheme.shapes.card),
            contentAlignment = Alignment.Center,
        ) {
            RetroText(
                text = "!",
                style = RetroTheme.typography.display,
                color = colors.onSecondary,
            )
        }
        Spacer(modifier = Modifier.height(RetroTheme.spacing.xl))
        RetroText(
            text = title,
            style = RetroTheme.typography.title,
            color = colors.textPrimary,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(RetroTheme.spacing.sm))
        RetroText(
            text = message,
            style = RetroTheme.typography.body,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
        )
    }
}
