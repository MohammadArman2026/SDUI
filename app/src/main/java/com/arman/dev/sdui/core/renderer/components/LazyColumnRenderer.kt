package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.LazyColumnComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

class LazyColumnRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<LazyColumnComponent> {

    @Composable
    override fun Render(component: LazyColumnComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        val spacing = component.spacing
        val arrangement = if (spacing != null) {
            Arrangement.spacedBy(spacing.dp)
        } else {
            Arrangement.Top
        }

        LazyColumn(
            modifier = modifier,
            verticalArrangement = arrangement,
            horizontalAlignment = component.style.alignment.toHorizontalAlignment(),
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
