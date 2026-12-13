package com.michaldrabik.common.di

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import dev.zacsweers.metro.DependencyGraph

/** Temporary Phase 1 boundary: the only owner of the production dispatcher binding. */
@DependencyGraph(AppScope::class, bindingContainers = [CommonModule::class])
interface CommonGraph {
  fun coroutineDispatchers(): CoroutineDispatchers
}
