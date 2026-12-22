package com.github.nsk90.composesample

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import ru.nsk.kstatemachine.annotation.ExperimentalKStateMachineApi
import ru.nsk.kstatemachine.inspector.KStateMachineInspector

/** Desktop entry point. Streams the machine to the KStateMachine IDE plugin (Live tab) on this computer. */
@OptIn(ExperimentalKStateMachineApi::class)
fun main() {
    val inspector = KStateMachineInspector {
        appName = "compose-sample-desktop"
        host = "127.0.0.1"
    }
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "KStateMachine Compose Sample",
            state = rememberWindowState(width = 420.dp, height = 820.dp),
        ) {
            App(newTracer = { inspector.tracer() })
        }
    }
}
