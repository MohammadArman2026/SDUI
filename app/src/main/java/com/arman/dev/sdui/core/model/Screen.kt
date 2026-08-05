package com.arman.dev.sdui.core.model

/**
 * Top-level screen payload after mapping from DTO/JSON.
 */
data class Screen(
    val version: Int,
    val screenId: String,
    val components: List<Component>,
)
