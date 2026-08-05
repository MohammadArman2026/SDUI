package com.arman.dev.sdui.core.action

/**
 * Platform-independent image loading port.
 * Android / Coil / Glide adapters implement this outside the engine.
 */
fun interface ImageLoader {
    fun load(url: String)
}
