package com.arman.dev.sdui.core.style

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.CornerRadius
import com.arman.dev.sdui.core.model.Dimension
import com.arman.dev.sdui.core.model.Spacing
import com.arman.dev.sdui.core.model.Style
import com.arman.dev.sdui.core.model.Visibility

/**
 * Default, ordered style appliers.
 *
 * Order is intentional:
 * margin → size → elevation/background/border/clip → padding → visibility
 */
object DefaultStyleAppliers {

    val all: List<StyleModifierApplier> = listOf(
        MarginApplier,
        SizeApplier,
        SurfaceApplier,
        PaddingApplier,
        VisibilityApplier,
    )

    object MarginApplier : StyleModifierApplier {
        override fun apply(style: Style, modifier: Modifier): Modifier {
            val margin = style.margin ?: return modifier
            return modifier.padding(margin.toPaddingValues())
        }
    }

    object SizeApplier : StyleModifierApplier {
        override fun apply(style: Style, modifier: Modifier): Modifier {
            var result = modifier
            result = result.thenWidth(style.width)
            result = result.thenHeight(style.height)
            return result
        }

        private fun Modifier.thenWidth(dimension: Dimension?): Modifier =
            when (dimension) {
                null -> this
                Dimension.Fill -> fillMaxWidth()
                Dimension.Wrap -> wrapContentWidth()
                is Dimension.Exact -> width(dimension.value.dp)
            }

        private fun Modifier.thenHeight(dimension: Dimension?): Modifier =
            when (dimension) {
                null -> this
                Dimension.Fill -> fillMaxHeight()
                Dimension.Wrap -> wrapContentHeight()
                is Dimension.Exact -> height(dimension.value.dp)
            }
    }

    /**
     * Elevation, background, border, and corner radius share one [Shape]
     * so surface styling stays consistent.
     */
    object SurfaceApplier : StyleModifierApplier {
        override fun apply(style: Style, modifier: Modifier): Modifier {
            val shape = style.cornerRadius.toShape()
            var result = modifier

            val elevation = style.elevation
            if (elevation != null && elevation > 0f) {
                result = result.shadow(
                    elevation = elevation.dp,
                    shape = shape,
                    clip = false,
                )
            }

            val background = style.background
            if (background != null) {
                result = result
                    .clip(shape)
                    .background(color = background.toColor(), shape = shape)
            } else if (style.cornerRadius != null) {
                result = result.clip(shape)
            }

            val border = style.border
            if (border != null) {
                result = result.border(
                    width = border.width.dp,
                    color = border.color.toColor(),
                    shape = shape,
                )
            }

            return result
        }
    }

    object PaddingApplier : StyleModifierApplier {
        override fun apply(style: Style, modifier: Modifier): Modifier {
            val padding = style.padding ?: return modifier
            return modifier.padding(padding.toPaddingValues())
        }
    }

    object VisibilityApplier : StyleModifierApplier {
        override fun apply(style: Style, modifier: Modifier): Modifier =
            when (style.visibility) {
                Visibility.Visible -> modifier
                Visibility.Invisible -> modifier.alpha(0f)
                Visibility.Gone -> modifier.size(0.dp)
            }
    }
}

internal fun Spacing.toPaddingValues(): androidx.compose.foundation.layout.PaddingValues =
    androidx.compose.foundation.layout.PaddingValues(
        start = start.dp,
        top = top.dp,
        end = end.dp,
        bottom = bottom.dp,
    )

internal fun CornerRadius?.toShape(): Shape {
    if (this == null) return RectangleShape
    return RoundedCornerShape(
        topStart = topStart.dp,
        topEnd = topEnd.dp,
        bottomEnd = bottomEnd.dp,
        bottomStart = bottomStart.dp,
    )
}

/**
 * Parses `#RGB`, `#RRGGBB`, and `#AARRGGBB` (with optional leading `#`).
 * Falls back to [Color.Unspecified] when parsing fails.
 */
fun String.toColor(): Color {
    val hex = removePrefix("#")
    return try {
        when (hex.length) {
            3 -> {
                val r = hex[0].digitToColorChannel()
                val g = hex[1].digitToColorChannel()
                val b = hex[2].digitToColorChannel()
                Color(red = r, green = g, blue = b, alpha = 1f)
            }
            6 -> {
                val value = hex.toLong(16)
                Color(
                    red = ((value shr 16) and 0xFF) / 255f,
                    green = ((value shr 8) and 0xFF) / 255f,
                    blue = (value and 0xFF) / 255f,
                    alpha = 1f,
                )
            }
            8 -> {
                val value = hex.toLong(16)
                Color(
                    red = ((value shr 16) and 0xFF) / 255f,
                    green = ((value shr 8) and 0xFF) / 255f,
                    blue = (value and 0xFF) / 255f,
                    alpha = ((value shr 24) and 0xFF) / 255f,
                )
            }
            else -> Color.Unspecified
        }
    } catch (_: NumberFormatException) {
        Color.Unspecified
    }
}

private fun Char.digitToColorChannel(): Float {
    val digit = digitToInt(16)
    return ((digit shl 4) or digit) / 255f
}
