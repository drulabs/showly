package com.michaldrabik.data_local.di

import com.michaldrabik.data_local.LocalDataSource
import com.michaldrabik.data_local.MainLocalDataSource
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer

@BindingContainer
abstract class LocalDataModule {

  // MainLocalDataSource already owns the singleton lifetime; Metro aliases inherit it.
  @Binds
  internal abstract val MainLocalDataSource.bind: LocalDataSource
}
