package com.arman.dev.sdui.feature.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.arman.dev.sdui.app.SduiRuntime
import com.arman.dev.sdui.core.model.Screen
import com.arman.dev.sdui.core.renderer.RenderContext
import com.arman.dev.sdui.core.renderer.RendererEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class HomePerfTimings(
    val jsonLoadMs: Long = 0,
    val parseMapMs: Long = 0,
)

sealed interface HomeUiState {
    data object Loading : HomeUiState

    data class Ready(
        val screen: Screen,
        val timings: HomePerfTimings,
        val mode: HomeMode,
    ) : HomeUiState

    data class Error(val message: String) : HomeUiState
}

enum class HomeMode {
    Sdui,
    Static,
}

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val runtime = SduiRuntime(
        context = application,
        showUnknownMetadata = true,
    )

    private val _state = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    val engine: RendererEngine
        get() = runtime.engine

    val renderContext: RenderContext
        get() = runtime.renderContext

    init {
        loadSdui()
    }

    fun loadSdui() {
        viewModelScope.launch {
            _state.value = HomeUiState.Loading
            runCatching {
                val loadStart = System.nanoTime()
                val raw = withContext(Dispatchers.IO) {
                    getApplication<Application>().assets
                        .open(HOME_ASSET)
                        .bufferedReader()
                        .use { it.readText() }
                }
                val jsonLoadMs = (System.nanoTime() - loadStart) / 1_000_000

                val mapStart = System.nanoTime()
                val screen = withContext(Dispatchers.Default) {
                    runtime.loadScreenJson(raw)
                }
                val parseMapMs = (System.nanoTime() - mapStart) / 1_000_000

                HomeUiState.Ready(
                    screen = screen,
                    timings = HomePerfTimings(
                        jsonLoadMs = jsonLoadMs,
                        parseMapMs = parseMapMs,
                    ),
                    mode = HomeMode.Sdui,
                )
            }.onSuccess { ready ->
                _state.value = ready
            }.onFailure { error ->
                _state.value = HomeUiState.Error(
                    message = error.message ?: "Failed to load home.json",
                )
            }
        }
    }

    fun showStatic() {
        _state.value = HomeUiState.Ready(
            screen = Screen(
                version = 1,
                screenId = "home_static",
                components = emptyList(),
            ),
            timings = HomePerfTimings(),
            mode = HomeMode.Static,
        )
    }

    companion object {
        const val HOME_ASSET = "home.json"
    }
}
