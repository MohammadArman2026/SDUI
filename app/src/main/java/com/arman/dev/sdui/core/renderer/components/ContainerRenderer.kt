package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.ContainerComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

/**
 * Renders a [ContainerComponent] and delegates children to [RendererEngine].
 *
 * Does not look up the registry or reference sibling renderers.
 */
class ContainerRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<ContainerComponent> {

    @Composable
    override fun Render(component: ContainerComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        Box(modifier = modifier) {
            for (child in component.children) {
                engine.Render(component = child, context = context)
            }
        }
    }
}
