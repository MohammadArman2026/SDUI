package com.arman.dev.sdui.core.renderer

import com.arman.dev.sdui.core.action.ActionDispatcher
import com.arman.dev.sdui.core.action.ImageLoader
import com.arman.dev.sdui.core.action.Logger
import com.arman.dev.sdui.core.registry.ComponentRegistry

/**
 * Runtime dependencies available to every [ComponentRenderer].
 *
 * Renderers dispatch intents only via [actionDispatcher].
 * Navigator / Analytics / ApiClient stay behind that dispatcher.
 */
data class RenderContext(
    val registry: ComponentRegistry,
    val actionDispatcher: ActionDispatcher,
    val imageLoader: ImageLoader,
    val logger: Logger,
)
