package com.arman.dev.sdui.core.renderer.components

import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.arman.dev.sdui.core.model.ChipComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.style.StyleMapper

class ChipRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<ChipComponent> {

    @Composable
    override fun Render(component: ChipComponent, context: RenderContext) {
        val modifier = styleMapper.toModifier(style = component.style)

        FilterChip(
            selected = component.selected,
            onClick = {
                component.action?.let(context.actionDispatcher::dispatch)
            },
            label = { Text(text = component.text) },
            modifier = modifier,
            enabled = component.enabled,
        )
    }
}
