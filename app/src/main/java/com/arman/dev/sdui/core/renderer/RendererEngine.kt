package com.arman.dev.sdui.core.renderer

import androidx.compose.runtime.Composable
import com.arman.dev.sdui.core.model.Component

/**
 * Thin orchestration layer: receive a [Component], resolve its renderer, invoke it.
 *
 * Does not parse, map, navigate, or own business logic.
 */
class RendererEngine {

    @Composable
    fun Render(component: Component, context: RenderContext) {
        val renderer = context.registry.resolve(component)
        renderer.Render(component, context)
    }

    @Composable
    fun Render(components: List<Component>, context: RenderContext) {
        for (component in components) {
            Render(component = component, context = context)
        }
    }
}
