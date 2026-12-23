package com.github.nsk90.composesample

import ru.nsk.kstatemachine.annotation.ExperimentalKStateMachineApi
import ru.nsk.kstatemachine.inspector.KStateMachineInspector
import ru.nsk.kstatemachine.trace.Tracer

/**
 * Streams machines to the KStateMachine IDE plugin (Live tab). The inspector lives as long as the process.
 * `10.0.2.2` is the computer running the emulator; on a device use `127.0.0.1` and `adb reverse tcp:7381 tcp:7381`.
 */
@OptIn(ExperimentalKStateMachineApi::class)
internal fun createTracing(): () -> Tracer? {
    val inspector = KStateMachineInspector {
        appName = "compose-sample"
        host = "10.0.2.2"
    }
    return { inspector.tracer() }
}
