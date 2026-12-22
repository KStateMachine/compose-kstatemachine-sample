package com.github.nsk90.composesample

import android.app.Application
import ru.nsk.kstatemachine.annotation.ExperimentalKStateMachineApi
import ru.nsk.kstatemachine.trace.Tracer

@OptIn(ExperimentalKStateMachineApi::class)
class SampleApplication : Application() {
    /** Creates a tracer for each machine: streams to the IDE in debug builds, nothing in release builds */
    lateinit var newTracer: () -> Tracer?
        private set

    override fun onCreate() {
        super.onCreate()
        newTracer = createTracing()
    }
}
