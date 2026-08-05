package com.arman.dev.sdui.core.renderer.components

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.ImeAction
import com.arman.dev.sdui.core.model.SearchBarComponent
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.style.StyleMapper

class SearchBarRenderer(
    private val styleMapper: StyleMapper = StyleMapper.Default,
) : ComponentRenderer<SearchBarComponent> {

    @Composable
    override fun Render(component: SearchBarComponent, context: RenderContext) {
        val modifier = styleMapper.toModifier(style = component.style)
        var query by remember(component.id) { mutableStateOf(component.query) }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = modifier,
            enabled = component.enabled,
            placeholder = { Text(text = component.placeholder) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = component.placeholder,
                )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = {
                    component.action?.let(context.actionDispatcher::dispatch)
                },
            ),
        )
    }
}
