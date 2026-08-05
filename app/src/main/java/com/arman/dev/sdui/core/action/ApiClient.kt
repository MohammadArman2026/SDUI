package com.arman.dev.sdui.core.action

/**
 * Platform-independent HTTP / API port.
 *
 * App-layer adapters (Retrofit, Ktor, etc.) implement this.
 */
interface ApiClient {

    fun execute(request: ApiRequest)
}

/**
 * Immutable API call description derived from [ApiAction].
 */
data class ApiRequest(
    val endpoint: String,
    val method: String = "GET",
    val headers: Map<String, String> = emptyMap(),
    val body: Map<String, String> = emptyMap(),
)
