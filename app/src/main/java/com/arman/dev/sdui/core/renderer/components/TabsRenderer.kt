package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.arman.dev.sdui.core.model.TabsComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.style.StyleMapper

class TabsRenderer(
    private val engine: RendererEngine,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<TabsComponent> {

    @Composable
    override fun Render(component: TabsComponent, context: RenderContext) {
        val modifier = styleMapper.toModifier(style = component.style)
        var selectedIndex by remember(component.id, component.selectedIndex) {
            mutableIntStateOf(component.selectedIndex.coerceIn(0, component.tabs.lastIndex.coerceAtLeast(0)))
        }

        Column(modifier = modifier) {
            if (component.tabs.isNotEmpty()) {
                ScrollableTabRow(selectedTabIndex = selectedIndex) {
                    component.tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = selectedIndex == index,
                            onClick = {
                                selectedIndex = index
                                component.action?.let(context.actionDispatcher::dispatch)
                            },
                            text = { Text(text = tab.title) },
                        )
                    }
                }

                val selectedTab = component.tabs.getOrNull(selectedIndex)
                val content = selectedTab?.content.orEmpty()
                for (child in content) {
                    engine.Render(component = child, context = context)
                }
            }
        }
    }
}
