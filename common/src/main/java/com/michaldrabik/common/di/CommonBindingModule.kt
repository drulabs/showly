package com.michaldrabik.common.di

import com.michaldrabik.common.dispatchers.CoroutineDispatchers
import com.michaldrabik.common.dispatchers.DefaultCoroutineDispatchers
import dagger.Binds
import dagger.Module

@Module
internal abstract class CommonBindingModule {

  @Binds
  abstract fun bindCoroutineDispatchers(dispatchers: DefaultCoroutineDispatchers): CoroutineDispatchers
}
