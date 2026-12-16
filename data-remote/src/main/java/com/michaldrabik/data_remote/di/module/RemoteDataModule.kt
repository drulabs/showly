package com.michaldrabik.data_remote.di.module

import com.michaldrabik.data_remote.MainRemoteDataSource
import com.michaldrabik.data_remote.RemoteDataSource
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.BindingContainer

@BindingContainer
abstract class RemoteDataModule {

  // MainRemoteDataSource owns the singleton lifetime; the alias inherits it.
  @Binds
  internal abstract val MainRemoteDataSource.bind: RemoteDataSource
}
