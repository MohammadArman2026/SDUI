package com.arman.dev.sdui.core.model

import com.arman.dev.sdui.core.action.Action

/**
 * Root domain type for every SDUI node.
 *
 * Runtime Kotlin type replaces a string "type" field.
 * Concrete subtypes are registered with [com.arman.dev.sdui.core.registry.ComponentRegistry].
 */
sealed interface Component {
    val id: String
    val style: Style
    val action: Action?
    val metadata: Map<String, String>?
}
