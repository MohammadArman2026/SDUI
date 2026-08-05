package com.arman.dev.sdui.core.model

import com.arman.dev.sdui.core.action.Action

data class ButtonComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val text: String,
    val enabled: Boolean = true,
) : Component

data class ChipComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val text: String,
    val selected: Boolean = false,
    val enabled: Boolean = true,
) : Component

data class SearchBarComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val query: String = "",
    val placeholder: String = "Search",
    val enabled: Boolean = true,
) : Component

data class DividerComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val thickness: Float? = null,
    val color: String? = null,
) : Component

data class SpacerComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val size: Float? = null,
) : Component

data class IconComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val name: String,
    val tint: String? = null,
    val contentDescription: String? = null,
) : Component

data class BadgeComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val text: String,
) : Component

data class TabItem(
    val id: String,
    val title: String,
    val content: List<Component> = emptyList(),
)

data class TabsComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val tabs: List<TabItem> = emptyList(),
    val selectedIndex: Int = 0,
) : Component

data class CarouselComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val children: List<Component> = emptyList(),
) : Component
