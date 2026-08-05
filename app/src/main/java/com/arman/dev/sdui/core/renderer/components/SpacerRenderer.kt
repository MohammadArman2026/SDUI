package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.SpacerComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.style.StyleMapper

class SpacerRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<SpacerComponent> {

    @Composable
    override fun Render(component: SpacerComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .then(
                when (val size = component.size) {
                    null -> Modifier
                    else -> Modifier.size(size.dp)
                },
            )

        Spacer(modifier = modifier)
    }
}
