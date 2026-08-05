package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.CarouselComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper

class CarouselRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<CarouselComponent> {

    @Composable
    override fun Render(component: CarouselComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)
        val pageCount = component.children.size
        if (pageCount == 0) return

        val pagerState = rememberPagerState(pageCount = { pageCount })

        HorizontalPager(
            state = pagerState,
            modifier = modifier.fillMaxWidth(),
        ) { page ->
            engine.Render(
                component = component.children[page],
                context = context,
            )
        }
    }
}
