package com.arman.dev.sdui.core.registry

import com.arman.dev.sdui.core.model.Component
import com.arman.dev.sdui.core.renderer.ComponentRenderer
import kotlin.reflect.KClass

/**
 * O(1) lookup of [ComponentRenderer]s keyed by domain [Component] runtime type.
 *
 * Does not invoke Compose; only stores and resolves renderer instances.
 */
class ComponentRegistry(
    private var unknownRenderer: ComponentRenderer<Component>,
) {

    private val renderers =
        mutableMapOf<KClass<out Component>, ComponentRenderer<*>>()

    fun unknownRenderer(): ComponentRenderer<Component> = unknownRenderer

    fun <T : Component> register(
        type: KClass<T>,
        renderer: ComponentRenderer<T>,
    ): ComponentRegistry = apply {
        renderers[type] = renderer
    }

    inline fun <reified T : Component> register(
        renderer: ComponentRenderer<T>,
    ): ComponentRegistry = register(T::class, renderer)

    fun <T : Component> unregister(type: KClass<T>): ComponentRegistry = apply {
        renderers.remove(type)
    }

    inline fun <reified T : Component> unregister(): ComponentRegistry =
        unregister(T::class)

    fun setUnknownRenderer(renderer: ComponentRenderer<Component>): ComponentRegistry =
        apply {
            unknownRenderer = renderer
        }

    @Suppress("UNCHECKED_CAST")
    fun <T : Component> findRenderer(type: KClass<T>): ComponentRenderer<T>? =
        renderers[type] as ComponentRenderer<T>?

    /**
     * Resolves a renderer for [component], falling back to [unknownRenderer].
     */
    @Suppress("UNCHECKED_CAST")
    fun resolve(component: Component): ComponentRenderer<Component> {
        val renderer = renderers[component::class] as ComponentRenderer<Component>?
        return renderer ?: unknownRenderer
    }

    fun contains(type: KClass<out Component>): Boolean = renderers.containsKey(type)

    fun clear(): ComponentRegistry = apply {
        renderers.clear()
    }
}
