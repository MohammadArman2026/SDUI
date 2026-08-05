package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.Alignment as StyleAlignment
import com.arman.dev.sdui.core.model.Style
import com.arman.dev.sdui.core.style.toComposeAlignment

/**
 * Scope modifiers for layout child slots.
 *
 * Child renderers still own full [Style] mapping; parents only apply
 * properties that require Row/Column/Box scope (weight, align).
 */
internal fun RowScope.rowChildSlot(style: Style): Modifier {
    val weight = style.weight
    return if (weight != null && weight > 0f) Modifier.weight(weight) else Modifier
}

internal fun ColumnScope.columnChildSlot(style: Style): Modifier {
    val weight = style.weight
    return if (weight != null && weight > 0f) Modifier.weight(weight) else Modifier
}

internal fun BoxScope.boxChildSlot(style: Style): Modifier {
    val alignment = style.alignment?.toComposeAlignment() ?: return Modifier
    return Modifier.align(alignment)
}

internal fun StyleAlignment?.toHorizontalAlignment(): Alignment.Horizontal =
    when (this) {
        StyleAlignment.Start,
        StyleAlignment.TopStart,
        StyleAlignment.BottomStart,
        StyleAlignment.CenterStart,
        -> Alignment.Start

        StyleAlignment.End,
        StyleAlignment.TopEnd,
        StyleAlignment.BottomEnd,
        StyleAlignment.CenterEnd,
        -> Alignment.End

        StyleAlignment.Center,
        StyleAlignment.Top,
        StyleAlignment.Bottom,
        null,
        -> Alignment.CenterHorizontally
    }

internal fun StyleAlignment?.toVerticalAlignment(): Alignment.Vertical =
    when (this) {
        StyleAlignment.Top,
        StyleAlignment.TopStart,
        StyleAlignment.TopEnd,
        -> Alignment.Top

        StyleAlignment.Bottom,
        StyleAlignment.BottomStart,
        StyleAlignment.BottomEnd,
        -> Alignment.Bottom

        StyleAlignment.Center,
        StyleAlignment.Start,
        StyleAlignment.End,
        StyleAlignment.CenterStart,
        StyleAlignment.CenterEnd,
        null,
        -> Alignment.CenterVertically
    }
