package com.arman.dev.sdui.core.action

/**
 * Platform-independent navigation port.
 *
 * App-layer adapters (e.g. NavController) implement this.
 * The SDUI engine and renderers must never depend on Android navigation types.
 */
interface Navigator {

    fun navigate(
        route: String,
        params: Map<String, String> = emptyMap(),
        clearBackStack: Boolean = false,
    )

    fun openBottomSheet(
        sheetId: String,
        params: Map<String, String> = emptyMap(),
    )

    fun popBackStack()
}
