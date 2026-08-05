package com.arman.dev.sdui.core.registry

import com.arman.dev.sdui.core.model.BadgeComponent
import com.arman.dev.sdui.core.model.BoxComponent
import com.arman.dev.sdui.core.model.ButtonComponent
import com.arman.dev.sdui.core.model.CarouselComponent
import com.arman.dev.sdui.core.model.ChipComponent
import com.arman.dev.sdui.core.model.ColumnComponent
import com.arman.dev.sdui.core.model.ContainerComponent
import com.arman.dev.sdui.core.model.DividerComponent
import com.arman.dev.sdui.core.model.GridComponent
import com.arman.dev.sdui.core.model.IconComponent
import com.arman.dev.sdui.core.model.ImageComponent
import com.arman.dev.sdui.core.model.LazyColumnComponent
import com.arman.dev.sdui.core.model.LazyRowComponent
import com.arman.dev.sdui.core.model.RowComponent
import com.arman.dev.sdui.core.model.SearchBarComponent
import com.arman.dev.sdui.core.model.SpacerComponent
import com.arman.dev.sdui.core.model.TabsComponent
import com.arman.dev.sdui.core.model.TextComponent
import com.arman.dev.sdui.core.renderer.components.BadgeRenderer
import com.arman.dev.sdui.core.renderer.components.BoxRenderer
import com.arman.dev.sdui.core.renderer.components.ButtonRenderer
import com.arman.dev.sdui.core.renderer.components.CarouselRenderer
import com.arman.dev.sdui.core.renderer.components.ChipRenderer
import com.arman.dev.sdui.core.renderer.components.ColumnRenderer
import com.arman.dev.sdui.core.renderer.components.ContainerRenderer
import com.arman.dev.sdui.core.renderer.components.DividerRenderer
import com.arman.dev.sdui.core.renderer.components.GridRenderer
import com.arman.dev.sdui.core.renderer.components.IconRenderer
import com.arman.dev.sdui.core.renderer.components.ImageRenderer
import com.arman.dev.sdui.core.renderer.components.LazyColumnRenderer
import com.arman.dev.sdui.core.renderer.components.LazyRowRenderer
import com.arman.dev.sdui.core.renderer.components.RowRenderer
import com.arman.dev.sdui.core.renderer.components.SearchBarRenderer
import com.arman.dev.sdui.core.renderer.components.SpacerRenderer
import com.arman.dev.sdui.core.renderer.components.TabsRenderer
import com.arman.dev.sdui.core.renderer.components.TextRenderer

/**
 * Registers every SDUI [com.arman.dev.sdui.core.renderer.ComponentRenderer]
 * into a provided [ComponentRegistry].
 *
 * Does not create the registry — callers inject [ComponentRegistry] and all
 * renderers (typically from a DI graph).
 */
class SDUIRegistryInitializer(
    private val textRenderer: TextRenderer,
    private val imageRenderer: ImageRenderer,
    private val containerRenderer: ContainerRenderer,
    private val columnRenderer: ColumnRenderer,
    private val rowRenderer: RowRenderer,
    private val boxRenderer: BoxRenderer,
    private val lazyColumnRenderer: LazyColumnRenderer,
    private val lazyRowRenderer: LazyRowRenderer,
    private val gridRenderer: GridRenderer,
    private val buttonRenderer: ButtonRenderer,
    private val chipRenderer: ChipRenderer,
    private val searchBarRenderer: SearchBarRenderer,
    private val dividerRenderer: DividerRenderer,
    private val spacerRenderer: SpacerRenderer,
    private val iconRenderer: IconRenderer,
    private val badgeRenderer: BadgeRenderer,
    private val tabsRenderer: TabsRenderer,
    private val carouselRenderer: CarouselRenderer,
) {

    fun initialize(registry: ComponentRegistry): ComponentRegistry {
        registry.register(TextComponent::class, textRenderer)
        registry.register(ImageComponent::class, imageRenderer)
        registry.register(ContainerComponent::class, containerRenderer)
        registry.register(ColumnComponent::class, columnRenderer)
        registry.register(RowComponent::class, rowRenderer)
        registry.register(BoxComponent::class, boxRenderer)
        registry.register(LazyColumnComponent::class, lazyColumnRenderer)
        registry.register(LazyRowComponent::class, lazyRowRenderer)
        registry.register(GridComponent::class, gridRenderer)
        registry.register(ButtonComponent::class, buttonRenderer)
        registry.register(ChipComponent::class, chipRenderer)
        registry.register(SearchBarComponent::class, searchBarRenderer)
        registry.register(DividerComponent::class, dividerRenderer)
        registry.register(SpacerComponent::class, spacerRenderer)
        registry.register(IconComponent::class, iconRenderer)
        registry.register(BadgeComponent::class, badgeRenderer)
        registry.register(TabsComponent::class, tabsRenderer)
        registry.register(CarouselComponent::class, carouselRenderer)
        return registry
    }
}
