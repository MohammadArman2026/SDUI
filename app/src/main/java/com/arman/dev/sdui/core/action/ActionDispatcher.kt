package com.arman.dev.sdui.core.action

/**
 * Entry point for component intents.
 *
 * Flow: Component → [ActionDispatcher] → [Navigator] / [Analytics] / [ApiClient]
 */
interface ActionDispatcher {
    fun dispatch(action: Action)

    fun dispatch(actions: List<Action>) {
        actions.forEach(::dispatch)
    }
}
