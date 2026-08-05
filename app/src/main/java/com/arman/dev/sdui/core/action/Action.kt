package com.arman.dev.sdui.core.action

/**
 * Platform-independent user / system intent emitted by components.
 *
 * Renderers dispatch these via [ActionDispatcher] — never call platform
 * navigation, analytics, or networking APIs directly.
 */
sealed interface Action {
    val id: String?
}

data class NavigateAction(
    override val id: String? = null,
    val route: String,
    val params: Map<String, String> = emptyMap(),
    val clearBackStack: Boolean = false,
) : Action

data class OpenBottomSheetAction(
    override val id: String? = null,
    val sheetId: String,
    val params: Map<String, String> = emptyMap(),
) : Action

data class AnalyticsAction(
    override val id: String? = null,
    val event: String,
    val params: Map<String, String> = emptyMap(),
) : Action

data class ApiAction(
    override val id: String? = null,
    val endpoint: String,
    val method: String = "GET",
    val headers: Map<String, String> = emptyMap(),
    val body: Map<String, String> = emptyMap(),
) : Action
