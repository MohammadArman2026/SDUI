package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.BoxComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper
import com.arman.dev.sdui.core.style.toComposeAlignment

class BoxRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<BoxComponent> {

    @Composable
    override fun Render(component: BoxComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        Box(
            modifier = modifier,
            contentAlignment = component.style.alignment?.toComposeAlignment()
                ?: Alignment.TopStart,
        ) {
            for (child in component.children) {
                Box(modifier = boxChildSlot(child.style)) {
                    engine.Render(component = child, context = context)
                }
            }
        }
    }
}
