package com.arman.dev.sdui.core.model

/**
 * Shared visual / layout styling for any [Component].
 * Platform-independent; Compose maps these values at render time.
 */
data class Style(
    val padding: Spacing? = null,
    val margin: Spacing? = null,
    val background: String? = null,
    val border: Border? = null,
    val cornerRadius: CornerRadius? = null,
    val elevation: Float? = null,
    val width: Dimension? = null,
    val height: Dimension? = null,
    val alignment: Alignment? = null,
    val weight: Float? = null,
    val visibility: Visibility = Visibility.Visible,
) {
    companion object {
        val Empty: Style = Style()
    }
}

data class Spacing(
    val start: Float = 0f,
    val top: Float = 0f,
    val end: Float = 0f,
    val bottom: Float = 0f,
) {
    companion object {
        fun all(value: Float): Spacing = Spacing(value, value, value, value)

        fun symmetric(horizontal: Float = 0f, vertical: Float = 0f): Spacing =
            Spacing(horizontal, vertical, horizontal, vertical)
    }
}

data class Border(
    val width: Float,
    val color: String,
)

data class CornerRadius(
    val topStart: Float = 0f,
    val topEnd: Float = 0f,
    val bottomEnd: Float = 0f,
    val bottomStart: Float = 0f,
) {
    companion object {
        fun all(value: Float): CornerRadius =
            CornerRadius(value, value, value, value)
    }
}

sealed interface Dimension {
    data object Fill : Dimension
    data object Wrap : Dimension
    data class Exact(val value: Float) : Dimension
}

enum class Alignment {
    Start,
    Center,
    End,
    Top,
    Bottom,
    TopStart,
    TopEnd,
    BottomStart,
    BottomEnd,
    CenterStart,
    CenterEnd,
}

enum class Visibility {
    Visible,
    Invisible,
    Gone,
}
