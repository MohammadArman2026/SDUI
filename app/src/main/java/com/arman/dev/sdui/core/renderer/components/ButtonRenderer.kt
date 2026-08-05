package com.arman.dev.sdui.core.renderer.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.arman.dev.sdui.core.model.ButtonComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.style.StyleMapper

class ButtonRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<ButtonComponent> {

    @Composable
    override fun Render(component: ButtonComponent, context: RenderContext) {
        val modifier = styleMapper.toModifier(style = component.style)

        Button(
            onClick = {
                component.action?.let(context.actionDispatcher::dispatch)
            },
            modifier = modifier,
            enabled = component.enabled,
        ) {
            Text(text = component.text)
        }
    }
}
