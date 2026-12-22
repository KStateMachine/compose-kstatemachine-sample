package com.github.nsk90.composesample

import ru.nsk.kstatemachine.annotation.ExperimentalKStateMachineApi
import ru.nsk.kstatemachine.trace.Tracer

/** Release builds do not trace */
@OptIn(ExperimentalKStateMachineApi::class)
internal fun createTracing(): () -> Tracer? = { null }
