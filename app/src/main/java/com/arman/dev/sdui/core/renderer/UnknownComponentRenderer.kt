package com.arman.dev.sdui.core.renderer

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.arman.dev.sdui.core.model.Component
import com.arman.dev.sdui.core.model.UnknownComponent
import com.arman.dev.sdui.core.style.StyleMapper

/**
 * Fallback for server types with no registered renderer (e.g. `FutureWidget`).
 * Never crashes the page.
 */
class UnknownComponentRenderer(
    private val showMetadata: Boolean = false,
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<Component> {

    @Composable
    override fun Render(component: Component, context: RenderContext) {
        val typeName = runCatching {
            when (component) {
                is UnknownComponent -> component.typeName
                else -> component::class.simpleName ?: "Unknown"
            }
        }.getOrDefault("Unknown")

        LaunchedEffect(component.id, typeName) {
            runCatching {
                context.logger.warn(
                    tag = TAG,
                    message = "Unsupported component type='$typeName' id=${component.id}" +
                        if (showMetadata && !component.metadata.isNullOrEmpty()) {
                            " metadata=${component.metadata}"
                        } else {
                            ""
                        },
                )
            }
        }

        runCatching {
            UnsupportedComponentCard(
                typeName = typeName,
                componentId = component.id,
                metadata = component.metadata,
                showMetadata = showMetadata,
                modifier = styleMapper.toModifier(style = component.style),
            )
        }.onFailure { error ->
            runCatching {
                context.logger.error(
                    tag = TAG,
                    message = "Failed to render unsupported fallback for id=${component.id}",
                    throwable = error,
                )
            }
        }
    }

    @Composable
    private fun UnsupportedComponentCard(
        typeName: String,
        componentId: String,
        metadata: Map<String, String>?,
        showMetadata: Boolean,
        modifier: Modifier = Modifier,
    ) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .border(
                    width = 1.dp,
                    color = Color(0xFFFFB4A9),
                    shape = RoundedCornerShape(16.dp),
                ),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF1EE),
                contentColor = Color(0xFF8C1D18),
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = Color(0xFFC62828),
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Unsupported Component",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = typeName,
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF4B2EFF),
                    )
                    Text(
                        text = "This type is not registered on this app version. The rest of the page still works.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5F6368),
                    )
                    Text(
                        text = "id=$componentId",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF9AA0A6),
                    )
                    if (showMetadata && !metadata.isNullOrEmpty()) {
                        Text(
                            text = "metadata",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                        metadata.forEach { (key, value) ->
                            Text(
                                text = "$key: $value",
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = FontFamily.Monospace,
                            )
                        }
                    }
                }
            }
        }
    }

    private companion object {
        const val TAG = "UnknownComponentRenderer"
    }
}
