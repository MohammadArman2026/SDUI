package com.arman.dev.sdui.core.renderer

import androidx.compose.runtime.Composable
import com.arman.dev.sdui.core.model.Component

/**
 * Renders exactly one [Component] subtype.
 *
 * Register implementations in
 * [com.arman.dev.sdui.core.registry.ComponentRegistry] by [kotlin.reflect.KClass].
 * Each renderer stays independently testable (SRP / OCP).
 */
interface ComponentRenderer<T : Component> {

    @Composable
    fun Render(component: T, context: RenderContext)
}
