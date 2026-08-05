package com.arman.dev.sdui.core.parser

import com.arman.dev.sdui.core.dto.ScreenDto
import com.arman.dev.sdui.core.dto.asScreenDto
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject

/**
 * Parses screen JSON into DTOs. No domain mapping here.
 *
 * Uses kotlinx.serialization JSON tree parsing (no @Serializable codegen),
 * so IDE resolution stays reliable without the serializer plugin index.
 */
class JsonParser(
    private val json: Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
    },
) {

    fun parseScreen(raw: String): ScreenDto {
        val root = json.parseToJsonElement(raw).jsonObject
        return root.asScreenDto()
    }
}
