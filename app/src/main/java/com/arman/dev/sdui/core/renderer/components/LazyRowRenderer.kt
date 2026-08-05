package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.LazyRowComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

class LazyRowRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<LazyRowComponent> {

    @Composable
    override fun Render(component: LazyRowComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        val spacing = component.spacing
        val arrangement = if (spacing != null) {
            Arrangement.spacedBy(spacing.dp)
        } else {
            Arrangement.Start
        }

        LazyRow(
            modifier = modifier,
            horizontalArrangement = arrangement,
            verticalAlignment = component.style.alignment.toVerticalAlignment(),
        ) {
            items(
                items = component.children,
                key = { child -> child.id },
            ) { child ->
                engine.Render(component = child, context = context)
            }
        }
    }
}
