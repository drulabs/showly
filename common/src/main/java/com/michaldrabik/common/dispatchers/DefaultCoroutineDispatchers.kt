package com.michaldrabik.common.dispatchers

import com.michaldrabik.common.di.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.Dispatchers

@SingleIn(AppScope::class)
internal class DefaultCoroutineDispatchers @Inject constructor() : CoroutineDispatchers {
  override val Main = Dispatchers.Main
  override val IO = Dispatchers.IO
  override val Default = Dispatchers.Default
  override val Unconfined = Dispatchers.Unconfined
}
