package com.arman.dev.sdui.core.model

import com.arman.dev.sdui.core.action.Action

data class TextComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val text: String,
    val color: String? = null,
    val fontSize: Float? = null,
    val maxLines: Int? = null,
) : Component

data class ImageComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val url: String,
    val contentDescription: String? = null,
) : Component

data class ContainerComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
) : Component
