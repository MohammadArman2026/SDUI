package com.arman.dev.sdui.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.Screen
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine

@Composable
fun SduiHomeScreen(
    screen: Screen,
    engine: RendererEngine,
    renderContext: RenderContext,
    timings: HomePerfTimings,
) {
    val view = LocalView.current
    val firstFrameLogged = remember { booleanArrayOf(false) }

    LaunchedEffect(screen.screenId) {
        view.post {
            if (!firstFrameLogged[0]) {
                firstFrameLogged[0] = true
                renderContext.logger.info(
                    tag = "PERF",
                    message = "SDUI first frame screen=${screen.screenId} " +
                        "jsonLoadMs=${timings.jsonLoadMs} parseMapMs=${timings.parseMapMs}",
                )
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "v${screen.version} · ${screen.screenId} · parse ${timings.parseMapMs}ms",
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
        )
        for (component in screen.components) {
            engine.Render(
                component = component,
                context = renderContext,
            )
        }
    }
}
