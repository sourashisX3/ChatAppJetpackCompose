package com.android.chatapp.core.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.retroHardShadow(
    offsetX: Dp = 3.dp,
    offsetY: Dp = 4.dp,
    color: Color = Color(0xFF171717),
    shape: Shape = RoundedCornerShape(6.dp),
): Modifier = drawBehind {
    translate(left = offsetX.toPx(), top = offsetY.toPx()) {
        drawRect(color)
    }
}
