package com.arman.dev.sdui.core.model

import com.arman.dev.sdui.core.action.Action

/**
 * Domain stand-in for a server type the mapper could not resolve.
 * Registered / resolved through [com.arman.dev.sdui.core.renderer.UnknownComponentRenderer].
 */
data class UnknownComponent(
    override val id: String,
    override val style: Style = Style.Empty,
    override val action: Action? = null,
    override val metadata: Map<String, String>? = null,
    val typeName: String,
) : Component
