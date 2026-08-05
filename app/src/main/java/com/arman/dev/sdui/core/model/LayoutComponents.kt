package com.arman.dev.sdui.core.model

import com.arman.dev.sdui.core.action.Action

data class ColumnComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
    val spacing: Float? = null,
) : Component

data class RowComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
    val spacing: Float? = null,
) : Component

data class BoxComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
) : Component

data class LazyColumnComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
    val spacing: Float? = null,
) : Component

data class LazyRowComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
    val spacing: Float? = null,
) : Component

data class GridComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
    val columns: Int = 2,
    val spacing: Float? = null,
) : Component
