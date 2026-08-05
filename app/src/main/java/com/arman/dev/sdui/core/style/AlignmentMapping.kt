package com.arman.dev.sdui.core.style

import androidx.compose.ui.Alignment
import com.arman.dev.sdui.core.model.Alignment as StyleAlignment

fun StyleAlignment.toComposeAlignment(): Alignment =
    when (this) {
        StyleAlignment.Start,
        StyleAlignment.CenterStart,
        -> Alignment.CenterStart

        StyleAlignment.End,
        StyleAlignment.CenterEnd,
        -> Alignment.CenterEnd

        StyleAlignment.Top,
        StyleAlignment.TopStart,
        -> Alignment.TopStart

        StyleAlignment.TopEnd -> Alignment.TopEnd

        StyleAlignment.Bottom,
        StyleAlignment.BottomStart,
        -> Alignment.BottomStart

        StyleAlignment.BottomEnd -> Alignment.BottomEnd

        StyleAlignment.Center -> Alignment.Center
    }
