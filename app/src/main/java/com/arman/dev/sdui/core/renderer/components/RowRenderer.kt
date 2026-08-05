package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.RowComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

class RowRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<RowComponent> {

    @Composable
    override fun Render(component: RowComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        val spacing = component.spacing
        val arrangement = if (spacing != null) {
            Arrangement.spacedBy(spacing.dp)
        } else {
            Arrangement.Start
        }

        Row(
            modifier = modifier,
            horizontalArrangement = arrangement,
            verticalAlignment = component.style.alignment.toVerticalAlignment(),
        ) {
            for (child in component.children) {
                Box(modifier = rowChildSlot(child.style)) {
                    engine.Render(component = child, context = context)
                }
            }
        }
    }
}
