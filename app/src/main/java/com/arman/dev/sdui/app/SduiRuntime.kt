package com.arman.dev.sdui.app

import android.content.Context
import com.arman.dev.sdui.app.adapters.AndroidAnalytics
import com.arman.dev.sdui.app.adapters.AndroidApiClient
import com.arman.dev.sdui.app.adapters.AndroidLogger
import com.arman.dev.sdui.app.adapters.AndroidNavigator
import com.arman.dev.sdui.app.adapters.NoOpImageLoader
import com.arman.dev.sdui.core.action.DefaultActionDispatcher
import com.arman.dev.sdui.core.ComponentMapper
import com.arman.dev.sdui.core.model.Screen
import com.arman.dev.sdui.core.parser.JsonParser
import com.arman.dev.sdui.core.registry.ComponentRegistry
import com.arman.dev.sdui.core.registry.SDUIRegistryInitializer
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import com.arman.dev.sdui.core.renderer.UnknownComponentRenderer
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
import com.arman.dev.sdui.core.style.StyleMapper

class SduiRuntime(
    context: Context,
    showUnknownMetadata: Boolean = false,
) {

    private val jsonParser = JsonParser()
    private val componentMapper = ComponentMapper()

    val engine = RendererEngine()
    private val styleMapper = StyleMapper.Default

    private val appContext = context.applicationContext
    private val logger = AndroidLogger()
    private val navigator = AndroidNavigator(appContext)
    private val analytics = AndroidAnalytics()
    private val apiClient = AndroidApiClient()
    private val imageLoader = NoOpImageLoader()

    val actionDispatcher = DefaultActionDispatcher(
        navigator = navigator,
        analytics = analytics,
        apiClient = apiClient,
        logger = logger,
    )

    val registry: ComponentRegistry = buildRegistry(showUnknownMetadata)

    val renderContext = RenderContext(
        registry = registry,
        actionDispatcher = actionDispatcher,
        imageLoader = imageLoader,
        logger = logger,
    )

    fun loadScreenJson(raw: String): Screen {
        val dto = jsonParser.parseScreen(raw)
        return componentMapper.mapScreen(dto)
    }

    private fun buildRegistry(showUnknownMetadata: Boolean): ComponentRegistry {
        val unknownRenderer = UnknownComponentRenderer(
            showMetadata = showUnknownMetadata,
            styleMapper = styleMapper,
        )
        val registry = ComponentRegistry(unknownRenderer = unknownRenderer)
        SDUIRegistryInitializer(
            textRenderer = TextRenderer(styleMapper),
            imageRenderer = ImageRenderer(styleMapper),
            containerRenderer = ContainerRenderer(engine, styleMapper),
            columnRenderer = ColumnRenderer(engine, styleMapper),
            rowRenderer = RowRenderer(engine, styleMapper),
            boxRenderer = BoxRenderer(engine, styleMapper),
            lazyColumnRenderer = LazyColumnRenderer(engine, styleMapper),
            lazyRowRenderer = LazyRowRenderer(engine, styleMapper),
            gridRenderer = GridRenderer(engine, styleMapper),
            buttonRenderer = ButtonRenderer(styleMapper),
            chipRenderer = ChipRenderer(styleMapper),
            searchBarRenderer = SearchBarRenderer(styleMapper),
            dividerRenderer = DividerRenderer(styleMapper),
            spacerRenderer = SpacerRenderer(styleMapper),
            iconRenderer = IconRenderer(styleMapper),
            badgeRenderer = BadgeRenderer(styleMapper),
            tabsRenderer = TabsRenderer(engine, styleMapper),
            carouselRenderer = CarouselRenderer(engine, styleMapper),
        ).initialize(registry)

        // Explicit fallback for mapper-produced UnknownComponent (e.g. FutureWidget).
        @Suppress("UNCHECKED_CAST")
        registry.register(
            com.arman.dev.sdui.core.model.UnknownComponent::class,
            unknownRenderer as com.arman.dev.sdui.core.renderer.ComponentRenderer<
                com.arman.dev.sdui.core.model.UnknownComponent
                >,
        )
        return registry
    }
}
