package com.arman.dev.sdui.core.renderer

import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.action.Action
import com.arman.dev.sdui.core.action.ActionDispatcher

/**
 * Attaches click handling that routes through [ActionDispatcher].
 * Renderers must not invoke Navigator or other ports directly.
 */
fun Modifier.dispatchOnClick(
    action: Action?,
    dispatcher: ActionDispatcher,
): Modifier {
    if (action == null) return this
    return clickable { dispatcher.dispatch(action) }
}
