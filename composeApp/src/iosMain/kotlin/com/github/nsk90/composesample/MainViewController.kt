package com.github.nsk90.composesample

import androidx.compose.ui.window.ComposeUIViewController
import ru.nsk.kstatemachine.annotation.ExperimentalKStateMachineApi

@OptIn(ExperimentalKStateMachineApi::class)
fun MainViewController() = ComposeUIViewController { App() }
