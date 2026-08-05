package com.arman.dev.sdui.core.action

/**
 * Routes sealed [Action]s to platform ports.
 *
 * Renderers call [dispatch] only — they never touch [Navigator], [Analytics],
 * or [ApiClient] directly for action handling.
 */
class DefaultActionDispatcher(
    private val navigator: Navigator,
    private val analytics: Analytics,
    private val apiClient: ApiClient,
    private val logger: Logger? = null,
) : ActionDispatcher {

    override fun dispatch(action: Action) {
        logger?.debug(TAG, "Dispatching ${action::class.simpleName} id=${action.id}")

        when (action) {
            is NavigateAction -> {
                navigator.navigate(
                    route = action.route,
                    params = action.params,
                    clearBackStack = action.clearBackStack,
                )
            }

            is OpenBottomSheetAction -> {
                navigator.openBottomSheet(
                    sheetId = action.sheetId,
                    params = action.params,
                )
            }

            is AnalyticsAction -> {
                analytics.track(
                    event = action.event,
                    params = action.params,
                )
            }

            is ApiAction -> {
                apiClient.execute(
                    ApiRequest(
                        endpoint = action.endpoint,
                        method = action.method,
                        headers = action.headers,
                        body = action.body,
                    ),
                )
            }
        }
    }

    private companion object {
        const val TAG = "ActionDispatcher"
    }
}
