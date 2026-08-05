package com.arman.dev.sdui.core

import com.arman.dev.sdui.core.action.Action
import com.arman.dev.sdui.core.action.AnalyticsAction
import com.arman.dev.sdui.core.action.ApiAction
import com.arman.dev.sdui.core.action.NavigateAction
import com.arman.dev.sdui.core.action.OpenBottomSheetAction
import com.arman.dev.sdui.core.dto.ActionDto
import com.arman.dev.sdui.core.dto.ComponentDto
import com.arman.dev.sdui.core.dto.ScreenDto
import com.arman.dev.sdui.core.dto.StyleDto
import com.arman.dev.sdui.core.dto.asComponentDto
import com.arman.dev.sdui.core.dto.asString
import com.arman.dev.sdui.core.dto.booleanProp
import com.arman.dev.sdui.core.dto.floatProp
import com.arman.dev.sdui.core.dto.intProp
import com.arman.dev.sdui.core.dto.stringProp
import com.arman.dev.sdui.core.model.Alignment
import com.arman.dev.sdui.core.model.BadgeComponent
import com.arman.dev.sdui.core.model.Border
import com.arman.dev.sdui.core.model.BoxComponent
import com.arman.dev.sdui.core.model.ButtonComponent
import com.arman.dev.sdui.core.model.CarouselComponent
import com.arman.dev.sdui.core.model.ChipComponent
import com.arman.dev.sdui.core.model.ColumnComponent
import com.arman.dev.sdui.core.model.Component
import com.arman.dev.sdui.core.model.ContainerComponent
import com.arman.dev.sdui.core.model.CornerRadius
import com.arman.dev.sdui.core.model.Dimension
import com.arman.dev.sdui.core.model.DividerComponent
import com.arman.dev.sdui.core.model.GridComponent
import com.arman.dev.sdui.core.model.IconComponent
import com.arman.dev.sdui.core.model.ImageComponent
import com.arman.dev.sdui.core.model.LazyColumnComponent
import com.arman.dev.sdui.core.model.LazyRowComponent
import com.arman.dev.sdui.core.model.RowComponent
import com.arman.dev.sdui.core.model.Screen
import com.arman.dev.sdui.core.model.SearchBarComponent
import com.arman.dev.sdui.core.model.SpacerComponent
import com.arman.dev.sdui.core.model.Spacing
import com.arman.dev.sdui.core.model.Style
import com.arman.dev.sdui.core.model.TabItem
import com.arman.dev.sdui.core.model.TabsComponent
import com.arman.dev.sdui.core.model.TextComponent
import com.arman.dev.sdui.core.model.UnknownComponent
import com.arman.dev.sdui.core.model.Visibility
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

/**
 * DTO → domain mapper. Renderers never see DTOs.
 */
class ComponentMapper {

    fun mapScreen(dto: ScreenDto): Screen =
        Screen(
            version = dto.version,
            screenId = dto.screenId,
            components = dto.components.map(::mapComponent),
        )

    fun mapComponent(dto: ComponentDto): Component {
        val style = mapStyle(dto.style)
        val action = mapAction(dto.action)
        val children = dto.children.map(::mapComponent)
        val props = dto.props
        val meta = dto.metadata

        return when (dto.type) {
            "Text" -> TextComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                text = props.stringProp("text"),
                color = props["color"]?.asString(),
                fontSize = props.floatProp("fontSize"),
                maxLines = props["maxLines"]?.asString()?.toIntOrNull(),
            )

            "Image" -> ImageComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                url = props.stringProp("url"),
                contentDescription = props["contentDescription"]?.asString(),
            )

            "Container" -> ContainerComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
            )

            "Column" -> ColumnComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
                spacing = props.floatProp("spacing"),
            )

            "Row" -> RowComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
                spacing = props.floatProp("spacing"),
            )

            "Box" -> BoxComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
            )

            "LazyColumn" -> LazyColumnComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
                spacing = props.floatProp("spacing"),
            )

            "LazyRow" -> LazyRowComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
                spacing = props.floatProp("spacing"),
            )

            "Grid" -> GridComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
                columns = props.intProp("columns", 2),
                spacing = props.floatProp("spacing"),
            )

            "Button" -> ButtonComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                text = props.stringProp("text"),
                enabled = props.booleanProp("enabled", true),
            )

            "Chip" -> ChipComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                text = props.stringProp("text"),
                selected = props.booleanProp("selected"),
                enabled = props.booleanProp("enabled", true),
            )

            "SearchBar" -> SearchBarComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                query = props.stringProp("query"),
                placeholder = props.stringProp("placeholder", "Search"),
                enabled = props.booleanProp("enabled", true),
            )

            "Divider" -> DividerComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                thickness = props.floatProp("thickness"),
                color = props["color"]?.asString(),
            )

            "Spacer" -> SpacerComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                size = props.floatProp("size"),
            )

            "Icon" -> IconComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                name = props.stringProp("name", "info"),
                tint = props["tint"]?.asString(),
                contentDescription = props["contentDescription"]?.asString(),
            )

            "Badge" -> BadgeComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                text = props.stringProp("text"),
            )

            "Tabs" -> TabsComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                tabs = mapTabs(props["tabs"]),
                selectedIndex = props.intProp("selectedIndex"),
            )

            "Carousel" -> CarouselComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                children = children,
            )

            else -> UnknownComponent(
                id = dto.id,
                style = style,
                action = action,
                metadata = meta,
                typeName = dto.type,
            )
        }
    }

    private fun mapTabs(element: JsonElement?): List<TabItem> {
        val array = element as? JsonArray ?: return emptyList()
        return array.mapNotNull { item ->
            val obj = item as? JsonObject ?: return@mapNotNull null
            val content = obj["content"]?.jsonArray
                ?.mapNotNull { child ->
                    child.jsonObject.asComponentDto().let(::mapComponent)
                }
                .orEmpty()
            TabItem(
                id = obj.stringProp("id"),
                title = obj.stringProp("title"),
                content = content,
            )
        }
    }

    private fun mapAction(dto: ActionDto?): Action? {
        if (dto == null) return null
        return when (dto.type) {
            "navigate" -> NavigateAction(
                id = dto.id,
                route = dto.route.orEmpty(),
                params = dto.params,
                clearBackStack = dto.clearBackStack,
            )

            "openBottomSheet" -> OpenBottomSheetAction(
                id = dto.id,
                sheetId = dto.sheetId.orEmpty(),
                params = dto.params,
            )

            "analytics" -> AnalyticsAction(
                id = dto.id,
                event = dto.event.orEmpty(),
                params = dto.params,
            )

            "api" -> ApiAction(
                id = dto.id,
                endpoint = dto.endpoint.orEmpty(),
                method = dto.method ?: "GET",
                headers = dto.headers,
                body = dto.body,
            )

            else -> null
        }
    }

    private fun mapStyle(dto: StyleDto?): Style {
        if (dto == null) return Style.Empty
        return Style(
            padding = mapSpacing(dto.padding),
            margin = mapSpacing(dto.margin),
            background = dto.background,
            border = dto.border?.let { Border(width = it.width, color = it.color) },
            cornerRadius = mapCornerRadius(dto.cornerRadius),
            elevation = dto.elevation,
            width = mapDimension(dto.width),
            height = mapDimension(dto.height),
            alignment = dto.alignment?.let { runCatching { Alignment.valueOf(it) }.getOrNull() },
            weight = dto.weight,
            visibility = dto.visibility?.let {
                runCatching { Visibility.valueOf(it) }.getOrDefault(Visibility.Visible)
            } ?: Visibility.Visible,
        )
    }

    private fun mapSpacing(dto: com.arman.dev.sdui.core.dto.SpacingDto?): Spacing? {
        if (dto == null) return null
        dto.all?.let { return Spacing.all(it) }
        return Spacing(
            start = dto.horizontal ?: dto.start,
            top = dto.vertical ?: dto.top,
            end = dto.horizontal ?: dto.end,
            bottom = dto.vertical ?: dto.bottom,
        )
    }

    private fun mapCornerRadius(dto: com.arman.dev.sdui.core.dto.CornerRadiusDto?): CornerRadius? {
        if (dto == null) return null
        dto.all?.let { return CornerRadius.all(it) }
        return CornerRadius(
            topStart = dto.topStart,
            topEnd = dto.topEnd,
            bottomEnd = dto.bottomEnd,
            bottomStart = dto.bottomStart,
        )
    }

    private fun mapDimension(dto: com.arman.dev.sdui.core.dto.DimensionDto?): Dimension? {
        if (dto == null) return null
        return when (dto.type.lowercase()) {
            "fill" -> Dimension.Fill
            "exact" -> Dimension.Exact(dto.value ?: 0f)
            else -> Dimension.Wrap
        }
    }
}
