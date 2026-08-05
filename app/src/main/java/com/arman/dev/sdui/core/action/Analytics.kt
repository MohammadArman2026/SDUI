package com.arman.dev.sdui.core.action

/**
 * Platform-independent analytics port.
 *
 * App-layer adapters (Firebase, Segment, etc.) implement this.
 */
interface Analytics {

    fun track(
        event: String,
        params: Map<String, String> = emptyMap(),
    )
}
