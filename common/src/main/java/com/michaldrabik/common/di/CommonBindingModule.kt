package com.michaldrabik.common.di

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.common.dispatchers.DefaultCoroutineDispatchers
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds

@BindingContainer
internal abstract class CommonBindingModule {

  @Binds
  abstract val DefaultCoroutineDispatchers.bind: CoroutineDispatchers
}
