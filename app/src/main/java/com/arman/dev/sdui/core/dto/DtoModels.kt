package com.arman.dev.sdui.core.dto

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.floatOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

data class ScreenDto(
    val version: Int = 1,
    val screenId: String,
    val components: List<ComponentDto> = emptyList(),
)

data class ComponentDto(
    val id: String,
    val type: String,
    val props: JsonObject = JsonObject(emptyMap()),
    val style: StyleDto? = null,
    val action: ActionDto? = null,
    val children: List<ComponentDto> = emptyList(),
    val metadata: Map<String, String>? = null,
)

data class StyleDto(
    val padding: SpacingDto? = null,
    val margin: SpacingDto? = null,
    val background: String? = null,
    val border: BorderDto? = null,
    val cornerRadius: CornerRadiusDto? = null,
    val elevation: Float? = null,
    val width: DimensionDto? = null,
    val height: DimensionDto? = null,
    val alignment: String? = null,
    val weight: Float? = null,
    val visibility: String? = null,
)

data class SpacingDto(
    val start: Float = 0f,
    val top: Float = 0f,
    val end: Float = 0f,
    val bottom: Float = 0f,
    val all: Float? = null,
    val horizontal: Float? = null,
    val vertical: Float? = null,
)

data class BorderDto(
    val width: Float = 1f,
    val color: String = "#000000",
)

data class CornerRadiusDto(
    val all: Float? = null,
    val topStart: Float = 0f,
    val topEnd: Float = 0f,
    val bottomEnd: Float = 0f,
    val bottomStart: Float = 0f,
)

data class DimensionDto(
    val type: String = "wrap",
    val value: Float? = null,
)

data class ActionDto(
    val type: String,
    val id: String? = null,
    val route: String? = null,
    val sheetId: String? = null,
    val event: String? = null,
    val endpoint: String? = null,
    val method: String? = null,
    val params: Map<String, String> = emptyMap(),
    val headers: Map<String, String> = emptyMap(),
    val body: Map<String, String> = emptyMap(),
    val clearBackStack: Boolean = false,
)

fun JsonObject.stringProp(key: String, default: String = ""): String =
    this[key]?.asString() ?: default

fun JsonObject.intProp(key: String, default: Int = 0): Int =
    this[key]?.asInt() ?: default

fun JsonObject.floatProp(key: String, default: Float? = null): Float? =
    this[key]?.asFloat() ?: default

fun JsonObject.booleanProp(key: String, default: Boolean = false): Boolean =
    this[key]?.asBoolean() ?: default

fun JsonElement.asString(): String? = when (this) {
    is JsonPrimitive -> contentOrNull
    else -> null
}

fun JsonElement.asInt(): Int? =
    (this as? JsonPrimitive)?.intOrNull ?: asString()?.toIntOrNull()

fun JsonElement.asFloat(): Float? =
    (this as? JsonPrimitive)?.floatOrNull ?: asString()?.toFloatOrNull()

fun JsonElement.asBoolean(): Boolean? =
    (this as? JsonPrimitive)?.contentOrNull?.toBooleanStrictOrNull()

fun JsonObject.stringMap(key: String): Map<String, String> {
    val obj = this[key]?.jsonObject ?: return emptyMap()
    return obj.mapNotNull { (k, v) ->
        v.asString()?.let { k to it }
    }.toMap()
}

fun JsonObject.asComponentDto(): ComponentDto =
    ComponentDto(
        id = stringProp("id"),
        type = stringProp("type"),
        props = this["props"]?.jsonObject ?: JsonObject(emptyMap()),
        style = this["style"]?.jsonObject?.asStyleDto(),
        action = this["action"]?.jsonObject?.asActionDto(),
        children = this["children"]?.jsonArray
            ?.mapNotNull { it.jsonObjectOrNull()?.asComponentDto() }
            .orEmpty(),
        metadata = this["metadata"]?.jsonObject?.let { meta ->
            meta.mapNotNull { (k, v) -> v.asString()?.let { k to it } }.toMap()
        },
    )

fun JsonObject.asStyleDto(): StyleDto =
    StyleDto(
        padding = this["padding"]?.jsonObject?.asSpacingDto(),
        margin = this["margin"]?.jsonObject?.asSpacingDto(),
        background = this["background"]?.asString(),
        border = this["border"]?.jsonObject?.let {
            BorderDto(
                width = it.floatProp("width") ?: 1f,
                color = it.stringProp("color", "#000000"),
            )
        },
        cornerRadius = this["cornerRadius"]?.jsonObject?.asCornerRadiusDto(),
        elevation = floatProp("elevation"),
        width = this["width"]?.jsonObject?.asDimensionDto(),
        height = this["height"]?.jsonObject?.asDimensionDto(),
        alignment = this["alignment"]?.asString(),
        weight = floatProp("weight"),
        visibility = this["visibility"]?.asString(),
    )

fun JsonObject.asSpacingDto(): SpacingDto =
    SpacingDto(
        start = floatProp("start") ?: 0f,
        top = floatProp("top") ?: 0f,
        end = floatProp("end") ?: 0f,
        bottom = floatProp("bottom") ?: 0f,
        all = floatProp("all"),
        horizontal = floatProp("horizontal"),
        vertical = floatProp("vertical"),
    )

fun JsonObject.asCornerRadiusDto(): CornerRadiusDto =
    CornerRadiusDto(
        all = floatProp("all"),
        topStart = floatProp("topStart") ?: 0f,
        topEnd = floatProp("topEnd") ?: 0f,
        bottomEnd = floatProp("bottomEnd") ?: 0f,
        bottomStart = floatProp("bottomStart") ?: 0f,
    )

fun JsonObject.asDimensionDto(): DimensionDto =
    DimensionDto(
        type = stringProp("type", "wrap"),
        value = floatProp("value"),
    )

fun JsonObject.asActionDto(): ActionDto =
    ActionDto(
        type = stringProp("type"),
        id = this["id"]?.asString(),
        route = this["route"]?.asString(),
        sheetId = this["sheetId"]?.asString(),
        event = this["event"]?.asString(),
        endpoint = this["endpoint"]?.asString(),
        method = this["method"]?.asString(),
        params = stringMap("params"),
        headers = stringMap("headers"),
        body = stringMap("body"),
        clearBackStack = booleanProp("clearBackStack"),
    )

fun JsonObject.asScreenDto(): ScreenDto =
    ScreenDto(
        version = intProp("version", 1),
        screenId = stringProp("screenId"),
        components = this["components"]?.jsonArray
            ?.mapNotNull { it.jsonObjectOrNull()?.asComponentDto() }
            .orEmpty(),
    )

private fun JsonElement.jsonObjectOrNull(): JsonObject? =
    runCatching { jsonObject }.getOrNull()
