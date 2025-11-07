package com.xraph.plugin.flutter_unity_widget

import androidx.annotation.Nullable
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner

// Changed to extend LifecycleOwner to avoid JVM signature clash
interface LifecycleProvider : LifecycleOwner {
    // getLifecycle() is inherited from LifecycleOwner
}