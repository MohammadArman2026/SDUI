package com.arman.dev.sdui.core.renderer.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.arman.dev.sdui.core.model.TextComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper
import com.arman.dev.sdui.core.style.toColor

class TextRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<TextComponent> {

    @Composable
    override fun Render(component: TextComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        Text(
            text = component.text,
            modifier = modifier,
            color = component.color?.toColor()
                ?: MaterialTheme.colorScheme.onSurface,
            fontSize = component.fontSize?.sp
                ?: MaterialTheme.typography.bodyLarge.fontSize,
            maxLines = component.maxLines ?: Int.MAX_VALUE,
            overflow = if (component.maxLines != null) {
                TextOverflow.Ellipsis
            } else {
                TextOverflow.Clip
            },
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
