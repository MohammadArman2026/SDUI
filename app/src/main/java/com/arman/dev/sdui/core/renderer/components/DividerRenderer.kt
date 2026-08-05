package com.arman.dev.sdui.core.renderer.components

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.DividerComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.style.StyleMapper
import com.arman.dev.sdui.core.style.toColor

class DividerRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<DividerComponent> {

    @Composable
    override fun Render(component: DividerComponent, context: RenderContext) {
        val modifier = styleMapper.toModifier(style = component.style)

        HorizontalDivider(
            modifier = modifier,
            thickness = component.thickness?.dp ?: DividerDefaultsThickness,
            color = component.color?.toColor()
                ?: MaterialTheme.colorScheme.outlineVariant,
        )
    }

    private companion object {
        val DividerDefaultsThickness = 1.dp
    }
}
