package com.arman.dev.sdui.feature.home

import android.app.Application
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRoute(
    viewModel: HomeViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(
            LocalContext.current.applicationContext as Application,
        ),
    ),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Cars24") },
                actions = {
                    val current = state
                    if (current is HomeUiState.Ready) {
                        Row(modifier = Modifier.padding(end = 8.dp)) {
                            FilterChip(
                                selected = current.mode == HomeMode.Sdui,
                                onClick = viewModel::loadSdui,
                                label = { Text(text = "SDUI") },
                            )
                            FilterChip(
                                selected = current.mode == HomeMode.Static,
                                onClick = viewModel::showStatic,
                                label = { Text(text = "Static") },
                                modifier = Modifier.padding(start = 8.dp),
                            )
                        }
                    }
                },
            )
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when (val current = state) {
                HomeUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                    )
                }

                is HomeUiState.Error -> {
                    Text(
                        text = current.message,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }

                is HomeUiState.Ready -> {
                    when (current.mode) {
                        HomeMode.Sdui -> {
                            SduiHomeScreen(
                                screen = current.screen,
                                engine = viewModel.engine,
                                renderContext = viewModel.renderContext,
                                timings = current.timings,
                            )
                        }

                        HomeMode.Static -> {
                            StaticHomeScreen()
                        }
                    }
                }
            }
        }
    }
}
