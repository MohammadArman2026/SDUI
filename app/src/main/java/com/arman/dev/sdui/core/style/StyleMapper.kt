package com.arman.dev.sdui.core.style

import androidx.compose.ui.Modifier
import com.arman.dev.sdui.core.model.Style

/**
 * Converts domain [Style] into a Compose [Modifier].
 *
 * Renderers should call [toModifier] / [Modifier.applyStyle] instead of
 * applying padding, margin, background, size, etc. manually.
 *
 * Extend by registering additional [StyleModifierApplier]s — do not duplicate
 * modifier logic inside component renderers.
 */
class StyleMapper(
    private val appliers: List<StyleModifierApplier> = DefaultStyleAppliers.all,
) {

    fun toModifier(
        style: Style,
        base: Modifier = Modifier,
    ): Modifier = appliers.fold(base) { modifier, applier ->
        applier.apply(style, modifier)
    }

    /**
     * Returns a mapper that runs [extra] appliers after the current chain.
     */
    fun with(vararg extra: StyleModifierApplier): StyleMapper =
        StyleMapper(appliers + extra)

    /**
     * Returns a mapper that inserts [applier] before existing steps.
     */
    fun withFirst(applier: StyleModifierApplier): StyleMapper =
        StyleMapper(listOf(applier) + appliers)

    companion object {
        val Default: StyleMapper = StyleMapper()
    }
}

/**
 * Applies [style] through [StyleMapper.Default].
 */
fun Modifier.applyStyle(style: Style): Modifier =
    StyleMapper.Default.toModifier(style = style, base = this)

/**
 * Applies [style] through a custom [mapper].
 */
fun Modifier.applyStyle(style: Style, mapper: StyleMapper): Modifier =
    mapper.toModifier(style = style, base = this)
