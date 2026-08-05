package com.arman.dev.sdui.core.style

import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.Style

/**
 * Pluggable step that maps a slice of [Style] onto a [Modifier].
 *
 * Add a new applier to extend the style engine without editing [StyleMapper].
 */
fun interface StyleModifierApplier {
    fun apply(style: Style, modifier: Modifier): Modifier
}
