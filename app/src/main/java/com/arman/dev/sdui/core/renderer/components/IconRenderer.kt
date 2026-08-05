package com.arman.dev.sdui.core.renderer.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.arman.dev.sdui.core.model.IconComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.dispatchOnClick
import com.arman.dev.sdui.core.style.StyleMapper
import com.arman.dev.sdui.core.style.toColor

class IconRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<IconComponent> {

    @Composable
    override fun Render(component: IconComponent, context: RenderContext) {
        val modifier = styleMapper
            .toModifier(style = component.style)
            .dispatchOnClick(component.action, context.actionDispatcher)

        Icon(
            imageVector = iconByName(component.name),
            contentDescription = component.contentDescription ?: component.name,
            modifier = modifier,
            tint = component.tint?.toColor()
                ?: MaterialTheme.colorScheme.onSurface,
        )
    }

    private fun iconByName(name: String): ImageVector =
        when (name.lowercase()) {
            "search" -> Icons.Default.Search
            "close" -> Icons.Default.Close
            "menu" -> Icons.Default.Menu
            "home" -> Icons.Default.Home
            "settings" -> Icons.Default.Settings
            "person", "profile" -> Icons.Default.Person
            "star" -> Icons.Default.Star
            "favorite", "heart" -> Icons.Default.Favorite
            "back", "arrow_back" -> Icons.AutoMirrored.Filled.ArrowBack
            else -> Icons.Default.Info
        }
}
