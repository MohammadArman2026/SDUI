package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.GridComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

class GridRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<GridComponent> {

    @Composable
    override fun Render(component: GridComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        val spacing = component.spacing?.dp
        val columns = component.columns.coerceAtLeast(1)

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = modifier,
            verticalArrangement = if (spacing != null) {
                Arrangement.spacedBy(spacing)
            } else {
                Arrangement.Top
            },
            horizontalArrangement = if (spacing != null) {
                Arrangement.spacedBy(spacing)
            } else {
                Arrangement.Start
            },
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
